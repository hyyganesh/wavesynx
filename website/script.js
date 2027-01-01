document.addEventListener("DOMContentLoaded", () => {
  const menuToggle = document.getElementById("menuToggle");
  const mobileMenu = document.getElementById("mobileMenu");

  if (menuToggle && mobileMenu) {
    menuToggle.addEventListener("click", () => {
      const expanded = mobileMenu.classList.toggle("open");
      menuToggle.setAttribute("aria-expanded", String(expanded));
    });

    mobileMenu.querySelectorAll("a").forEach((link) => {
      link.addEventListener("click", () => {
        mobileMenu.classList.remove("open");
        menuToggle.setAttribute("aria-expanded", "false");
      });
    });
  }

  // Expandable FAQ accordion
  document.querySelectorAll(".faq-btn").forEach((btn) => {
    btn.addEventListener("click", () => {
      const item = btn.closest(".faq-item");
      if (!item) return;
      const isOpen = item.classList.toggle("open");
      btn.setAttribute("aria-expanded", String(isOpen));
      const icon = btn.querySelector(".faq-icon");
      if (icon) icon.textContent = isOpen ? "−" : "+";
    });
  });

  // Scroll reveal
  const prefersReducedMotion = window.matchMedia("(prefers-reduced-motion: reduce)").matches;
  const reveals = document.querySelectorAll(".reveal");
  if (!prefersReducedMotion && "IntersectionObserver" in window) {
    const observer = new IntersectionObserver(
      (entries) => {
        entries.forEach((entry) => {
          if (entry.isIntersecting) {
            entry.target.classList.add("visible");
            observer.unobserve(entry.target);
          }
        });
      },
      { threshold: 0.12 }
    );
    reveals.forEach((el) => observer.observe(el));
  } else {
    reveals.forEach((el) => el.classList.add("visible"));
  }

  // Download feedback & error handling
  const downloadBtn = document.getElementById("directDownloadBtn");
  const downloadStatus = document.getElementById("downloadStatus");
  if (downloadBtn && downloadStatus) {
    downloadBtn.addEventListener("click", () => {
      downloadStatus.textContent = "Starting WAVESYNX v6.1.0 APK download…";
      setTimeout(() => {
        if (downloadStatus.textContent.includes("Starting")) {
          downloadStatus.innerHTML =
            'If the download did not start automatically, <a href="https://github.com/hyyganesh/wavesynx/releases/download/v6.1.0-wavesynx/WAVESYNX-v6.1.0-release.apk" style="color:#5ca9ff;text-decoration:underline;">use the direct release mirror</a>.';
        }
      }, 3500);
    });
  }
});
