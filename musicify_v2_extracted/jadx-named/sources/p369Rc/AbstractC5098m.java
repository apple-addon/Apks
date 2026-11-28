package p369Rc;

import p183Ic.C2363h;

/* JADX INFO: renamed from: Rc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5098m {

    /* JADX INFO: renamed from: a */
    public static final e f17336a;

    /* JADX INFO: renamed from: b */
    public static final c f17337b;

    /* JADX INFO: renamed from: c */
    public static final d f17338c;

    /* JADX INFO: renamed from: d */
    public static final f f17339d;

    /* JADX INFO: renamed from: e */
    public static final d f17340e;

    /* JADX INFO: renamed from: f */
    public static final C2363h<AbstractC5098m> f17341f;

    /* JADX INFO: renamed from: g */
    public static final boolean f17342g;

    /* JADX INFO: renamed from: Rc.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC5098m {
        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: a */
        public final g mo7391a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: b */
        public final float mo7392b(int i10, int i11, int i12, int i13) {
            int iMin = Math.min(i11 / i13, i10 / i12);
            if (iMin == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMin);
        }
    }

    /* JADX INFO: renamed from: Rc.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC5098m {
        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: a */
        public final g mo7391a(int i10, int i11, int i12, int i13) {
            return g.MEMORY;
        }

        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: b */
        public final float mo7392b(int i10, int i11, int i12, int i13) {
            int iCeil = (int) Math.ceil(Math.max(i11 / i13, i10 / i12));
            int iMax = Math.max(1, Integer.highestOneBit(iCeil));
            return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
        }
    }

    /* JADX INFO: renamed from: Rc.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC5098m {
        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: a */
        public final g mo7391a(int i10, int i11, int i12, int i13) {
            return mo7392b(i10, i11, i12, i13) == 1.0f ? g.QUALITY : AbstractC5098m.f17336a.mo7391a(i10, i11, i12, i13);
        }

        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: b */
        public final float mo7392b(int i10, int i11, int i12, int i13) {
            return Math.min(1.0f, AbstractC5098m.f17336a.mo7392b(i10, i11, i12, i13));
        }
    }

    /* JADX INFO: renamed from: Rc.m$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AbstractC5098m {
        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: a */
        public final g mo7391a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: b */
        public final float mo7392b(int i10, int i11, int i12, int i13) {
            return Math.max(i12 / i10, i13 / i11);
        }
    }

    /* JADX INFO: renamed from: Rc.m$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends AbstractC5098m {
        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: a */
        public final g mo7391a(int i10, int i11, int i12, int i13) {
            return AbstractC5098m.f17342g ? g.QUALITY : g.MEMORY;
        }

        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: b */
        public final float mo7392b(int i10, int i11, int i12, int i13) {
            if (AbstractC5098m.f17342g) {
                return Math.min(i12 / i10, i13 / i11);
            }
            int iMax = Math.max(i11 / i13, i10 / i12);
            if (iMax == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(iMax);
        }
    }

    /* JADX INFO: renamed from: Rc.m$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends AbstractC5098m {
        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: a */
        public final g mo7391a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // p369Rc.AbstractC5098m
        /* JADX INFO: renamed from: b */
        public final float mo7392b(int i10, int i11, int i12, int i13) {
            return 1.0f;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Rc.m$g */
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
        f17336a = new e();
        f17337b = new c();
        d dVar = new d();
        f17338c = dVar;
        f17339d = new f();
        f17340e = dVar;
        f17341f = C2363h.m3731a(dVar, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f17342g = true;
    }

    /* JADX INFO: renamed from: a */
    public abstract g mo7391a(int i10, int i11, int i12, int i13);

    /* JADX INFO: renamed from: b */
    public abstract float mo7392b(int i10, int i11, int i12, int i13);
}
