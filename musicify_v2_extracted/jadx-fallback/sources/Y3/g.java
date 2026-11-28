package Y3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float[] f26631i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f26632j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float[] f26633k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Y3.g.a f26635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3.r f26636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26641h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.nio.FloatBuffer f26643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.nio.FloatBuffer f26644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f26645d;

        public a(Y3.e.b r5) {
                r4 = this;
                r4.<init>()
                float[] r0 = r5.f26629c
                int r1 = r0.length
                int r1 = r1 / 3
                r4.f26642a = r1
                int r1 = r0.length
                r2 = 4
                int r1 = r1 * r2
                java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocateDirect(r1)
                java.nio.ByteOrder r3 = java.nio.ByteOrder.nativeOrder()
                java.nio.ByteBuffer r1 = r1.order(r3)
                java.nio.FloatBuffer r1 = r1.asFloatBuffer()
                java.nio.FloatBuffer r0 = r1.put(r0)
                java.nio.Buffer r0 = r0.flip()
                java.nio.FloatBuffer r0 = (java.nio.FloatBuffer) r0
                r4.f26643b = r0
                float[] r0 = r5.f26630d
                int r1 = r0.length
                int r1 = r1 * r2
                java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocateDirect(r1)
                java.nio.ByteOrder r3 = java.nio.ByteOrder.nativeOrder()
                java.nio.ByteBuffer r1 = r1.order(r3)
                java.nio.FloatBuffer r1 = r1.asFloatBuffer()
                java.nio.FloatBuffer r0 = r1.put(r0)
                java.nio.Buffer r0 = r0.flip()
                java.nio.FloatBuffer r0 = (java.nio.FloatBuffer) r0
                r4.f26644c = r0
                r0 = 1
                int r5 = r5.f26628b
                if (r5 == r0) goto L58
                r0 = 2
                if (r5 == r0) goto L54
                r4.f26645d = r2
                return
            L54:
                r5 = 6
                r4.f26645d = r5
                return
            L58:
                r5 = 5
                r4.f26645d = r5
                return
        }
    }

    static {
            r0 = 9
            float[] r1 = new float[r0]
            r1 = {x0018: FILL_ARRAY_DATA , data: [1065353216, 0, 0, 0, -1082130432, 0, 0, 1065353216, 1065353216} // fill-array
            Y3.g.f26631i = r1
            float[] r1 = new float[r0]
            r1 = {x002e: FILL_ARRAY_DATA , data: [1065353216, 0, 0, 0, -1090519040, 0, 0, 1056964608, 1065353216} // fill-array
            Y3.g.f26632j = r1
            float[] r0 = new float[r0]
            r0 = {x0044: FILL_ARRAY_DATA , data: [1056964608, 0, 0, 0, -1082130432, 0, 0, 1065353216, 1065353216} // fill-array
            Y3.g.f26633k = r0
            return
    }

    public static boolean b(Y3.e r4) {
            Y3.e$a r0 = r4.f26622a
            Y3.e$b[] r0 = r0.f26626a
            int r1 = r0.length
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L1d
            r0 = r0[r2]
            int r0 = r0.f26627a
            if (r0 != 0) goto L1d
            Y3.e$a r4 = r4.f26623b
            Y3.e$b[] r4 = r4.f26626a
            int r0 = r4.length
            if (r0 != r3) goto L1d
            r4 = r4[r2]
            int r4 = r4.f26627a
            if (r4 != 0) goto L1d
            return r3
        L1d:
            return r2
    }

    public final void a() {
            r2 = this;
            C3.r r0 = new C3.r     // Catch: C3.C1000s.a -> L4e
            r0.<init>()     // Catch: C3.C1000s.a -> L4e
            r2.f26636c = r0     // Catch: C3.C1000s.a -> L4e
            java.lang.String r1 = "uMvpMatrix"
            int r0 = r0.f1809a     // Catch: C3.C1000s.a -> L4e
            int r0 = android.opengl.GLES20.glGetUniformLocation(r0, r1)     // Catch: C3.C1000s.a -> L4e
            r2.f26637d = r0     // Catch: C3.C1000s.a -> L4e
            C3.r r0 = r2.f26636c     // Catch: C3.C1000s.a -> L4e
            java.lang.String r1 = "uTexMatrix"
            int r0 = r0.f1809a     // Catch: C3.C1000s.a -> L4e
            int r0 = android.opengl.GLES20.glGetUniformLocation(r0, r1)     // Catch: C3.C1000s.a -> L4e
            r2.f26638e = r0     // Catch: C3.C1000s.a -> L4e
            C3.r r0 = r2.f26636c     // Catch: C3.C1000s.a -> L4e
            java.lang.String r1 = "aPosition"
            int r0 = r0.f1809a     // Catch: C3.C1000s.a -> L4e
            int r0 = android.opengl.GLES20.glGetAttribLocation(r0, r1)     // Catch: C3.C1000s.a -> L4e
            android.opengl.GLES20.glEnableVertexAttribArray(r0)     // Catch: C3.C1000s.a -> L4e
            C3.C1000s.a()     // Catch: C3.C1000s.a -> L4e
            r2.f26639f = r0     // Catch: C3.C1000s.a -> L4e
            C3.r r0 = r2.f26636c     // Catch: C3.C1000s.a -> L4e
            java.lang.String r1 = "aTexCoords"
            int r0 = r0.f1809a     // Catch: C3.C1000s.a -> L4e
            int r0 = android.opengl.GLES20.glGetAttribLocation(r0, r1)     // Catch: C3.C1000s.a -> L4e
            android.opengl.GLES20.glEnableVertexAttribArray(r0)     // Catch: C3.C1000s.a -> L4e
            C3.C1000s.a()     // Catch: C3.C1000s.a -> L4e
            r2.f26640g = r0     // Catch: C3.C1000s.a -> L4e
            C3.r r0 = r2.f26636c     // Catch: C3.C1000s.a -> L4e
            java.lang.String r1 = "uTexture"
            int r0 = r0.f1809a     // Catch: C3.C1000s.a -> L4e
            int r0 = android.opengl.GLES20.glGetUniformLocation(r0, r1)     // Catch: C3.C1000s.a -> L4e
            r2.f26641h = r0     // Catch: C3.C1000s.a -> L4e
            return
        L4e:
            r2 = move-exception
            java.lang.String r0 = "Failed to initialize the program"
            C3.C1005x.e(r0, r2)
            return
    }
}
