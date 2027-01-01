export const RELEASE_INFO = {
  appName: "WAVESYNX",
  tagline: "Feel Every Beat. Own Your Music.",
  version: "6.2.0",
  buildNumber: 48,
  apkFileName: "WAVESYNX-v6.2.0-release.apk",
  apkDownloadPath: "/downloads/wavesynx.apk",
  apkSize: "Signed Release APK",
  androidCompatibility: "Android 10+ (API 29+)",
  publisher: "SWAG Publishers",
  publisherEmail: "swagpublishers@gmail.com",
  domain: "wavesynx.com",
  releaseNotes: [
    "Three-part Liquid Glass floating dockbar with animated active-tab indicator",
    "Centralized Typography & Fonts manager with custom .ttf/.otf import, size slider, and weight selector",
    "Vivo OriginOS / Funtouch OS MediaSession & Origin Island-compatible playback metadata",
    "Publisher Contact & Support section under Settings → About WAVESYNX",
    "Complete Midnight Navy, Electric Blue, and Metallic Silver brand identity",
  ],
  installSteps: [
    "Download WAVESYNX-v6.1.0-release.apk directly to your Android device.",
    "Open the downloaded APK from your browser downloads or file manager.",
    "If prompted, allow 'Install unknown apps' for your browser or file manager.",
    "Tap Install, launch WAVESYNX, and restore any existing offline backup JSON if upgrading.",
  ],
};

export const VERIFIED_STATS = [
  { label: "In-App Advertisements", value: 0, suffix: "", detail: "Zero audio or banner interruptions" },
  { label: "Latest Version", value: 6, suffix: ".2.0", detail: "Build 48 · Signed Android Release" },
  { label: "Minimum Android", value: 10, suffix: "+", detail: "API 29+ · Adaptive Liquid Glass UI" },
  { label: "Backup Ownership", value: 100, suffix: "%", detail: "Local JSON export & restore under your control" },
];

export const PROBLEMS_VS_SOLUTION = [
  {
    problem: "Forced ad breaks between tracks",
    solution: "Zero advertisements anywhere in the player, library, or discovery feeds.",
  },
  {
    problem: "Locked-in playlists & cloud-only libraries",
    solution: "User-controlled offline JSON backup and restore for playlists, likes, and settings.",
  },
  {
    problem: "Cluttered, heavy streaming interfaces",
    solution: "Midnight Navy Liquid Glass UI with a 3-part floating dockbar and custom typography.",
  },
  {
    problem: "Playback stops or loses controls in the background",
    solution: "Persistent MediaSession service, lock-screen controls, and OriginOS-compatible metadata.",
  },
];

export const LISTENING_STEPS = [
  {
    step: "01",
    title: "Search or Import Your Library",
    description:
      "Discover tracks, load local device audio, or restore your playlists and liked songs from a local JSON backup.",
  },
  {
    step: "02",
    title: "Download for Offline Freedom",
    description:
      "Save supported tracks locally with real-time download progress, pause/retry controls, and dedicated storage management.",
  },
  {
    step: "03",
    title: "Immerse in Pure Playback",
    description:
      "Enjoy adaptive artwork, word-synced lyrics, parametric EQ, background playback, and custom font styling.",
  },
];

export const CORE_FEATURES = [
  {
    title: "Zero Advertisements",
    desc: "No banner ads, no audio interruptions, and no sponsored pop-ups while listening.",
  },
  {
    title: "Offline Music Playback",
    desc: "Play downloaded tracks and local device audio seamlessly without an internet connection.",
  },
  {
    title: "Offline Backup & Restore",
    desc: "Export playlists, liked songs, and app preferences to a local JSON file and restore on any device.",
  },
  {
    title: "Playlists & Library Management",
    desc: "Create custom playlists, pin favorites, sort albums, and organize local or streamed collections.",
  },
  {
    title: "Adaptive Music Player",
    desc: "Full-bleed artwork, waveform seekbar, queue management, and smooth mini-to-full transitions.",
  },
  {
    title: "Search & Music Discovery",
    desc: "Fast unified search across songs, albums, artists, playlists, and your local library.",
  },
  {
    title: "Background Playback & Controls",
    desc: "MediaSession integration with rich notifications, lock-screen controls, and OriginOS compatibility.",
  },
  {
    title: "Word-Synced Lyrics",
    desc: "Follow along with synchronized line and word-level lyrics when available for the active track.",
  },
  {
    title: "Privacy-Focused Experience",
    desc: "Your library, downloads, and backups stay on your device under your control.",
  },
];

export const MOMENT_SCENARIOS = [
  {
    tag: "Study & Deep Focus",
    title: "Zero distractions when concentration matters",
    description:
      "No sudden volume-spiking ads or cluttered feeds. Queue your instrumental playlists, tune the equalizer, and lock your screen.",
  },
  {
    tag: "Travel & Flights",
    title: "Reliable offline playback anywhere",
    description:
      "Download albums and playlists before you depart. Local audio and offline downloads play smoothly even in airplane mode.",
  },
  {
    tag: "Everyday Listening",
    title: "Tailored to your style and device",
    description:
      "Switch between Google Sans, Outfit, Plus Jakarta Sans, or your own .ttf/.otf font while navigating with the floating Liquid Glass dock.",
  },
];

export const FAQ_ITEMS = [
  {
    q: "Is WAVESYNX really free of advertisements?",
    a: "Yes. WAVESYNX contains zero in-app banner ads, video ads, or audio ad interruptions.",
  },
  {
    q: "How does Offline Backup & Restore work?",
    a: "You can export your playlists, favorites, and app settings to a local JSON file in your device storage and restore them anytime—no mandatory cloud account required.",
  },
  {
    q: "Which Android versions are supported?",
    a: "WAVESYNX v6.1.0 supports Android 10 (API 29) and newer, including full edge-to-edge gesture navigation and adaptive icons.",
  },
  {
    q: "Does WAVESYNX support word-synced lyrics?",
    a: "Yes. When synchronized lyrics are available for a track, WAVESYNX displays smooth synced lyrics with customizable size and offset.",
  },
  {
    q: "How do I update WAVESYNX without losing my playlists or downloads?",
    a: "Download the latest signed APK from this page and install it over your existing WAVESYNX installation. Your local library, downloads, and settings are preserved.",
  },
  {
    q: "How can I contact the publisher for support?",
    a: "WAVESYNX is published by SWAG Publishers. You can reach us at swagpublishers@gmail.com or directly from Settings → About WAVESYNX inside the app.",
  },
];
