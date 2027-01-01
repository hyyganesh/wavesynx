import Link from "next/link";
import { RELEASE_INFO } from "@/data/release";

export default function PrivacyPage() {
  return (
    <main className="min-h-screen px-4 sm:px-6 py-16">
      <div className="mx-auto max-w-3xl glass-panel rounded-3xl p-8 sm:p-10 space-y-6">
        <Link href="/" className="text-sm font-semibold text-blue-400 hover:text-blue-300">
          ← Back to WAVESYNX
        </Link>
        <h1 className="text-3xl font-extrabold silver-text">Privacy Policy</h1>
        <p className="text-sm text-slate-300 leading-relaxed">
          WAVESYNX ({RELEASE_INFO.domain}) is published by {RELEASE_INFO.publisher}. Your
          playlists, local audio, offline downloads, and JSON backup files remain on your
          device under your control.
        </p>
        <p className="text-sm text-slate-300 leading-relaxed">
          Optional crash reporting or scrobbling integrations are controlled directly inside
          WAVESYNX Settings. For privacy questions, contact{" "}
          <a className="text-blue-400 underline" href={`mailto:${RELEASE_INFO.publisherEmail}`}>
            {RELEASE_INFO.publisherEmail}
          </a>.
        </p>
      </div>
    </main>
  );
}
