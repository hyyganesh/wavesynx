import Link from "next/link";
import { RELEASE_INFO } from "@/data/release";

export default function TermsPage() {
  return (
    <main className="min-h-screen px-4 sm:px-6 py-16">
      <div className="mx-auto max-w-3xl glass-panel rounded-3xl p-8 sm:p-10 space-y-6">
        <Link href="/" className="text-sm font-semibold text-blue-400 hover:text-blue-300">
          ← Back to WAVESYNX
        </Link>
        <h1 className="text-3xl font-extrabold silver-text">Terms of Use</h1>
        <p className="text-sm text-slate-300 leading-relaxed">
          WAVESYNX is provided by {RELEASE_INFO.publisher} for personal music playback and
          library organization on Android devices. Users are responsible for ensuring they
          have rights to any local or downloaded media stored on their device.
        </p>
        <p className="text-sm text-slate-300 leading-relaxed">
          Support inquiries may be sent to{" "}
          <a className="text-blue-400 underline" href={`mailto:${RELEASE_INFO.publisherEmail}`}>
            {RELEASE_INFO.publisherEmail}
          </a>.
        </p>
      </div>
    </main>
  );
}
