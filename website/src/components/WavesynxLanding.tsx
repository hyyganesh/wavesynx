"use client";

import { useEffect, useRef, useState } from "react";
import Link from "next/link";
import { motion, useInView, AnimatePresence } from "framer-motion";
import {
  Download,
  ShieldCheck,
  VolumeX,
  HardDriveDownload,
  Sparkles,
  CheckCircle2,
  ChevronDown,
  Smartphone,
  Headphones,
  Plane,
  BookOpen,
  Mail,
  Layers,
  Music2,
  ArrowRight,
  Lock,
} from "lucide-react";
import { Navbar } from "./Navbar";
import { PhoneMockup } from "./PhoneMockup";
import {
  CORE_FEATURES,
  FAQ_ITEMS,
  LISTENING_STEPS,
  MOMENT_SCENARIOS,
  PROBLEMS_VS_SOLUTION,
  RELEASE_INFO,
  VERIFIED_STATS,
} from "@/data/release";

function AnimatedCounter({ value, suffix }: { value: number; suffix: string }) {
  const ref = useRef<HTMLSpanElement | null>(null);
  const inView = useInView(ref, { once: true });
  const [display, setDisplay] = useState(0);

  useEffect(() => {
    if (!inView) return;
    let frame = 0;
    const totalFrames = 28;
    const timer = setInterval(() => {
      frame += 1;
      const progress = Math.min(frame / totalFrames, 1);
      setDisplay(Math.round(value * progress));
      if (frame >= totalFrames) clearInterval(timer);
    }, 24);
    return () => clearInterval(timer);
  }, [inView, value]);

  return (
    <span ref={ref}>
      {display}
      {suffix}
    </span>
  );
}

const fadeUp = {
  initial: { opacity: 0, y: 24 },
  whileInView: { opacity: 1, y: 0 },
  viewport: { once: true, amount: 0.2 },
  transition: { duration: 0.6, ease: [0.22, 1, 0.36, 1] as const },
};

export function WavesynxLanding({ apkSizeLabel }: { apkSizeLabel: string }) {
  const [openFaq, setOpenFaq] = useState<number | null>(0);
  const [activeMoment, setActiveMoment] = useState(0);

  return (
    <div id="top" className="min-h-screen flex flex-col">
      <Navbar />

      {/* 1. Cinematic Animated Introduction + 2. Hero Section */}
      <section className="relative pt-32 pb-20 sm:pt-40 sm:pb-28 px-4 sm:px-6 overflow-hidden">
        <div className="pointer-events-none absolute inset-0 bg-[radial-gradient(ellipse_at_top,rgba(59,130,246,0.22),transparent_60%)]" />
        <div className="mx-auto max-w-6xl relative z-10 grid lg:grid-cols-12 gap-12 items-center">
          <motion.div
            initial={{ opacity: 0, y: 24 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{ duration: 0.75, ease: [0.22, 1, 0.36, 1] }}
            className="lg:col-span-7 space-y-6"
          >
            <div className="inline-flex items-center gap-2 rounded-full border border-blue-400/30 bg-blue-500/10 px-4 py-1.5 text-xs font-semibold tracking-wider uppercase text-blue-300">
              <Sparkles className="h-3.5 w-3.5" />
              <span>WAVESYNX v{RELEASE_INFO.version} · Build {RELEASE_INFO.buildNumber}</span>
            </div>

            <h1 className="text-4xl sm:text-6xl font-extrabold tracking-tight leading-[1.05] silver-text">
              Feel Every Beat.
              <br />
              Own Your Music.
            </h1>

            <p className="text-base sm:text-lg text-slate-300 max-w-xl leading-relaxed">
              A refined Android music player built with Midnight Navy Liquid Glass design,
              zero advertisements, offline playback, word-synced lyrics, and user-controlled
              JSON backup &amp; restore.
            </p>

            <div className="flex flex-wrap items-center gap-4 pt-2">
              <a
                href="#download"
                className="inline-flex items-center gap-2.5 rounded-full bg-blue-500 hover:bg-blue-400 text-slate-950 font-bold px-7 py-3.5 text-sm sm:text-base transition-all shadow-[0_0_32px_rgba(59,130,246,0.45)]"
              >
                <Download className="h-4 w-4" />
                <span>Download APK v{RELEASE_INFO.version}</span>
              </a>
              <a
                href="#features"
                className="inline-flex items-center gap-2 rounded-full border border-white/20 bg-white/5 hover:bg-white/10 text-slate-100 font-semibold px-6 py-3.5 text-sm sm:text-base transition-all"
              >
                <span>Explore Features</span>
                <ArrowRight className="h-4 w-4" />
              </a>
            </div>

            <div className="flex flex-wrap items-center gap-x-6 gap-y-2 pt-3 text-xs sm:text-sm text-slate-400">
              <span className="inline-flex items-center gap-1.5">
                <VolumeX className="h-4 w-4 text-blue-400" /> Zero Ads
              </span>
              <span className="inline-flex items-center gap-1.5">
                <HardDriveDownload className="h-4 w-4 text-blue-400" /> Offline Playback
              </span>
              <span className="inline-flex items-center gap-1.5">
                <ShieldCheck className="h-4 w-4 text-blue-400" /> {RELEASE_INFO.androidCompatibility}
              </span>
            </div>
          </motion.div>

          {/* 3. Animated Smartphone Mockup */}
          <div className="lg:col-span-5">
            <motion.div
              animate={{ y: [0, -10, 0] }}
              transition={{ duration: 6, repeat: Infinity, ease: "easeInOut" }}
            >
              <PhoneMockup variant="player" />
            </motion.div>
          </div>
        </div>
      </section>

      {/* 4. App Statistics & Latest Version */}
      <section className="py-14 px-4 sm:px-6">
        <div className="mx-auto max-w-6xl grid grid-cols-2 lg:grid-cols-4 gap-4">
          {VERIFIED_STATS.map((stat) => (
            <motion.div key={stat.label} {...fadeUp} className="glass-panel rounded-3xl p-6">
              <div className="text-3xl sm:text-4xl font-extrabold silver-text">
                <AnimatedCounter value={stat.value} suffix={stat.suffix} />
              </div>
              <div className="mt-2 text-sm font-semibold text-white">{stat.label}</div>
              <div className="mt-1 text-xs text-slate-400">{stat.detail}</div>
            </motion.div>
          ))}
        </div>
      </section>

      {/* 5. Music Industry Problems & WAVESYNX Solution */}
      <section className="py-20 px-4 sm:px-6">
        <div className="mx-auto max-w-6xl">
          <motion.div {...fadeUp} className="max-w-2xl mb-12">
            <span className="text-xs font-bold uppercase tracking-[0.2em] text-blue-400">
              Why WAVESYNX
            </span>
            <h2 className="mt-3 text-3xl sm:text-4xl font-extrabold silver-text">
              Built to Fix Everyday Listening Frustrations.
            </h2>
          </motion.div>

          <div className="grid md:grid-cols-2 gap-5">
            {PROBLEMS_VS_SOLUTION.map((item) => (
              <motion.div key={item.problem} {...fadeUp} className="glass-panel rounded-3xl p-6 space-y-3">
                <div className="text-xs uppercase tracking-wider text-slate-400 font-semibold">
                  Problem: {item.problem}
                </div>
                <div className="flex items-start gap-3">
                  <CheckCircle2 className="h-5 w-5 text-blue-400 shrink-0 mt-0.5" />
                  <p className="text-base font-semibold text-slate-100">{item.solution}</p>
                </div>
              </motion.div>
            ))}
          </div>
        </div>
      </section>

      {/* 6. Three-Step Listening Experience */}
      <section id="experience" className="py-20 px-4 sm:px-6">
        <div className="mx-auto max-w-6xl">
          <motion.div {...fadeUp} className="max-w-2xl mb-12">
            <span className="text-xs font-bold uppercase tracking-[0.2em] text-blue-400">
              Three-Step Flow
            </span>
            <h2 className="mt-3 text-3xl sm:text-4xl font-extrabold silver-text">
              Simple from First Tap to Offline Playback.
            </h2>
          </motion.div>

          <div className="grid md:grid-cols-3 gap-6">
            {LISTENING_STEPS.map((s) => (
              <motion.div key={s.step} {...fadeUp} className="glass-panel rounded-3xl p-7 space-y-4">
                <span className="inline-flex h-10 w-10 items-center justify-center rounded-2xl bg-blue-500/15 border border-blue-400/30 text-blue-300 font-extrabold text-sm">
                  {s.step}
                </span>
                <h3 className="text-xl font-bold text-white">{s.title}</h3>
                <p className="text-sm text-slate-300 leading-relaxed">{s.description}</p>
              </motion.div>
            ))}
          </div>
        </div>
      </section>

      {/* 7. Complete App Feature Showcase */}
      <section id="features" className="py-20 px-4 sm:px-6">
        <div className="mx-auto max-w-6xl">
          <motion.div {...fadeUp} className="max-w-2xl mb-12">
            <span className="text-xs font-bold uppercase tracking-[0.2em] text-blue-400">
              Verified Capabilities
            </span>
            <h2 className="mt-3 text-3xl sm:text-4xl font-extrabold silver-text">
              Everything You Need. Nothing You Don&apos;t.
            </h2>
          </motion.div>

          <div className="grid sm:grid-cols-2 lg:grid-cols-3 gap-5">
            {CORE_FEATURES.map((feat) => (
              <motion.div
                key={feat.title}
                {...fadeUp}
                whileHover={{ y: -4 }}
                className="glass-panel rounded-3xl p-6 space-y-2.5 transition-colors hover:border-blue-400/40"
              >
                <div className="h-9 w-9 rounded-xl bg-blue-500/15 border border-blue-400/25 flex items-center justify-center text-blue-300">
                  <Music2 className="h-4 w-4" />
                </div>
                <h3 className="text-lg font-bold text-white">{feat.title}</h3>
                <p className="text-sm text-slate-300 leading-relaxed">{feat.desc}</p>
              </motion.div>
            ))}
          </div>
        </div>
      </section>

      {/* 8. Word-Synced Lyrics Showcase */}
      <section id="lyrics" className="py-20 px-4 sm:px-6">
        <div className="mx-auto max-w-6xl grid lg:grid-cols-12 gap-12 items-center">
          <motion.div {...fadeUp} className="lg:col-span-6 space-y-5">
            <span className="text-xs font-bold uppercase tracking-[0.2em] text-blue-400">
              Synced Lyrics
            </span>
            <h2 className="text-3xl sm:text-4xl font-extrabold silver-text">
              Follow Every Line in Real Time.
            </h2>
            <p className="text-slate-300 leading-relaxed">
              When synchronized lyrics are available, WAVESYNX highlights active lines and
              word-level timing cleanly against your track&apos;s adaptive backdrop—with adjustable
              font size, offset, and custom typography.
            </p>
            <ul className="space-y-2.5 text-sm text-slate-200">
              <li className="flex items-center gap-2.5">
                <CheckCircle2 className="h-4 w-4 text-blue-400" />
                Word-level and line-synced lyric support
              </li>
              <li className="flex items-center gap-2.5">
                <CheckCircle2 className="h-4 w-4 text-blue-400" />
                Custom timing offset &amp; lyric text sizing
              </li>
              <li className="flex items-center gap-2.5">
                <CheckCircle2 className="h-4 w-4 text-blue-400" />
                Graceful fallback when lyrics are unavailable
              </li>
            </ul>
          </motion.div>
          <div className="lg:col-span-6">
            <PhoneMockup variant="lyrics" />
          </div>
        </div>
      </section>

      {/* 9. Privacy & Offline Backup */}
      <section id="backup" className="py-20 px-4 sm:px-6">
        <div className="mx-auto max-w-6xl grid lg:grid-cols-12 gap-10 items-center">
          <motion.div {...fadeUp} className="lg:col-span-6 glass-panel rounded-3xl p-8 space-y-5">
            <div className="inline-flex items-center gap-2 text-xs font-bold uppercase tracking-[0.18em] text-blue-400">
              <Lock className="h-4 w-4" />
              <span>Privacy &amp; Offline Backup</span>
            </div>
            <h2 className="text-3xl font-extrabold silver-text">
              Your Library. Your Local JSON Backup.
            </h2>
            <p className="text-sm sm:text-base text-slate-300 leading-relaxed">
              Export your playlists, liked songs, and preferences to a local JSON file at any
              time. Restore cleanly when switching Android phones without relying on mandatory
              cloud accounts.
            </p>
            <div className="grid grid-cols-3 gap-3 pt-2 text-center">
              {["Library", "JSON Export", "Restore"].map((step) => (
                <div key={step} className="rounded-2xl bg-white/5 border border-white/10 py-3 px-2">
                  <div className="text-xs font-bold text-blue-300">{step}</div>
                </div>
              ))}
            </div>
          </motion.div>

          {/* 10. Adaptive Artwork & Player Showcase */}
          <motion.div {...fadeUp} className="lg:col-span-6 space-y-5">
            <span className="text-xs font-bold uppercase tracking-[0.2em] text-blue-400">
              Adaptive Player &amp; Dockbar
            </span>
            <h2 className="text-3xl sm:text-4xl font-extrabold silver-text">
              Liquid Glass Chrome That Moves With You.
            </h2>
            <p className="text-slate-300 leading-relaxed">
              Navigate effortlessly with the three-part floating Liquid Glass dockbar—featuring
              an independent Home button, a 3-icon central capsule with an animated active
              indicator, and an independent Search button—plus scroll-responsive collapse and
              OriginOS-compatible MediaSession playback.
            </p>
          </motion.div>
        </div>
      </section>

      {/* 11. Study, Travel & Everyday Listening */}
      <section className="py-20 px-4 sm:px-6">
        <div className="mx-auto max-w-6xl">
          <motion.div {...fadeUp} className="max-w-2xl mb-10">
            <span className="text-xs font-bold uppercase tracking-[0.2em] text-blue-400">
              Built for Every Moment
            </span>
            <h2 className="mt-3 text-3xl sm:text-4xl font-extrabold silver-text">
              Study, Travel, and Everyday Listening.
            </h2>
          </motion.div>

          <div className="flex flex-wrap gap-3 mb-6">
            {MOMENT_SCENARIOS.map((m, idx) => (
              <button
                key={m.tag}
                type="button"
                onClick={() => setActiveMoment(idx)}
                className={`inline-flex items-center gap-2 rounded-full px-5 py-2.5 text-sm font-semibold transition-all ${
                  activeMoment === idx
                    ? "bg-blue-500 text-slate-950 shadow-[0_0_24px_rgba(59,130,246,0.4)]"
                    : "glass-panel text-slate-200 hover:bg-white/10"
                }`}
              >
                {idx === 0 && <BookOpen className="h-4 w-4" />}
                {idx === 1 && <Plane className="h-4 w-4" />}
                {idx === 2 && <Headphones className="h-4 w-4" />}
                <span>{m.tag}</span>
              </button>
            ))}
          </div>

          <div className="glass-panel rounded-3xl p-8">
            <h3 className="text-2xl font-bold text-white">
              {MOMENT_SCENARIOS[activeMoment].title}
            </h3>
            <p className="mt-3 text-slate-300 max-w-2xl leading-relaxed">
              {MOMENT_SCENARIOS[activeMoment].description}
            </p>
          </div>
        </div>
      </section>

      {/* 12. App Screenshots Gallery */}
      <section className="py-20 px-4 sm:px-6">
        <div className="mx-auto max-w-6xl">
          <motion.div {...fadeUp} className="text-center max-w-2xl mx-auto mb-12">
            <span className="text-xs font-bold uppercase tracking-[0.2em] text-blue-400">
              Interface Gallery
            </span>
            <h2 className="mt-3 text-3xl sm:text-4xl font-extrabold silver-text">
              Explore WAVESYNX Across Every Surface.
            </h2>
          </motion.div>

          <div className="grid md:grid-cols-3 gap-8 items-start">
            <div className="space-y-3 text-center">
              <PhoneMockup variant="player" />
              <div className="text-sm font-semibold text-slate-200">Full-Screen Player</div>
            </div>
            <div className="space-y-3 text-center">
              <PhoneMockup variant="library" />
              <div className="text-sm font-semibold text-slate-200">Offline Library &amp; Backup</div>
            </div>
            <div className="space-y-3 text-center">
              <PhoneMockup variant="lyrics" />
              <div className="text-sm font-semibold text-slate-200">Word-Synced Lyrics</div>
            </div>
          </div>
        </div>
      </section>

      {/* 13. Community & Publisher Principles */}
      <section className="py-16 px-4 sm:px-6">
        <div className="mx-auto max-w-6xl glass-panel rounded-3xl p-8 sm:p-10 flex flex-col md:flex-row items-start md:items-center justify-between gap-6">
          <div className="space-y-2 max-w-2xl">
            <span className="text-xs font-bold uppercase tracking-[0.2em] text-blue-400">
              Independent &amp; Transparent
            </span>
            <h2 className="text-2xl sm:text-3xl font-extrabold silver-text">
              Published by {RELEASE_INFO.publisher}
            </h2>
            <p className="text-sm sm:text-base text-slate-300">
              WAVESYNX is built with direct listener feedback, transparent release notes, and
              zero ad-network tracking. Have a question or feature request?
            </p>
          </div>
          <a
            href={`mailto:${RELEASE_INFO.publisherEmail}?subject=${encodeURIComponent("WAVESYNX Feedback")}`}
            className="inline-flex items-center gap-2 rounded-full border border-blue-400/40 bg-blue-500/15 hover:bg-blue-500/25 px-6 py-3 text-sm font-bold text-blue-200 shrink-0"
          >
            <Mail className="h-4 w-4" />
            <span>{RELEASE_INFO.publisherEmail}</span>
          </a>
        </div>
      </section>

      {/* 14. Android Download & Platform Cards */}
      <section id="download" className="py-24 px-4 sm:px-6">
        <div className="mx-auto max-w-6xl glass-panel rounded-[36px] p-8 sm:p-12 border border-blue-400/30">
          <div className="grid lg:grid-cols-12 gap-10 items-start">
            <div className="lg:col-span-7 space-y-5">
              <div className="inline-flex items-center gap-2 rounded-full bg-blue-500/15 border border-blue-400/30 px-3.5 py-1 text-xs font-bold text-blue-300">
                <Smartphone className="h-3.5 w-3.5" />
                <span>Official Android Release</span>
              </div>
              <h2 className="text-3xl sm:text-5xl font-extrabold silver-text">
                Download WAVESYNX v{RELEASE_INFO.version}
              </h2>
              <p className="text-slate-300 leading-relaxed">
                Install the signed official APK directly on your Android device. Updating over
                an existing installation preserves your library, downloads, and preferences.
              </p>

              <div className="grid grid-cols-2 sm:grid-cols-3 gap-3 pt-1">
                <div className="rounded-2xl bg-white/5 border border-white/10 p-3.5">
                  <div className="text-[11px] uppercase tracking-wider text-slate-400">Version</div>
                  <div className="text-sm font-bold text-white mt-0.5">
                    v{RELEASE_INFO.version} (Build {RELEASE_INFO.buildNumber})
                  </div>
                </div>
                <div className="rounded-2xl bg-white/5 border border-white/10 p-3.5">
                  <div className="text-[11px] uppercase tracking-wider text-slate-400">APK Size</div>
                  <div className="text-sm font-bold text-white mt-0.5">{apkSizeLabel}</div>
                </div>
                <div className="rounded-2xl bg-white/5 border border-white/10 p-3.5 col-span-2 sm:col-span-1">
                  <div className="text-[11px] uppercase tracking-wider text-slate-400">Compatibility</div>
                  <div className="text-sm font-bold text-white mt-0.5">
                    {RELEASE_INFO.androidCompatibility}
                  </div>
                </div>
              </div>

              <div className="pt-2">
                <a
                  href={RELEASE_INFO.apkDownloadPath}
                  download={RELEASE_INFO.apkFileName}
                  className="inline-flex items-center gap-3 rounded-full bg-blue-500 hover:bg-blue-400 text-slate-950 font-extrabold px-8 py-4 text-base transition-all shadow-[0_0_36px_rgba(59,130,246,0.5)]"
                >
                  <Download className="h-5 w-5" />
                  <span>Download {RELEASE_INFO.apkFileName}</span>
                </a>
              </div>
            </div>

            <div className="lg:col-span-5 space-y-5">
              <div className="rounded-3xl bg-white/5 border border-white/10 p-6 space-y-3">
                <h3 className="text-sm font-bold uppercase tracking-wider text-blue-300 flex items-center gap-2">
                  <Layers className="h-4 w-4" /> What&apos;s New in v{RELEASE_INFO.version}
                </h3>
                <ul className="space-y-2 text-xs sm:text-sm text-slate-300">
                  {RELEASE_INFO.releaseNotes.map((note) => (
                    <li key={note} className="flex items-start gap-2">
                      <span className="text-blue-400 mt-1">•</span>
                      <span>{note}</span>
                    </li>
                  ))}
                </ul>
              </div>

              <div className="rounded-3xl bg-white/5 border border-white/10 p-6 space-y-3">
                <h3 className="text-sm font-bold uppercase tracking-wider text-blue-300">
                  Installation &amp; Update Guide
                </h3>
                <ol className="space-y-2 text-xs sm:text-sm text-slate-300 list-decimal list-inside">
                  {RELEASE_INFO.installSteps.map((step) => (
                    <li key={step}>{step}</li>
                  ))}
                </ol>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* 15. FAQ Accordion */}
      <section id="faq" className="py-20 px-4 sm:px-6">
        <div className="mx-auto max-w-4xl">
          <motion.div {...fadeUp} className="text-center mb-12">
            <span className="text-xs font-bold uppercase tracking-[0.2em] text-blue-400">
              Questions &amp; Answers
            </span>
            <h2 className="mt-3 text-3xl sm:text-4xl font-extrabold silver-text">
              Frequently Asked Questions
            </h2>
          </motion.div>

          <div className="space-y-3">
            {FAQ_ITEMS.map((item, idx) => {
              const isOpen = openFaq === idx;
              return (
                <div key={item.q} className="glass-panel rounded-2xl overflow-hidden">
                  <button
                    type="button"
                    onClick={() => setOpenFaq(isOpen ? null : idx)}
                    aria-expanded={isOpen}
                    className="w-full px-6 py-5 text-left flex items-center justify-between gap-4"
                  >
                    <span className="font-bold text-white text-sm sm:text-base">{item.q}</span>
                    <ChevronDown
                      className={`h-5 w-5 text-blue-300 shrink-0 transition-transform ${
                        isOpen ? "rotate-180" : ""
                      }`}
                    />
                  </button>
                  <AnimatePresence initial={false}>
                    {isOpen && (
                      <motion.div
                        initial={{ height: 0, opacity: 0 }}
                        animate={{ height: "auto", opacity: 1 }}
                        exit={{ height: 0, opacity: 0 }}
                        transition={{ duration: 0.25 }}
                        className="overflow-hidden"
                      >
                        <div className="px-6 pb-5 text-sm text-slate-300 leading-relaxed">
                          {item.a}
                        </div>
                      </motion.div>
                    )}
                  </AnimatePresence>
                </div>
              );
            })}
          </div>
        </div>
      </section>

      {/* 16. Final Download CTA */}
      <section className="py-20 px-4 sm:px-6 text-center">
        <div className="mx-auto max-w-4xl glass-panel rounded-[36px] p-10 sm:p-14 space-y-6">
          <h2 className="text-3xl sm:text-5xl font-extrabold silver-text">
            Ready to Own Your Music?
          </h2>
          <p className="text-slate-300 max-w-xl mx-auto">
            Experience ad-free Android playback, offline downloads, and Liquid Glass craft
            with WAVESYNX v{RELEASE_INFO.version}.
          </p>
          <a
            href={RELEASE_INFO.apkDownloadPath}
            download={RELEASE_INFO.apkFileName}
            className="inline-flex items-center gap-3 rounded-full bg-blue-500 hover:bg-blue-400 text-slate-950 font-extrabold px-8 py-4 text-base transition-all shadow-[0_0_32px_rgba(59,130,246,0.45)]"
          >
            <Download className="h-5 w-5" />
            <span>Download WAVESYNX APK</span>
          </a>
        </div>
      </section>

      {/* 17. Complete Footer */}
      <footer className="mt-auto border-t border-white/10 py-12 px-4 sm:px-6 bg-[#030711]">
        <div className="mx-auto max-w-6xl flex flex-col md:flex-row items-start md:items-center justify-between gap-8">
          <div className="space-y-2">
            <div className="font-extrabold tracking-[0.22em] silver-text">WAVESYNX</div>
            <p className="text-xs text-slate-400">
              {RELEASE_INFO.tagline} · Published by {RELEASE_INFO.publisher}
            </p>
          </div>

          <div className="flex flex-wrap items-center gap-6 text-xs sm:text-sm text-slate-300">
            <a href="#features" className="hover:text-white">Features</a>
            <a href="#download" className="hover:text-white">Download</a>
            <a href="#faq" className="hover:text-white">FAQ</a>
            <Link href="/privacy" className="hover:text-white">Privacy Policy</Link>
            <Link href="/terms" className="hover:text-white">Terms of Use</Link>
            <a href={`mailto:${RELEASE_INFO.publisherEmail}`} className="hover:text-white">
              {RELEASE_INFO.publisherEmail}
            </a>
          </div>
        </div>
      </footer>
    </div>
  );
}
