import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  metadataBase: new URL("https://wavesynx.com"),
  title: "WAVESYNX — Feel Every Beat. Own Your Music.",
  description:
    "WAVESYNX is a distraction-free Android music player with zero ads, offline playback, word-synced lyrics, user-controlled JSON backup & restore, and Liquid Glass design.",
  keywords: [
    "WAVESYNX",
    "Android Music Player",
    "Offline Music Player",
    "Zero Ads Music App",
    "Word-Synced Lyrics",
    "SWAG Publishers",
  ],
  openGraph: {
    title: "WAVESYNX — Feel Every Beat. Own Your Music.",
    description:
      "Zero ads. Offline music playback. Word-synced lyrics. User-controlled offline backup & restore for Android.",
    url: "https://wavesynx.com",
    siteName: "WAVESYNX",
    type: "website",
  },
  icons: {
    icon: "/favicon.svg",
  },
};

export default function RootLayout({
  children,
}: Readonly<{
  children: React.ReactNode;
}>) {
  return (
    <html lang="en" className="dark">
      <body className="antialiased selection:bg-blue-500/30 selection:text-white">
        {children}
      </body>
    </html>
  );
}
