import { useState } from "react";
import { AnimatePresence, motion } from "framer-motion";
import {
  Disc3,
  Home,
  Layers,
  ListMusic,
  Pause,
  Play,
  Search,
  SkipBack,
  SkipForward,
  Sparkles,
} from "lucide-react";

export type ShowcaseScreen = "home" | "library" | "playlist" | "nowPlaying";

const SCREEN_TABS: { id: ShowcaseScreen; label: string }[] = [
  { id: "home", label: "Home" },
  { id: "library", label: "Library" },
  { id: "playlist", label: "Playlists" },
  { id: "nowPlaying", label: "Now Playing" },
];

export function PhoneShowcase({
  activeScreen,
  onSelectScreen,
}: {
  activeScreen: ShowcaseScreen;
  onSelectScreen: (s: ShowcaseScreen) => void;
}) {
  const [playing, setPlaying] = useState(true);

  return (
    <div className="flex flex-col items-center gap-6">
      <div className="flex flex-wrap justify-center gap-2">
        {SCREEN_TABS.map((tab) => (
          <button
            key={tab.id}
            type="button"
            onClick={() => onSelectScreen(tab.id)}
            className={`px-4 py-2 rounded-full text-xs sm:text-sm font-semibold transition-all ${
              activeScreen === tab.id
                ? "bg-[#367BFF] text-white shadow-[0_0_22px_rgba(54,123,255,0.45)]"
                : "glass-panel text-[#C7D0DF] hover:text-white"
            }`}
          >
            {tab.label}
          </button>
        ))}
      </div>

      <motion.div
        whileHover={{ rotateY: 4, rotateX: -2 }}
        transition={{ type: "spring", stiffness: 180, damping: 20 }}
        className="relative w-[290px] sm:w-[316px] rounded-[46px] border border-[#C7D0DF]/25 bg-[#040711] p-3 shadow-[0_32px_90px_rgba(3,7,20,0.9)]"
      >
        <div className="mx-auto mb-3 h-5 w-24 rounded-full bg-black border border-white/10" />

        <div className="relative overflow-hidden rounded-[34px] bg-gradient-to-b from-[#101B38] via-[#0A1228] to-[#070B18] p-4 min-h-[520px] flex flex-col justify-between border border-white/10">
          <AnimatePresence mode="wait">
            <motion.div
              key={activeScreen}
              initial={{ opacity: 0, y: 12 }}
              animate={{ opacity: 1, y: 0 }}
              exit={{ opacity: 0, y: -12 }}
              transition={{ duration: 0.28 }}
              className="flex-1 flex flex-col justify-between"
            >
              {activeScreen === "home" && (
                <div className="space-y-4">
                  <div className="flex items-center justify-between">
                    <span className="text-xs font-extrabold tracking-[0.2em] silver-heading">
                      WAVESYNX
                    </span>
                    <span className="text-[11px] text-[#C7D0DF] bg-white/5 px-2.5 py-1 rounded-full border border-white/10">
                      Home
                    </span>
                  </div>
                  <div className="rounded-3xl bg-gradient-to-br from-[#367BFF]/25 to-[#101B38] border border-[#367BFF]/30 p-4 space-y-1">
                    <div className="text-[11px] uppercase tracking-wider text-[#C7D0DF]">
                      Featured Mix
                    </div>
                    <div className="text-lg font-extrabold text-white">Midnight Waves</div>
                    <div className="text-xs text-[#C7D0DF]">Offline-ready personal rotation</div>
                  </div>
                  <div className="space-y-2">
                    {["Deep Focus", "Night Drive", "Pure Acoustic"].map((title) => (
                      <div
                        key={title}
                        className="rounded-2xl bg-white/5 border border-white/10 px-3.5 py-3 flex items-center justify-between"
                      >
                        <span className="text-sm font-semibold text-white">{title}</span>
                        <Play className="h-3.5 w-3.5 text-[#367BFF]" />
                      </div>
                    ))}
                  </div>
                </div>
              )}

              {activeScreen === "library" && (
                <div className="space-y-4">
                  <div className="flex items-center justify-between">
                    <span className="text-sm font-bold text-white">Music Library</span>
                    <span className="text-[11px] text-[#367BFF] font-semibold">Local &amp; Offline</span>
                  </div>
                  <div className="grid grid-cols-2 gap-2.5">
                    {["Liked Songs", "Downloaded", "Albums", "Local Audio"].map((cat) => (
                      <div
                        key={cat}
                        className="rounded-2xl bg-white/5 border border-white/10 p-3.5 space-y-1"
                      >
                        <Layers className="h-4 w-4 text-[#367BFF]" />
                        <div className="text-xs font-bold text-white">{cat}</div>
                      </div>
                    ))}
                  </div>
                  <div className="rounded-2xl bg-[#367BFF]/10 border border-[#367BFF]/30 p-3.5 text-xs text-[#C7D0DF]">
                    Offline JSON Backup &amp; Restore ready
                  </div>
                </div>
              )}

              {activeScreen === "playlist" && (
                <div className="space-y-4">
                  <div className="flex items-center justify-between">
                    <span className="text-sm font-bold text-white">Playlists</span>
                    <ListMusic className="h-4 w-4 text-[#367BFF]" />
                  </div>
                  <div className="space-y-2.5">
                    {[
                      { name: "Late Night Study", count: "22 tracks · Offline" },
                      { name: "Travel Essentials", count: "31 tracks · Downloaded" },
                      { name: "Favorites", count: "48 tracks · Pinned" },
                    ].map((pl) => (
                      <div
                        key={pl.name}
                        className="rounded-2xl bg-white/5 border border-white/10 px-3.5 py-3 flex items-center justify-between"
                      >
                        <div>
                          <div className="text-sm font-bold text-white">{pl.name}</div>
                          <div className="text-[11px] text-[#C7D0DF]">{pl.count}</div>
                        </div>
                        <div className="h-7 w-7 rounded-full bg-[#367BFF]/20 text-[#367BFF] flex items-center justify-center">
                          <Play className="h-3.5 w-3.5" />
                        </div>
                      </div>
                    ))}
                  </div>
                </div>
              )}

              {activeScreen === "nowPlaying" && (
                <div className="space-y-4">
                  <div className="flex items-center justify-between text-[11px] uppercase tracking-[0.18em] text-[#C7D0DF] font-semibold">
                    <span>Now Playing</span>
                    <span className="text-[#367BFF]">Offline</span>
                  </div>
                  <div className="aspect-square w-full rounded-3xl bg-gradient-to-br from-[#367BFF]/35 via-[#101B38] to-[#070B18] border border-white/15 p-5 flex flex-col justify-between shadow-2xl">
                    <Disc3
                      className={`h-10 w-10 text-[#C7D0DF] ${playing ? "animate-spin" : ""}`}
                      style={{ animationDuration: "8s" }}
                    />
                    <div>
                      <div className="text-xs text-[#C7D0DF]">WAVESYNX</div>
                      <div className="text-lg font-extrabold text-white">Electric Horizon</div>
                    </div>
                  </div>
                  <div className="space-y-2">
                    <div className="h-1.5 w-full rounded-full bg-white/10 overflow-hidden">
                      <div className="h-full w-2/3 rounded-full bg-gradient-to-r from-[#367BFF] to-[#C7D0DF]" />
                    </div>
                    <div className="flex items-center justify-center gap-5 pt-1">
                      <button
                        type="button"
                        aria-label="Previous"
                        className="h-10 w-10 rounded-full bg-white/5 border border-white/10 flex items-center justify-center text-white"
                      >
                        <SkipBack className="h-4 w-4" />
                      </button>
                      <button
                        type="button"
                        aria-label={playing ? "Pause" : "Play"}
                        onClick={() => setPlaying((p) => !p)}
                        className="h-12 w-12 rounded-full bg-[#367BFF] text-white flex items-center justify-center shadow-[0_0_24px_rgba(54,123,255,0.55)]"
                      >
                        {playing ? <Pause className="h-5 w-5" /> : <Play className="h-5 w-5 ml-0.5" />}
                      </button>
                      <button
                        type="button"
                        aria-label="Next"
                        className="h-10 w-10 rounded-full bg-white/5 border border-white/10 flex items-center justify-center text-white"
                      >
                        <SkipForward className="h-4 w-4" />
                      </button>
                    </div>
                  </div>
                </div>
              )}
            </motion.div>
          </AnimatePresence>

          {/* 3-Part Floating Liquid Glass Dockbar */}
          <div className="mt-4 flex items-center justify-center gap-2.5 pt-2">
            <button
              type="button"
              onClick={() => onSelectScreen("home")}
              aria-label="Home dock button"
              className={`h-10 w-10 rounded-full border flex items-center justify-center transition-colors ${
                activeScreen === "home"
                  ? "bg-[#367BFF]/25 border-[#367BFF] text-white"
                  : "bg-[#101B38]/90 border-white/20 text-[#C7D0DF]"
              }`}
            >
              <Home className="h-4 w-4" />
            </button>
            <div className="h-10 px-3 rounded-full bg-[#101B38]/90 border border-white/20 flex items-center gap-3">
              <button
                type="button"
                onClick={() => onSelectScreen("library")}
                aria-label="Library dock button"
                className={activeScreen === "library" ? "text-[#367BFF]" : "text-[#C7D0DF]"}
              >
                <Layers className="h-4 w-4" />
              </button>
              <button
                type="button"
                onClick={() => onSelectScreen("playlist")}
                aria-label="Playlists dock button"
                className="h-6 w-6 rounded-full bg-white text-[#070B18] flex items-center justify-center"
              >
                <Sparkles className="h-3.5 w-3.5" />
              </button>
              <button
                type="button"
                onClick={() => onSelectScreen("nowPlaying")}
                aria-label="Now Playing dock button"
                className={activeScreen === "nowPlaying" ? "text-[#367BFF]" : "text-[#C7D0DF]"}
              >
                <Disc3 className="h-4 w-4" />
              </button>
            </div>
            <button
              type="button"
              onClick={() => onSelectScreen("library")}
              aria-label="Search dock button"
              className="h-10 w-10 rounded-full bg-[#101B38]/90 border border-white/20 flex items-center justify-center text-[#C7D0DF]"
            >
              <Search className="h-4 w-4" />
            </button>
          </div>
        </div>
      </motion.div>
    </div>
  );
}
