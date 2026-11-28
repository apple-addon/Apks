package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f17118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f17119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f17120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f17121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f17122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ic.h<m> f17123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f17124g;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends m {
        @Override // Rc.m
        public final g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // Rc.m
        public final float b(int i10, int i11, int i12, int i13) {
            int iMin = Math.min(i11 / i13, i10 / i12);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends m {
        @Override // Rc.m
        public final g a(int i10, int i11, int i12, int i13) {
            return g.MEMORY;
        }

        @Override // Rc.m
        public final float b(int i10, int i11, int i12, int i13) {
            int iCeil = (int) Math.ceil(Math.max(i11 / i13, i10 / i12));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends m {
        @Override // Rc.m
        public final g a(int i10, int i11, int i12, int i13) {
            return b(i10, i11, i12, i13) == 1.0f ? g.QUALITY : m.f17118a.a(i10, i11, i12, i13);
        }

        @Override // Rc.m
        public final float b(int i10, int i11, int i12, int i13) {
            return Math.min(1.0f, m.f17118a.b(i10, i11, i12, i13));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends m {
        @Override // Rc.m
        public final g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // Rc.m
        public final float b(int i10, int i11, int i12, int i13) {
            return Math.max(i12 / i10, i13 / i11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends m {
        @Override // Rc.m
        public final g a(int i10, int i11, int i12, int i13) {
            return m.f17124g ? g.QUALITY : g.MEMORY;
        }

        @Override // Rc.m
        public final float b(int i10, int i11, int i12, int i13) {
            if (m.f17124g) {
                return Math.min(i12 / i10, i13 / i11);
            }
            int iMax = Math.max(i11 / i13, i10 / i12);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends m {
        @Override // Rc.m
        public final g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // Rc.m
        public final float b(int i10, int i11, int i12, int i13) {
            return 1.0f;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g {
        private static final /* synthetic */ g[] $VALUES;
        public static final g MEMORY;
        public static final g QUALITY;

        static {
            g gVar = new g("MEMORY", 0);
            MEMORY = gVar;
            g gVar2 = new g("QUALITY", 1);
            QUALITY = gVar2;
            $VALUES = new g[]{gVar, gVar2};
        }

        public g() {
            throw null;
        }

        public static g valueOf(String str) {
            return (g) Enum.valueOf(g.class, str);
        }

        public static g[] values() {
            return (g[]) $VALUES.clone();
        }
    }

    static {
        new a();
        new b();
        f17118a = new e();
        f17119b = new c();
        d dVar = new d();
        f17120c = dVar;
        f17121d = new f();
        f17122e = dVar;
        f17123f = Ic.h.a(dVar, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f17124g = true;
    }

    public abstract g a(int i10, int i11, int i12, int i13);

    public abstract float b(int i10, int i11, int i12, int i13);
}
