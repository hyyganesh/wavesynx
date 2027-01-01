import { motion, useReducedMotion } from "framer-motion";

const BAR_HEIGHTS = [24, 52, 36, 76, 44, 88, 60, 94, 50, 78, 40, 68, 32, 56, 28];

export function WaveformVisualizer({ active = true }: { active?: boolean }) {
  const reduced = useReducedMotion();

  return (
    <div
      className="flex items-center justify-center gap-1.5 h-14 px-4"
      aria-label="Animated audio waveform"
    >
      {BAR_HEIGHTS.map((height, i) => (
        <motion.span
          key={i}
          className="w-1.5 rounded-full bg-gradient-to-t from-[#367BFF] to-[#C7D0DF]"
          animate={
            active && !reduced
              ? {
                  height: [`${Math.max(18, height * 0.45)}%`, `${height}%`, `${Math.max(20, height * 0.5)}%`],
                  opacity: [0.65, 1, 0.7],
                }
              : { height: `${height * 0.65}%`, opacity: 0.75 }
          }
          transition={
            active && !reduced
              ? {
                  duration: 1.1 + (i % 4) * 0.22,
                  repeat: Infinity,
                  repeatType: "mirror",
                  ease: "easeInOut",
                  delay: i * 0.06,
                }
              : { duration: 0.2 }
          }
        />
      ))}
    </div>
  );
}
