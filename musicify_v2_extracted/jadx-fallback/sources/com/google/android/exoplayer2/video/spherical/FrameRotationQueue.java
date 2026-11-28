package com.google.android.exoplayer2.video.spherical;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FrameRotationQueue {
    private final float[] recenterMatrix;
    private boolean recenterMatrixComputed;
    private final float[] rotationMatrix;
    private final com.google.android.exoplayer2.util.TimedValueQueue<float[]> rotations;

    public FrameRotationQueue() {
            r2 = this;
            r2.<init>()
            r0 = 16
            float[] r1 = new float[r0]
            r2.recenterMatrix = r1
            float[] r0 = new float[r0]
            r2.rotationMatrix = r0
            com.google.android.exoplayer2.util.TimedValueQueue r0 = new com.google.android.exoplayer2.util.TimedValueQueue
            r0.<init>()
            r2.rotations = r0
            return
    }

    public static void computeRecenterMatrix(float[] r6, float[] r7) {
            r0 = 0
            android.opengl.Matrix.setIdentityM(r6, r0)
            r1 = 10
            r2 = r7[r1]
            float r2 = r2 * r2
            r3 = 8
            r4 = r7[r3]
            float r4 = r4 * r4
            float r4 = r4 + r2
            double r4 = (double) r4
            double r4 = java.lang.Math.sqrt(r4)
            float r2 = (float) r4
            r4 = r7[r1]
            float r5 = r4 / r2
            r6[r0] = r5
            r7 = r7[r3]
            float r0 = r7 / r2
            r5 = 2
            r6[r5] = r0
            float r7 = -r7
            float r7 = r7 / r2
            r6[r3] = r7
            float r4 = r4 / r2
            r6[r1] = r4
            return
    }

    private static void getRotationMatrixFromAngleAxis(float[] r12, float[] r13) {
            r0 = 0
            r1 = r13[r0]
            r2 = 1
            r2 = r13[r2]
            float r2 = -r2
            r3 = 2
            r13 = r13[r3]
            float r13 = -r13
            float r3 = android.opengl.Matrix.length(r1, r2, r13)
            r4 = 0
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 == 0) goto L26
            double r4 = (double) r3
            double r4 = java.lang.Math.toDegrees(r4)
            float r8 = (float) r4
            float r9 = r1 / r3
            float r10 = r2 / r3
            float r11 = r13 / r3
            r7 = 0
            r6 = r12
            android.opengl.Matrix.setRotateM(r6, r7, r8, r9, r10, r11)
            return
        L26:
            r6 = r12
            android.opengl.Matrix.setIdentityM(r6, r0)
            return
    }

    public boolean pollRotationMatrix(float[] r8, long r9) {
            r7 = this;
            com.google.android.exoplayer2.util.TimedValueQueue<float[]> r0 = r7.rotations
            java.lang.Object r9 = r0.pollFloor(r9)
            float[] r9 = (float[]) r9
            if (r9 != 0) goto Lc
            r7 = 0
            return r7
        Lc:
            float[] r10 = r7.rotationMatrix
            getRotationMatrixFromAngleAxis(r10, r9)
            boolean r9 = r7.recenterMatrixComputed
            r10 = 1
            if (r9 != 0) goto L1f
            float[] r9 = r7.recenterMatrix
            float[] r0 = r7.rotationMatrix
            computeRecenterMatrix(r9, r0)
            r7.recenterMatrixComputed = r10
        L1f:
            float[] r3 = r7.recenterMatrix
            float[] r5 = r7.rotationMatrix
            r6 = 0
            r2 = 0
            r4 = 0
            r1 = r8
            android.opengl.Matrix.multiplyMM(r1, r2, r3, r4, r5, r6)
            return r10
    }

    public void reset() {
            r1 = this;
            com.google.android.exoplayer2.util.TimedValueQueue<float[]> r0 = r1.rotations
            r0.clear()
            r0 = 0
            r1.recenterMatrixComputed = r0
            return
    }

    public void setRotation(long r1, float[] r3) {
            r0 = this;
            com.google.android.exoplayer2.util.TimedValueQueue<float[]> r0 = r0.rotations
            r0.add(r1, r3)
            return
    }
}
