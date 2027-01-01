import fs from "node:fs";
import path from "node:path";
import { WavesynxLanding } from "@/components/WavesynxLanding";
import { RELEASE_INFO } from "@/data/release";

function getApkSizeLabel(): string {
  try {
    const apkPath = path.join(process.cwd(), "public", "releases", RELEASE_INFO.apkFileName);
    const stats = fs.statSync(apkPath);
    const mb = stats.size / (1024 * 1024);
    return `${mb.toFixed(1)} MB`;
  } catch {
    return RELEASE_INFO.apkSize;
  }
}

export default function HomePage() {
  const apkSizeLabel = getApkSizeLabel();
  return <WavesynxLanding apkSizeLabel={apkSizeLabel} />;
}
