package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Rc.m.e f17118a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Rc.m.c f17119b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rc.m.d f17120c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Rc.m.f f17121d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Rc.m.d f17122e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ic.h<Rc.m> f17123f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f17124g = false;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends Rc.m {
        @Override // Rc.m
        public final Rc.m.g a(int r1, int r2, int r3, int r4) {
                r0 = this;
                Rc.m$g r0 = Rc.m.g.QUALITY
                return r0
        }

        @Override // Rc.m
        public final float b(int r1, int r2, int r3, int r4) {
                r0 = this;
                int r2 = r2 / r4
                int r1 = r1 / r3
                int r0 = java.lang.Math.min(r2, r1)
                r1 = 1065353216(0x3f800000, float:1.0)
                if (r0 != 0) goto Lb
                return r1
            Lb:
                int r0 = java.lang.Integer.highestOneBit(r0)
                float r0 = (float) r0
                float r1 = r1 / r0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Rc.m {
        @Override // Rc.m
        public final Rc.m.g a(int r1, int r2, int r3, int r4) {
                r0 = this;
                Rc.m$g r0 = Rc.m.g.MEMORY
                return r0
        }

        @Override // Rc.m
        public final float b(int r1, int r2, int r3, int r4) {
                r0 = this;
                float r0 = (float) r2
                float r2 = (float) r4
                float r0 = r0 / r2
                float r1 = (float) r1
                float r2 = (float) r3
                float r1 = r1 / r2
                float r0 = java.lang.Math.max(r0, r1)
                double r0 = (double) r0
                double r0 = java.lang.Math.ceil(r0)
                int r0 = (int) r0
                int r1 = java.lang.Integer.highestOneBit(r0)
                r2 = 1
                int r1 = java.lang.Math.max(r2, r1)
                if (r1 >= r0) goto L1c
                goto L1d
            L1c:
                r2 = 0
            L1d:
                int r0 = r1 << r2
                r1 = 1065353216(0x3f800000, float:1.0)
                float r0 = (float) r0
                float r1 = r1 / r0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Rc.m {
        @Override // Rc.m
        public final Rc.m.g a(int r2, int r3, int r4, int r5) {
                r1 = this;
                float r1 = r1.b(r2, r3, r4, r5)
                r0 = 1065353216(0x3f800000, float:1.0)
                int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r1 != 0) goto Ld
                Rc.m$g r1 = Rc.m.g.QUALITY
                return r1
            Ld:
                Rc.m$e r1 = Rc.m.f17118a
                Rc.m$g r1 = r1.a(r2, r3, r4, r5)
                return r1
        }

        @Override // Rc.m
        public final float b(int r1, int r2, int r3, int r4) {
                r0 = this;
                Rc.m$e r0 = Rc.m.f17118a
                float r0 = r0.b(r1, r2, r3, r4)
                r1 = 1065353216(0x3f800000, float:1.0)
                float r0 = java.lang.Math.min(r1, r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Rc.m {
        @Override // Rc.m
        public final Rc.m.g a(int r1, int r2, int r3, int r4) {
                r0 = this;
                Rc.m$g r0 = Rc.m.g.QUALITY
                return r0
        }

        @Override // Rc.m
        public final float b(int r1, int r2, int r3, int r4) {
                r0 = this;
                float r0 = (float) r3
                float r1 = (float) r1
                float r0 = r0 / r1
                float r1 = (float) r4
                float r2 = (float) r2
                float r1 = r1 / r2
                float r0 = java.lang.Math.max(r0, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends Rc.m {
        @Override // Rc.m
        public final Rc.m.g a(int r1, int r2, int r3, int r4) {
                r0 = this;
                boolean r0 = Rc.m.f17124g
                if (r0 == 0) goto L7
                Rc.m$g r0 = Rc.m.g.QUALITY
                return r0
            L7:
                Rc.m$g r0 = Rc.m.g.MEMORY
                return r0
        }

        @Override // Rc.m
        public final float b(int r1, int r2, int r3, int r4) {
                r0 = this;
                boolean r0 = Rc.m.f17124g
                if (r0 == 0) goto Lf
                float r0 = (float) r3
                float r1 = (float) r1
                float r0 = r0 / r1
                float r1 = (float) r4
                float r2 = (float) r2
                float r1 = r1 / r2
                float r0 = java.lang.Math.min(r0, r1)
                return r0
            Lf:
                int r2 = r2 / r4
                int r1 = r1 / r3
                int r0 = java.lang.Math.max(r2, r1)
                r1 = 1065353216(0x3f800000, float:1.0)
                if (r0 != 0) goto L1a
                return r1
            L1a:
                int r0 = java.lang.Integer.highestOneBit(r0)
                float r0 = (float) r0
                float r1 = r1 / r0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends Rc.m {
        @Override // Rc.m
        public final Rc.m.g a(int r1, int r2, int r3, int r4) {
                r0 = this;
                Rc.m$g r0 = Rc.m.g.QUALITY
                return r0
        }

        @Override // Rc.m
        public final float b(int r1, int r2, int r3, int r4) {
                r0 = this;
                r0 = 1065353216(0x3f800000, float:1.0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum g extends java.lang.Enum<Rc.m.g> {
        private static final /* synthetic */ Rc.m.g[] $VALUES = null;
        public static final Rc.m.g MEMORY = null;
        public static final Rc.m.g QUALITY = null;

        static {
                Rc.m$g r0 = new Rc.m$g
                java.lang.String r1 = "MEMORY"
                r2 = 0
                r0.<init>(r1, r2)
                Rc.m.g.MEMORY = r0
                Rc.m$g r1 = new Rc.m$g
                java.lang.String r2 = "QUALITY"
                r3 = 1
                r1.<init>(r2, r3)
                Rc.m.g.QUALITY = r1
                Rc.m$g[] r0 = new Rc.m.g[]{r0, r1}
                Rc.m.g.$VALUES = r0
                return
        }

        public g() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Rc.m.g valueOf(java.lang.String r1) {
                java.lang.Class<Rc.m$g> r0 = Rc.m.g.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Rc.m$g r1 = (Rc.m.g) r1
                return r1
        }

        public static Rc.m.g[] values() {
                Rc.m$g[] r0 = Rc.m.g.$VALUES
                java.lang.Object r0 = r0.clone()
                Rc.m$g[] r0 = (Rc.m.g[]) r0
                return r0
        }
    }

    static {
            Rc.m$a r0 = new Rc.m$a
            r0.<init>()
            Rc.m$b r0 = new Rc.m$b
            r0.<init>()
            Rc.m$e r0 = new Rc.m$e
            r0.<init>()
            Rc.m.f17118a = r0
            Rc.m$c r0 = new Rc.m$c
            r0.<init>()
            Rc.m.f17119b = r0
            Rc.m$d r0 = new Rc.m$d
            r0.<init>()
            Rc.m.f17120c = r0
            Rc.m$f r1 = new Rc.m$f
            r1.<init>()
            Rc.m.f17121d = r1
            Rc.m.f17122e = r0
            java.lang.String r1 = "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy"
            Ic.h r0 = Ic.h.a(r0, r1)
            Rc.m.f17123f = r0
            r0 = 1
            Rc.m.f17124g = r0
            return
    }

    public m() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract Rc.m.g a(int r1, int r2, int r3, int r4);

    public abstract float b(int r1, int r2, int r3, int r4);
}
