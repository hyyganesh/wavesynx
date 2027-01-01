import { useState } from "react";
import { MotionConfig, motion } from "framer-motion";
import {
  ArrowRight,
  Ban,
  Download,
  HardDriveDownload,
  Layers,
  ListMusic,
  Lock,
  Mail,
  Pause,
  Play,
  ShieldCheck,
  Sliders,
  Smartphone,
  Sparkles,
  WifiOff,
} from "lucide-react";
import { Navbar } from "./components/Navbar";
import { PhoneShowcase, ShowcaseScreen } from "./components/PhoneShowcase";
import { WaveformVisualizer } from "./components/WaveformVisualizer";
import { FEATURES, PRIVACY_PILLARS, RELEASE_CONFIG } from "./data/release";

const FEATURE_ICONS = [Ban, WifiOff, HardDriveDownload, ListMusic, Sparkles, Sliders];

const fadeUp = {
  initial: { opacity: 0, y: 24 },
  whileInView: { opacity: 1, y: 0 },
  viewport: { once: true, amount: 0.2 },
  transition: { duration: 0.6, ease: [0.22, 1, 0.36, 1] as const },
};

export default function App() {
  const [heroPlaying, setHeroPlaying] = useState(true);
  const [showcaseScreen, setShowcaseScreen] = useState<ShowcaseScreen>("nowPlaying");

  return (
    <MotionConfig reducedMotion="user">
      <div className="min-h-screen flex flex-col bg-[#070B18] text-white">
        <Navbar />

        {/* 1. HERO SECTION */}
        <section id="home" className="relative pt-32 pb-24 sm:pt-40 sm:pb-28 px-4 sm:px-6 overflow-hidden">
          <div className="pointer-events-none absolute inset-0 bg-[radial-gradient(ellipse_at_top,rgba(54,123,255,0.24),transparent_60%)]" />
          <div className="mx-auto max-w-6xl relative z-10 grid lg:grid-cols-12 gap-12 items-center">
            <motion.div
              initial={{ opacity: 0, y: 24 }}
              animate={{ opacity: 1, y: 0 }}
              transition={{ duration: 0.7 }}
              className="lg:col-span-7 space-y-6"
            >
              <div className="inline-flex items-center gap-3 rounded-full border border-[#367BFF]/40 bg-[#101B38]/80 px-4 py-1.5 text-xs font-semibold tracking-widest uppercase text-[#C7D0DF]">
                <span className="h-2 w-2 rounded-full bg-[#367BFF] animate-pulse" />
                <span>{RELEASE_CONFIG.tagline}</span>
              </div>

              <h1 className="text-4xl sm:text-6xl font-extrabold tracking-tight leading-[1.05] silver-heading">
                FEEL EVERY BEAT.
                <br />
                OWN EVERY WAVE.
              </h1>

              <p className="text-base sm:text-lg text-[#C7D0DF] max-w-xl leading-relaxed">
                Experience music without limits. Discover a powerful, beautifully designed
                music player built around your music, your freedom and your experience.
              </p>

              <div className="flex flex-wrap items-center gap-4 pt-2">
                <a
                  href="#download"
                  className="inline-flex items-center gap-2.5 rounded-full bg-[#367BFF] hover:bg-[#4e8cff] text-white font-bold px-7 py-3.5 text-sm sm:text-base transition-all shadow-[0_0_32px_rgba(54,123,255,0.5)]"
                >
                  <Download className="h-4 w-4" />
                  <span>Download APK</span>
                </a>
                <a
                  href="#features"
                  className="inline-flex items-center gap-2 rounded-full border border-[#C7D0DF]/25 bg-white/5 hover:bg-white/10 text-white font-semibold px-6 py-3.5 text-sm sm:text-base transition-all"
                >
                  <span>Explore Features</span>
                  <ArrowRight className="h-4 w-4" />
                </a>
              </div>
            </motion.div>

            {/* Floating Hero Player Visual & Waveform */}
            <motion.div
              initial={{ opacity: 0, scale: 0.96 }}
              animate={{ opacity: 1, scale: 1 }}
              transition={{ duration: 0.75 }}
              className="lg:col-span-5"
            >
              <div className="glass-panel rounded-[36px] p-6 sm:p-8 space-y-6 relative overflow-hidden">
                <div className="flex items-center justify-between">
                  <div className="flex items-center gap-3">
                    <div className="h-11 w-11 rounded-2xl bg-[#101B38] border border-[#367BFF]/40 flex items-center justify-center">
                      <Sparkles className="h-5 w-5 text-[#367BFF]" />
                    </div>
                    <div>
                      <div className="text-sm font-bold text-white">WAVESYNX Player</div>
                      <div className="text-xs text-[#C7D0DF]">
                        v{RELEASE_CONFIG.version} · Zero Ads · Offline Ready
                      </div>
                    </div>
                  </div>
                  <button
                    type="button"
                    onClick={() => setHeroPlaying((p) => !p)}
                    aria-label={heroPlaying ? "Pause waveform" : "Play waveform"}
                    className="h-11 w-11 rounded-full bg-[#367BFF] text-white flex items-center justify-center shadow-[0_0_24px_rgba(54,123,255,0.5)]"
                  >
                    {heroPlaying ? <Pause className="h-4 w-4" /> : <Play className="h-4 w-4 ml-0.5" />}
                  </button>
                </div>

                <div className="rounded-2xl bg-[#070B18]/80 border border-white/10 py-4">
                  <WaveformVisualizer active={heroPlaying} />
                </div>

                <div className="grid grid-cols-3 gap-2.5 text-center text-xs">
                  <div className="rounded-2xl bg-white/5 border border-white/10 py-3">
                    <div className="font-extrabold text-white">0 Ads</div>
                    <div className="text-[#C7D0DF] text-[11px]">Uninterrupted</div>
                  </div>
                  <div className="rounded-2xl bg-white/5 border border-white/10 py-3">
                    <div className="font-extrabold text-white">Offline</div>
                    <div className="text-[#C7D0DF] text-[11px]">Local &amp; Saved</div>
                  </div>
                  <div className="rounded-2xl bg-white/5 border border-white/10 py-3">
                    <div className="font-extrabold text-white">JSON</div>
                    <div className="text-[#C7D0DF] text-[11px]">Backup &amp; Restore</div>
                  </div>
                </div>
              </div>
            </motion.div>
          </div>
        </section>

        {/* 2. APP SHOWCASE */}
        <section className="py-20 px-4 sm:px-6">
          <div className="mx-auto max-w-6xl grid lg:grid-cols-12 gap-12 items-center">
            <motion.div {...fadeUp} className="lg:col-span-6 space-y-5">
              <span className="text-xs font-bold uppercase tracking-[0.2em] text-[#367BFF]">
                App Showcase
              </span>
              <h2 className="text-3xl sm:text-5xl font-extrabold silver-heading">
                Crafted Around the Three-Part Liquid Glass Dock.
              </h2>
              <p className="text-[#C7D0DF] leading-relaxed">
                Switch seamlessly between Home, Music Library, Playlists, and Now Playing. Every
                surface uses Midnight Navy glassmorphism, electric-blue accents, and responsive
                spring animations.
              </p>
              <ul className="space-y-2.5 text-sm text-[#C7D0DF]">
                <li>• Independent circular Home &amp; Search dock buttons</li>
                <li>• Central 3-icon frosted capsule with animated active indicator</li>
                <li>• Smooth transitions from mini-player to full-screen Now Playing</li>
              </ul>
            </motion.div>
            <div className="lg:col-span-6">
              <PhoneShowcase
                activeScreen={showcaseScreen}
                onSelectScreen={setShowcaseScreen}
              />
            </div>
          </div>
        </section>

        {/* 3. FEATURES SECTION */}
        <section id="features" className="py-20 px-4 sm:px-6">
          <div className="mx-auto max-w-6xl">
            <motion.div {...fadeUp} className="max-w-2xl mb-12">
              <span className="text-xs font-bold uppercase tracking-[0.2em] text-[#367BFF]">
                Core Features
              </span>
              <h2 className="mt-3 text-3xl sm:text-4xl font-extrabold silver-heading">
                Designed for Pure, Distraction-Free Listening.
              </h2>
            </motion.div>

            <div className="grid sm:grid-cols-2 lg:grid-cols-3 gap-6">
              {FEATURES.map((feat, idx) => {
                const Icon = FEATURE_ICONS[idx % FEATURE_ICONS.length];
                return (
                  <motion.div
                    key={feat.id}
                    {...fadeUp}
                    whileHover={{ y: -4 }}
                    className="glass-panel rounded-3xl p-7 space-y-3 hover:border-[#367BFF]/50 transition-colors"
                  >
                    <div className="h-11 w-11 rounded-2xl bg-[#367BFF]/15 border border-[#367BFF]/35 flex items-center justify-center text-[#367BFF]">
                      <Icon className="h-5 w-5" />
                    </div>
                    <h3 className="text-xl font-bold text-white">{feat.title}</h3>
                    <p className="text-sm text-[#C7D0DF] leading-relaxed">{feat.description}</p>
                  </motion.div>
                );
              })}
            </div>
          </div>
        </section>

        {/* 4. MUSIC EXPERIENCE SECTION */}
        <section id="experience" className="py-20 px-4 sm:px-6">
          <div className="mx-auto max-w-6xl glass-panel rounded-[36px] p-8 sm:p-12 space-y-8 relative overflow-hidden">
            <div className="pointer-events-none absolute -right-24 -top-24 h-72 w-72 rounded-full bg-[#367BFF]/20 blur-3xl" />
            <motion.div {...fadeUp} className="max-w-2xl space-y-3">
              <span className="text-xs font-bold uppercase tracking-[0.2em] text-[#367BFF]">
                Music Experience
              </span>
              <h2 className="text-3xl sm:text-4xl font-extrabold silver-heading">
                Adaptive Artwork, Synced Controls &amp; Custom Typography.
              </h2>
              <p className="text-[#C7D0DF] leading-relaxed">
                From full-bleed album artwork and background MediaSession controls to custom
                `.ttf`/`.otf` font imports and word-synced lyrics, every detail stays fluid.
              </p>
            </motion.div>
            <div className="rounded-3xl bg-[#070B18]/80 border border-white/10 p-6">
              <WaveformVisualizer active />
            </div>
          </div>
        </section>

        {/* 5. PRIVACY AND FREEDOM SECTION */}
        <section id="privacy" className="py-20 px-4 sm:px-6">
          <div className="mx-auto max-w-6xl">
            <motion.div {...fadeUp} className="max-w-2xl mb-12 space-y-3">
              <div className="inline-flex items-center gap-2 text-xs font-bold uppercase tracking-[0.2em] text-[#367BFF]">
                <Lock className="h-4 w-4" />
                <span>Privacy &amp; Freedom</span>
              </div>
              <h2 className="text-3xl sm:text-5xl font-extrabold silver-heading">
                YOUR MUSIC. YOUR CONTROL.
              </h2>
            </motion.div>

            <div className="grid sm:grid-cols-2 gap-6">
              {PRIVACY_PILLARS.map((item) => (
                <motion.div key={item.title} {...fadeUp} className="glass-panel rounded-3xl p-7 space-y-2">
                  <div className="flex items-center gap-2.5 text-white font-bold text-lg">
                    <ShieldCheck className="h-5 w-5 text-[#367BFF]" />
                    <span>{item.title}</span>
                  </div>
                  <p className="text-sm text-[#C7D0DF] leading-relaxed">{item.description}</p>
                </motion.div>
              ))}
            </div>
          </div>
        </section>

        {/* 6. DOWNLOAD SECTION */}
        <section id="download" className="py-24 px-4 sm:px-6">
          <div className="mx-auto max-w-6xl glass-panel rounded-[36px] p-8 sm:p-12 border border-[#367BFF]/35">
            <div className="grid lg:grid-cols-12 gap-10 items-start">
              <div className="lg:col-span-7 space-y-5">
                <div className="inline-flex items-center gap-2 rounded-full bg-[#367BFF]/15 border border-[#367BFF]/35 px-3.5 py-1 text-xs font-bold text-[#C7D0DF]">
                  <Smartphone className="h-3.5 w-3.5 text-[#367BFF]" />
                  <span>Official Android APK</span>
                </div>
                <h2 className="text-3xl sm:text-5xl font-extrabold silver-heading">
                  YOUR NEXT MUSIC EXPERIENCE STARTS HERE.
                </h2>
                <p className="text-[#C7D0DF] text-base sm:text-lg">
                  Download WAVESYNX and experience music your way.
                </p>

                <div className="grid grid-cols-2 sm:grid-cols-3 gap-3 pt-1">
                  <div className="rounded-2xl bg-white/5 border border-white/10 p-3.5">
                    <div className="text-[11px] uppercase tracking-wider text-[#C7D0DF]">Version</div>
                    <div className="text-sm font-bold text-white mt-0.5">
                      v{RELEASE_CONFIG.version} (Build {RELEASE_CONFIG.buildNumber})
                    </div>
                  </div>
                  <div className="rounded-2xl bg-white/5 border border-white/10 p-3.5">
                    <div className="text-[11px] uppercase tracking-wider text-[#C7D0DF]">File Size</div>
                    <div className="text-sm font-bold text-white mt-0.5">{RELEASE_CONFIG.apkSize}</div>
                  </div>
                  <div className="rounded-2xl bg-white/5 border border-white/10 p-3.5 col-span-2 sm:col-span-1">
                    <div className="text-[11px] uppercase tracking-wider text-[#C7D0DF]">Compatibility</div>
                    <div className="text-sm font-bold text-white mt-0.5">
                      {RELEASE_CONFIG.androidCompatibility}
                    </div>
                  </div>
                </div>

                <div className="pt-2">
                  <a
                    href={RELEASE_CONFIG.downloadUrl}
                    className="inline-flex items-center gap-3 rounded-full bg-[#367BFF] hover:bg-[#4e8cff] text-white font-extrabold px-8 py-4 text-base transition-all shadow-[0_0_36px_rgba(54,123,255,0.5)]"
                  >
                    <Download className="h-5 w-5" />
                    <span>Download {RELEASE_CONFIG.apkFileName}</span>
                  </a>
                </div>
              </div>

              <div className="lg:col-span-5 space-y-5">
                <div className="rounded-3xl bg-white/5 border border-white/10 p-6 space-y-3">
                  <h3 className="text-sm font-bold uppercase tracking-wider text-[#367BFF] flex items-center gap-2">
                    <Layers className="h-4 w-4" /> Release Notes
                  </h3>
                  <ul className="space-y-2 text-xs sm:text-sm text-[#C7D0DF]">
                    {RELEASE_CONFIG.releaseNotes.map((note) => (
                      <li key={note} className="flex items-start gap-2">
                        <span className="text-[#367BFF] mt-1">•</span>
                        <span>{note}</span>
                      </li>
                    ))}
                  </ul>
                </div>

                <div className="rounded-3xl bg-white/5 border border-white/10 p-6 space-y-3">
                  <h3 className="text-sm font-bold uppercase tracking-wider text-[#367BFF]">
                    Installation Instructions
                  </h3>
                  <ol className="space-y-2 text-xs sm:text-sm text-[#C7D0DF] list-decimal list-inside">
                    {RELEASE_CONFIG.installInstructions.map((step) => (
                      <li key={step}>{step}</li>
                    ))}
                  </ol>
                </div>
              </div>
            </div>
          </div>
        </section>

        {/* 7. CONTACT & FOOTER */}
        <footer id="contact" className="mt-auto border-t border-white/10 py-12 px-4 sm:px-6 bg-[#050812]">
          <div className="mx-auto max-w-6xl flex flex-col md:flex-row items-start md:items-center justify-between gap-8">
            <div className="space-y-2">
              <div className="font-extrabold tracking-[0.22em] silver-heading">WAVESYNX</div>
              <p className="text-xs text-[#C7D0DF]">
                {RELEASE_CONFIG.tagline} · Published by {RELEASE_CONFIG.publisher}
              </p>
            </div>

            <div className="flex flex-wrap items-center gap-6 text-xs sm:text-sm text-[#C7D0DF]">
              <a href="#home" className="hover:text-white">Home</a>
              <a href="#features" className="hover:text-white">Features</a>
              <a href="#experience" className="hover:text-white">Experience</a>
              <a href="#privacy" className="hover:text-white">Privacy</a>
              <a href="#download" className="hover:text-white">Download</a>
              <a
                href={`mailto:${RELEASE_CONFIG.contactEmail}`}
                className="inline-flex items-center gap-1.5 text-white hover:text-[#367BFF]"
              >
                <Mail className="h-4 w-4" />
                <span>{RELEASE_CONFIG.contactEmail}</span>
              </a>
            </div>
          </div>
        </footer>
      </div>
    </MotionConfig>
  );
}
