package com.google.android.exoplayer2.video.spherical;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Projection {
    public static final int DRAW_MODE_TRIANGLES = 0;
    public static final int DRAW_MODE_TRIANGLES_FAN = 2;
    public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
    public static final int POSITION_COORDS_PER_VERTEX = 3;
    public static final int TEXTURE_COORDS_PER_VERTEX = 2;
    public final com.google.android.exoplayer2.video.spherical.Projection.Mesh leftMesh;
    public final com.google.android.exoplayer2.video.spherical.Projection.Mesh rightMesh;
    public final boolean singleMesh;
    public final int stereoMode;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface DrawMode {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class Mesh {
        private final com.google.android.exoplayer2.video.spherical.Projection.SubMesh[] subMeshes;

        public Mesh(com.google.android.exoplayer2.video.spherical.Projection.SubMesh... r1) {
                r0 = this;
                r0.<init>()
                r0.subMeshes = r1
                return
        }

        public com.google.android.exoplayer2.video.spherical.Projection.SubMesh getSubMesh(int r1) {
                r0 = this;
                com.google.android.exoplayer2.video.spherical.Projection$SubMesh[] r0 = r0.subMeshes
                r0 = r0[r1]
                return r0
        }

        public int getSubMeshCount() {
                r0 = this;
                com.google.android.exoplayer2.video.spherical.Projection$SubMesh[] r0 = r0.subMeshes
                int r0 = r0.length
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SubMesh {
        public static final int VIDEO_TEXTURE_ID = 0;
        public final int mode;
        public final float[] textureCoords;
        public final int textureId;
        public final float[] vertices;

        public SubMesh(int r7, float[] r8, float[] r9, int r10) {
                r6 = this;
                r6.<init>()
                r6.textureId = r7
                int r7 = r8.length
                long r0 = (long) r7
                r2 = 2
                long r0 = r0 * r2
                int r7 = r9.length
                long r2 = (long) r7
                r4 = 3
                long r2 = r2 * r4
                int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r7 != 0) goto L15
                r7 = 1
                goto L16
            L15:
                r7 = 0
            L16:
                com.google.android.exoplayer2.util.Assertions.checkArgument(r7)
                r6.vertices = r8
                r6.textureCoords = r9
                r6.mode = r10
                return
        }

        public int getVertexCount() {
                r0 = this;
                float[] r0 = r0.vertices
                int r0 = r0.length
                int r0 = r0 / 3
                return r0
        }
    }

    public Projection(com.google.android.exoplayer2.video.spherical.Projection.Mesh r1, int r2) {
            r0 = this;
            r0.<init>(r1, r1, r2)
            return
    }

    public Projection(com.google.android.exoplayer2.video.spherical.Projection.Mesh r1, com.google.android.exoplayer2.video.spherical.Projection.Mesh r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.leftMesh = r1
            r0.rightMesh = r2
            r0.stereoMode = r3
            if (r1 != r2) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            r0.singleMesh = r1
            return
    }

    public static com.google.android.exoplayer2.video.spherical.Projection createEquirectangular(float r33, int r34, int r35, float r36, float r37, int r38) {
            r0 = r33
            r1 = r34
            r2 = r35
            r3 = r36
            r4 = r37
            r5 = 0
            int r6 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r8 = 1
            if (r6 <= 0) goto L12
            r6 = r8
            goto L13
        L12:
            r6 = 0
        L13:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r6)
            if (r1 < r8) goto L1a
            r6 = r8
            goto L1b
        L1a:
            r6 = 0
        L1b:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r6)
            if (r2 < r8) goto L22
            r6 = r8
            goto L23
        L22:
            r6 = 0
        L23:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r6)
            int r6 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r6 <= 0) goto L32
            r6 = 1127481344(0x43340000, float:180.0)
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 > 0) goto L32
            r6 = r8
            goto L33
        L32:
            r6 = 0
        L33:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r6)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 <= 0) goto L42
            r5 = 1135869952(0x43b40000, float:360.0)
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 > 0) goto L42
            r5 = r8
            goto L43
        L42:
            r5 = 0
        L43:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r5)
            double r5 = (double) r3
            double r5 = java.lang.Math.toRadians(r5)
            float r3 = (float) r5
            double r4 = (double) r4
            double r4 = java.lang.Math.toRadians(r4)
            float r4 = (float) r4
            float r5 = (float) r1
            float r5 = r3 / r5
            float r6 = (float) r2
            float r6 = r4 / r6
            int r9 = r2 + 1
            r10 = 2
            r11 = 2
            int r10 = H4.b.a(r9, r10, r11, r1)
            int r12 = r10 * 3
            float[] r12 = new float[r12]
            int r10 = r10 * r11
            float[] r10 = new float[r10]
            r13 = 0
            r14 = 0
            r15 = 0
        L6a:
            if (r13 >= r1) goto L11e
            float r7 = (float) r13
            float r7 = r7 * r5
            r16 = 1073741824(0x40000000, float:2.0)
            float r17 = r3 / r16
            float r7 = r7 - r17
            int r8 = r13 + 1
            float r11 = (float) r8
            float r11 = r11 * r5
            float r11 = r11 - r17
            r1 = 0
        L7b:
            if (r1 >= r9) goto L117
            r17 = r3
            r37 = r4
            r3 = 2
            r4 = 0
        L83:
            if (r4 >= r3) goto L109
            if (r4 != 0) goto L8b
            r3 = r7
        L88:
            r18 = r5
            goto L8d
        L8b:
            r3 = r11
            goto L88
        L8d:
            float r5 = (float) r1
            float r5 = r5 * r6
            r19 = 1078530011(0x40490fdb, float:3.1415927)
            float r19 = r5 + r19
            float r20 = r37 / r16
            r21 = r5
            float r5 = r19 - r20
            int r19 = r14 + 1
            r20 = r6
            r22 = r7
            double r6 = (double) r0
            r23 = r6
            double r5 = (double) r5
            double r25 = java.lang.Math.sin(r5)
            double r25 = r25 * r23
            r27 = r5
            double r5 = (double) r3
            double r29 = java.lang.Math.cos(r5)
            r31 = r5
            double r5 = r29 * r25
            float r3 = (float) r5
            float r3 = -r3
            r12[r14] = r3
            int r3 = r14 + 2
            double r5 = java.lang.Math.sin(r31)
            double r5 = r5 * r23
            float r5 = (float) r5
            r12[r19] = r5
            int r5 = r14 + 3
            double r6 = java.lang.Math.cos(r27)
            double r6 = r6 * r23
            double r23 = java.lang.Math.cos(r31)
            double r6 = r6 * r23
            float r6 = (float) r6
            r12[r3] = r6
            int r3 = r15 + 1
            float r6 = r21 / r37
            r10[r15] = r6
            int r6 = r15 + 2
            int r7 = r13 + r4
            float r7 = (float) r7
            float r7 = r7 * r18
            float r7 = r7 / r17
            r10[r3] = r7
            if (r1 != 0) goto Lea
            if (r4 == 0) goto Lef
        Lea:
            if (r1 != r2) goto Lfc
            r3 = 1
            if (r4 != r3) goto Lfc
        Lef:
            r3 = 3
            java.lang.System.arraycopy(r12, r14, r12, r5, r3)
            int r14 = r14 + 6
            r3 = 2
            java.lang.System.arraycopy(r10, r15, r10, r6, r3)
            int r15 = r15 + 4
            goto Lff
        Lfc:
            r3 = 2
            r14 = r5
            r15 = r6
        Lff:
            int r4 = r4 + 1
            r5 = r18
            r6 = r20
            r7 = r22
            goto L83
        L109:
            r18 = r5
            r20 = r6
            r22 = r7
            int r1 = r1 + 1
            r4 = r37
            r3 = r17
            goto L7b
        L117:
            r1 = r34
            r13 = r8
            r8 = 1
            r11 = 2
            goto L6a
        L11e:
            com.google.android.exoplayer2.video.spherical.Projection$SubMesh r0 = new com.google.android.exoplayer2.video.spherical.Projection$SubMesh
            r1 = 0
            r3 = 1
            r0.<init>(r1, r12, r10, r3)
            com.google.android.exoplayer2.video.spherical.Projection r1 = new com.google.android.exoplayer2.video.spherical.Projection
            com.google.android.exoplayer2.video.spherical.Projection$Mesh r2 = new com.google.android.exoplayer2.video.spherical.Projection$Mesh
            com.google.android.exoplayer2.video.spherical.Projection$SubMesh[] r0 = new com.google.android.exoplayer2.video.spherical.Projection.SubMesh[]{r0}
            r2.<init>(r0)
            r0 = r38
            r1.<init>(r2, r0)
            return r1
    }

    public static com.google.android.exoplayer2.video.spherical.Projection createEquirectangular(int r6) {
            r3 = 1127481344(0x43340000, float:180.0)
            r4 = 1135869952(0x43b40000, float:360.0)
            r0 = 1112014848(0x42480000, float:50.0)
            r1 = 36
            r2 = 72
            r5 = r6
            com.google.android.exoplayer2.video.spherical.Projection r6 = createEquirectangular(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
