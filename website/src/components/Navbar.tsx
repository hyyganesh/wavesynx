import { useEffect, useState } from "react";
import { Download, Menu, X } from "lucide-react";
import { AnimatePresence, motion } from "framer-motion";

const NAV_ITEMS = [
  { id: "home", label: "Home" },
  { id: "features", label: "Features" },
  { id: "experience", label: "Experience" },
  { id: "privacy", label: "Privacy" },
  { id: "download", label: "Download" },
  { id: "contact", label: "Contact" },
];

export function Navbar() {
  const [activeId, setActiveId] = useState("home");
  const [menuOpen, setMenuOpen] = useState(false);

  useEffect(() => {
    const sections = NAV_ITEMS.map((item) => document.getElementById(item.id)).filter(
      Boolean
    ) as HTMLElement[];

    if (sections.length === 0) return;

    const observer = new IntersectionObserver(
      (entries) => {
        const visible = entries
          .filter((e) => e.isIntersecting)
          .sort((a, b) => b.intersectionRatio - a.intersectionRatio);
        if (visible[0]?.target?.id) {
          setActiveId(visible[0].target.id);
        }
      },
      { rootMargin: "-30% 0px -55% 0px", threshold: [0.15, 0.4, 0.7] }
    );

    sections.forEach((sec) => observer.observe(sec));
    return () => observer.disconnect();
  }, []);

  return (
    <header className="fixed top-4 inset-x-0 z-50 px-4 sm:px-6">
      <nav
        aria-label="Primary Navigation"
        className="mx-auto max-w-6xl glass-panel rounded-full px-4 sm:px-6 py-3 flex items-center justify-between"
      >
        <a href="#home" className="flex items-center gap-3">
          <div className="h-9 w-9 rounded-xl bg-[#101B38] border border-[#367BFF]/40 flex items-center justify-center shadow-[0_0_18px_rgba(54,123,255,0.28)]">
            <svg viewBox="0 0 64 64" className="h-6 w-6" aria-hidden="true">
              <path
                d="M10 32 C16 14, 24 14, 29 32 C34 50, 41 50, 46 32 C49 20, 53 22, 56 32"
                fill="none"
                stroke="#367BFF"
                strokeWidth="5"
                strokeLinecap="round"
                strokeLinejoin="round"
              />
              <path
                d="M14 32 C19 42, 24 42, 29 32 C34 22, 40 22, 45 32 C48 39, 51 38, 54 32"
                fill="none"
                stroke="#C7D0DF"
                strokeOpacity="0.7"
                strokeWidth="2.8"
                strokeLinecap="round"
                strokeLinejoin="round"
              />
              <circle cx="32" cy="32" r="3.4" fill="#FFFFFF" />
            </svg>
          </div>
          <span className="font-extrabold tracking-[0.22em] text-sm sm:text-base silver-heading">
            WAVESYNX
          </span>
        </a>

        <ul className="hidden lg:flex items-center gap-2 text-sm font-medium">
          {NAV_ITEMS.map((item) => {
            const isActive = activeId === item.id;
            return (
              <li key={item.id}>
                <a
                  href={`#${item.id}`}
                  className={`px-3.5 py-1.5 rounded-full transition-all duration-200 ${
                    isActive
                      ? "bg-[#367BFF]/20 text-white border border-[#367BFF]/45 shadow-[0_0_16px_rgba(54,123,255,0.25)]"
                      : "text-[#C7D0DF] hover:text-white"
                  }`}
                >
                  {item.label}
                </a>
              </li>
            );
          })}
        </ul>

        <div className="flex items-center gap-2">
          <a
            href="#download"
            className="hidden sm:inline-flex items-center gap-2 rounded-full bg-[#367BFF] hover:bg-[#4e8cff] text-white font-bold text-xs sm:text-sm px-4 py-2 transition-all shadow-[0_0_24px_rgba(54,123,255,0.45)]"
          >
            <Download className="h-4 w-4" />
            <span>Download APK</span>
          </a>

          <button
            type="button"
            onClick={() => setMenuOpen((v) => !v)}
            aria-label="Toggle Menu"
            aria-expanded={menuOpen}
            className="lg:hidden inline-flex h-10 w-10 items-center justify-center rounded-full border border-[#C7D0DF]/20 bg-white/5 text-white"
          >
            {menuOpen ? <X className="h-5 w-5" /> : <Menu className="h-5 w-5" />}
          </button>
        </div>
      </nav>

      <AnimatePresence>
        {menuOpen && (
          <motion.div
            initial={{ opacity: 0, y: -8 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0, y: -8 }}
            className="lg:hidden mx-auto max-w-6xl mt-3 glass-panel rounded-3xl p-4 flex flex-col gap-1.5"
          >
            {NAV_ITEMS.map((item) => {
              const isActive = activeId === item.id;
              return (
                <a
                  key={item.id}
                  href={`#${item.id}`}
                  onClick={() => setMenuOpen(false)}
                  className={`px-4 py-2.5 rounded-xl text-sm font-semibold ${
                    isActive ? "bg-[#367BFF]/20 text-white" : "text-[#C7D0DF] hover:bg-white/5"
                  }`}
                >
                  {item.label}
                </a>
              );
            })}
          </motion.div>
        )}
      </AnimatePresence>
    </header>
  );
}
