"use client";

import { useState } from "react";
import { Menu, X, Download } from "lucide-react";
import { motion, AnimatePresence } from "framer-motion";

const NAV_LINKS = [
  { label: "Features", href: "#features" },
  { label: "Experience", href: "#experience" },
  { label: "Lyrics", href: "#lyrics" },
  { label: "Backup", href: "#backup" },
  { label: "FAQ", href: "#faq" },
];

export function Navbar() {
  const [open, setOpen] = useState(false);

  return (
    <header className="fixed top-4 inset-x-0 z-50 px-4 sm:px-6">
      <nav
        aria-label="Primary Navigation"
        className="mx-auto max-w-6xl glass-panel rounded-full px-4 sm:px-6 py-3 flex items-center justify-between"
      >
        <a href="#top" className="flex items-center gap-3 group">
          <div className="h-9 w-9 rounded-xl bg-[#091A31] border border-blue-400/30 flex items-center justify-center shadow-inner">
            <svg viewBox="0 0 64 64" className="h-6 w-6" aria-hidden="true">
              <path
                d="M10 32 C16 14, 24 14, 29 32 C34 50, 41 50, 46 32 C49 20, 53 22, 56 32"
                fill="none"
                stroke="#5CA9FF"
                strokeWidth="5"
                strokeLinecap="round"
                strokeLinejoin="round"
              />
              <path
                d="M14 32 C19 42, 24 42, 29 32 C34 22, 40 22, 45 32 C48 39, 51 38, 54 32"
                fill="none"
                stroke="#C5D2DF"
                strokeOpacity="0.65"
                strokeWidth="2.8"
                strokeLinecap="round"
                strokeLinejoin="round"
              />
              <circle cx="32" cy="32" r="3.4" fill="#EDF5FF" />
            </svg>
          </div>
          <span className="font-extrabold tracking-[0.22em] text-sm sm:text-base silver-text">
            WAVESYNX
          </span>
        </a>

        <ul className="hidden md:flex items-center gap-7 text-sm font-medium text-slate-300">
          {NAV_LINKS.map((item) => (
            <li key={item.href}>
              <a
                href={item.href}
                className="hover:text-white transition-colors duration-200"
              >
                {item.label}
              </a>
            </li>
          ))}
        </ul>

        <div className="flex items-center gap-2">
          <a
            href="#download"
            className="hidden sm:inline-flex items-center gap-2 rounded-full bg-blue-500 hover:bg-blue-400 text-slate-950 font-bold text-xs sm:text-sm px-4 py-2 transition-all shadow-[0_0_24px_rgba(59,130,246,0.4)]"
          >
            <Download className="h-4 w-4" />
            <span>Download APK</span>
          </a>

          <button
            type="button"
            onClick={() => setOpen((v) => !v)}
            aria-label="Toggle navigation menu"
            aria-expanded={open}
            className="md:hidden inline-flex h-10 w-10 items-center justify-center rounded-full border border-white/15 bg-white/5 text-slate-200"
          >
            {open ? <X className="h-5 w-5" /> : <Menu className="h-5 w-5" />}
          </button>
        </div>
      </nav>

      <AnimatePresence>
        {open && (
          <motion.div
            initial={{ opacity: 0, y: -10 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0, y: -10 }}
            className="md:hidden mx-auto max-w-6xl mt-3 glass-panel rounded-3xl p-5 flex flex-col gap-3"
          >
            {NAV_LINKS.map((item) => (
              <a
                key={item.href}
                href={item.href}
                onClick={() => setOpen(false)}
                className="px-3 py-2 rounded-xl text-slate-200 hover:bg-white/10 font-medium"
              >
                {item.label}
              </a>
            ))}
            <a
              href="#download"
              onClick={() => setOpen(false)}
              className="mt-1 inline-flex items-center justify-center gap-2 rounded-full bg-blue-500 text-slate-950 font-bold py-3 text-sm"
            >
              <Download className="h-4 w-4" />
              <span>Download APK v6.1.0</span>
            </a>
          </motion.div>
        )}
      </AnimatePresence>
    </header>
  );
}
