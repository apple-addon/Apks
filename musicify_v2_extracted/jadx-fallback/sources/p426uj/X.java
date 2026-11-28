package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f77021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f77022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vj.b f77023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vj.e f77024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final vj.g f77025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f77026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayDeque<p484xj.g> f77027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Dj.e f77028h;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<uj.X.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ uj.X.a[] $VALUES = null;
        public static final uj.X.a CHECK_ONLY_LOWER = null;
        public static final uj.X.a CHECK_SUBTYPE_AND_LOWER = null;
        public static final uj.X.a SKIP_LOWER = null;

        static {
                uj.X$a r0 = new uj.X$a
                java.lang.String r1 = "CHECK_ONLY_LOWER"
                r2 = 0
                r0.<init>(r1, r2)
                uj.X.a.CHECK_ONLY_LOWER = r0
                uj.X$a r1 = new uj.X$a
                java.lang.String r2 = "CHECK_SUBTYPE_AND_LOWER"
                r3 = 1
                r1.<init>(r2, r3)
                uj.X.a.CHECK_SUBTYPE_AND_LOWER = r1
                uj.X$a r2 = new uj.X$a
                java.lang.String r3 = "SKIP_LOWER"
                r4 = 2
                r2.<init>(r3, r4)
                uj.X.a.SKIP_LOWER = r2
                uj.X$a[] r0 = new uj.X.a[]{r0, r1, r2}
                uj.X.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                uj.X.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static uj.X.a valueOf(java.lang.String r1) {
                java.lang.Class<uj.X$a> r0 = uj.X.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                uj.X$a r1 = (uj.X.a) r1
                return r1
        }

        public static uj.X.a[] values() {
                uj.X$a[] r0 = uj.X.a.$VALUES
                java.lang.Object r0 = r0.clone()
                uj.X$a[] r0 = (uj.X.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class a extends uj.X.b {
        }

        /* JADX INFO: renamed from: uj.X$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0841b extends uj.X.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final uj.X.b.C0841b f77029a = null;

            static {
                    uj.X$b$b r0 = new uj.X$b$b
                    r0.<init>()
                    uj.X.b.C0841b.f77029a = r0
                    return
            }

            @Override // uj.X.b
            public final p484xj.g a(p426uj.X r1, p484xj.f r2) {
                    r0 = this;
                    java.lang.String r0 = "state"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.l.g(r2, r0)
                    vj.b r0 = r1.f77023c
                    uj.H r0 = r0.s(r2)
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends uj.X.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final uj.X.b.c f77030a = null;

            static {
                    uj.X$b$c r0 = new uj.X$b$c
                    r0.<init>()
                    uj.X.b.c.f77030a = r0
                    return
            }

            @Override // uj.X.b
            public final p484xj.g a(p426uj.X r1, p484xj.f r2) {
                    r0 = this;
                    java.lang.String r0 = "state"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "Should not be called"
                    r0.<init>(r1)
                    throw r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends uj.X.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final uj.X.b.d f77031a = null;

            static {
                    uj.X$b$d r0 = new uj.X$b$d
                    r0.<init>()
                    uj.X.b.d.f77031a = r0
                    return
            }

            @Override // uj.X.b
            public final p484xj.g a(p426uj.X r1, p484xj.f r2) {
                    r0 = this;
                    java.lang.String r0 = "state"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.l.g(r2, r0)
                    vj.b r0 = r1.f77023c
                    uj.H r0 = r0.U(r2)
                    return r0
            }
        }

        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public abstract p484xj.g a(p426uj.X r1, p484xj.f r2);
    }

    public X(boolean r2, boolean r3, vj.b r4, vj.e r5, vj.g r6) {
            r1 = this;
            java.lang.String r0 = "typeSystemContext"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "kotlinTypePreparator"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f77021a = r2
            r1.f77022b = r3
            r1.f77023c = r4
            r1.f77024d = r5
            r1.f77025e = r6
            return
    }

    public final void a() {
            r1 = this;
            java.util.ArrayDeque<xj.g> r0 = r1.f77027g
            kotlin.jvm.internal.l.d(r0)
            r0.clear()
            Dj.e r1 = r1.f77028h
            kotlin.jvm.internal.l.d(r1)
            r1.clear()
            return
    }

    public final void b() {
            r2 = this;
            java.util.ArrayDeque<xj.g> r0 = r2.f77027g
            if (r0 != 0) goto Lc
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r1 = 4
            r0.<init>(r1)
            r2.f77027g = r0
        Lc:
            Dj.e r0 = r2.f77028h
            if (r0 != 0) goto L17
            Dj.e r0 = new Dj.e
            r0.<init>()
            r2.f77028h = r0
        L17:
            return
    }

    public final p484xj.f c(p484xj.f r2) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            vj.e r1 = r1.f77024d
            uj.o0 r1 = r1.h1(r2)
            return r1
    }
}
