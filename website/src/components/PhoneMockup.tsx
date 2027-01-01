"use client";

import { motion } from "framer-motion";
import { Home, Layers, Play, Pause, Search, SkipBack, SkipForward, Sparkles, Disc3 } from "lucide-react";
import { useState } from "react";

export function PhoneMockup({
  variant = "player",
  className = "",
}: {
  variant?: "player" | "library" | "lyrics";
  className?: string;
}) {
  const [playing, setPlaying] = useState(true);

  return (
    <motion.div
      initial={{ opacity: 0, y: 28 }}
      whileInView={{ opacity: 1, y: 0 }}
      viewport={{ once: true, amount: 0.25 }}
      transition={{ duration: 0.7, ease: [0.22, 1, 0.36, 1] }}
      className={`relative mx-auto w-[280px] sm:w-[300px] rounded-[44px] border border-slate-300/25 bg-[#040914] p-3 shadow-[0_30px_90px_rgba(3,10,28,0.85)] ${className}`}
    >
      {/* Dynamic Island / Camera Cutout */}
      <div className="mx-auto mb-3 h-5 w-24 rounded-full bg-black border border-white/10" />

      <div className="relative overflow-hidden rounded-[32px] bg-gradient-to-b from-[#0C1D38] via-[#071226] to-[#040A17] p-4 min-h-[500px] flex flex-col justify-between border border-white/10">
        {variant === "player" && (
          <>
            <div className="flex items-center justify-between text-[11px] uppercase tracking-[0.18em] text-blue-300/80 font-semibold">
              <span>Now Playing</span>
              <span>FLAC · Offline</span>
            </div>

            <div className="my-4 aspect-square w-full rounded-3xl bg-gradient-to-br from-blue-500/30 via-[#0F274B] to-slate-900 border border-white/15 p-5 flex flex-col justify-between shadow-2xl relative overflow-hidden">
              <div className="absolute -right-8 -top-8 h-32 w-32 rounded-full bg-blue-400/20 blur-2xl" />
              <Disc3 className={`h-10 w-10 text-blue-300 ${playing ? "animate-spin" : ""}`} style={{ animationDuration: "8s" }} />
              <div>
                <div className="text-xs text-blue-200/75 font-medium">WAVESYNX Studio</div>
                <div className="text-lg font-extrabold text-white tracking-tight">Midnight Horizon</div>
              </div>
            </div>

            <div className="space-y-3">
              <div>
                <div className="h-1.5 w-full rounded-full bg-white/10 overflow-hidden">
                  <div className="h-full w-2/3 rounded-full bg-gradient-to-r from-blue-400 to-sky-300" />
                </div>
                <div className="mt-1.5 flex justify-between text-[10px] text-slate-400">
                  <span>2:14</span>
                  <span>3:28</span>
                </div>
              </div>

              <div className="flex items-center justify-center gap-5 pt-1">
                <button
                  type="button"
                  aria-label="Previous track"
                  className="h-10 w-10 rounded-full bg-white/5 border border-white/10 flex items-center justify-center text-slate-200"
                >
                  <SkipBack className="h-4 w-4" />
                </button>
                <button
                  type="button"
                  aria-label={playing ? "Pause" : "Play"}
                  onClick={() => setPlaying((p) => !p)}
                  className="h-13 w-13 rounded-full bg-blue-500 text-slate-950 flex items-center justify-center shadow-[0_0_25px_rgba(59,130,246,0.5)]"
                >
                  {playing ? <Pause className="h-5 w-5" /> : <Play className="h-5 w-5 ml-0.5" />}
                </button>
                <button
                  type="button"
                  aria-label="Next track"
                  className="h-10 w-10 rounded-full bg-white/5 border border-white/10 flex items-center justify-center text-slate-200"
                >
                  <SkipForward className="h-4 w-4" />
                </button>
              </div>
            </div>
          </>
        )}

        {variant === "lyrics" && (
          <>
            <div className="flex items-center justify-between text-[11px] uppercase tracking-[0.18em] text-blue-300/80 font-semibold">
              <span>Word-Synced Lyrics</span>
              <span>Active</span>
            </div>
            <div className="my-auto space-y-4 py-6">
              <p className="text-base font-medium text-slate-500">Static fades into the night</p>
              <p className="text-xl font-extrabold text-white leading-snug">
                <span className="text-blue-400">Feel every beat</span> across the tide
              </p>
              <p className="text-base font-medium text-slate-400">Own your music, pure and clear</p>
              <p className="text-base font-medium text-slate-500">Zero noise, only sound</p>
            </div>
          </>
        )}

        {variant === "library" && (
          <>
            <div className="flex items-center justify-between text-[11px] uppercase tracking-[0.18em] text-blue-300/80 font-semibold">
              <span>Offline Library</span>
              <span>JSON Backup</span>
            </div>
            <div className="my-4 space-y-2.5">
              {[
                { name: "Night Drive", meta: "18 tracks · Offline" },
                { name: "Deep Focus", meta: "24 tracks · Lossless" },
                { name: "Favorites", meta: "42 tracks · Synced JSON" },
              ].map((pl) => (
                <div
                  key={pl.name}
                  className="rounded-2xl bg-white/5 border border-white/10 px-3.5 py-3 flex items-center justify-between"
                >
                  <div>
                    <div className="text-sm font-bold text-white">{pl.name}</div>
                    <div className="text-[11px] text-slate-400">{pl.meta}</div>
                  </div>
                  <div className="h-7 w-7 rounded-full bg-blue-500/20 text-blue-300 flex items-center justify-center">
                    <Play className="h-3.5 w-3.5" />
                  </div>
                </div>
              ))}
            </div>
          </>
        )}

        {/* 3-Part Liquid Glass Dockbar Preview */}
        <div className="mt-4 flex items-center justify-center gap-2.5 pt-2">
          <div className="h-10 w-10 rounded-full bg-[#091A31]/90 border border-white/20 flex items-center justify-center text-blue-400">
            <Home className="h-4 w-4" />
          </div>
          <div className="h-10 px-3 rounded-full bg-[#091A31]/90 border border-white/20 flex items-center gap-3">
            <Layers className="h-4 w-4 text-slate-200" />
            <div className="h-6 w-6 rounded-full bg-white text-slate-950 flex items-center justify-center">
              <Sparkles className="h-3.5 w-3.5" />
            </div>
            <Disc3 className="h-4 w-4 text-blue-400" />
          </div>
          <div className="h-10 w-10 rounded-full bg-[#091A31]/90 border border-white/20 flex items-center justify-center text-slate-200">
            <Search className="h-4 w-4" />
          </div>
        </div>
      </div>
    </motion.div>
  );
}
