package p130fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p130fj.q f58189a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p130fj.q f58190b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p130fj.q f58191c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: fj.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0687a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58192a = null;

            static {
                    Ei.f[] r0 = Ei.EnumC1073f.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Ei.f r1 = Ei.EnumC1073f.CLASS     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Ei.f r1 = Ei.EnumC1073f.INTERFACE     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Ei.f r1 = Ei.EnumC1073f.ENUM_CLASS     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    Ei.f r1 = Ei.EnumC1073f.OBJECT     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    Ei.f r1 = Ei.EnumC1073f.ANNOTATION_CLASS     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    Ei.f r1 = Ei.EnumC1073f.ENUM_ENTRY     // Catch: java.lang.NoSuchFieldError -> L3d
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                    r2 = 6
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
                L3d:
                    fj.n.a.C0687a.f58192a = r0
                    return
            }
        }

        public static p130fj.q a(p308oi.l r1) {
                java.lang.String r0 = "changeOptions"
                kotlin.jvm.internal.l.g(r1, r0)
                fj.w r0 = new fj.w
                r0.<init>()
                r1.invoke(r0)
                r1 = 1
                r0.f58231a = r1
                fj.q r1 = new fj.q
                r1.<init>(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements fj.n.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final fj.n.b.a f58193a = null;

            static {
                    fj.n$b$a r0 = new fj.n$b$a
                    r0.<init>()
                    fj.n.b.a.f58193a = r0
                    return
            }

            @Override // fj.n.b
            public final void a(java.lang.StringBuilder r1) {
                    r0 = this;
                    java.lang.String r0 = "builder"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "("
                    r1.append(r0)
                    return
            }

            @Override // fj.n.b
            public final void b(Ei.n0 r1, int r2, int r3, java.lang.StringBuilder r4) {
                    r0 = this;
                    java.lang.String r0 = "builder"
                    kotlin.jvm.internal.l.g(r4, r0)
                    int r3 = r3 + (-1)
                    if (r2 == r3) goto Le
                    java.lang.String r0 = ", "
                    r4.append(r0)
                Le:
                    return
            }

            @Override // fj.n.b
            public final void c(Ei.n0 r1, java.lang.StringBuilder r2) {
                    r0 = this;
                    java.lang.String r0 = "parameter"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "builder"
                    kotlin.jvm.internal.l.g(r2, r0)
                    return
            }

            @Override // fj.n.b
            public final void d(java.lang.StringBuilder r1) {
                    r0 = this;
                    java.lang.String r0 = "builder"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = ")"
                    r1.append(r0)
                    return
            }
        }

        void a(java.lang.StringBuilder r1);

        void b(Ei.n0 r1, int r2, int r3, java.lang.StringBuilder r4);

        void c(Ei.n0 r1, java.lang.StringBuilder r2);

        void d(java.lang.StringBuilder r1);
    }

    static {
            fj.c r0 = p130fj.C4954c.f58178a
            fj.n.a.a(r0)
            fj.e r0 = p130fj.e.f58180a
            fj.n.a.a(r0)
            fj.f r0 = p130fj.f.f58181a
            fj.n.a.a(r0)
            fj.g r0 = p130fj.g.f58182a
            fj.n.a.a(r0)
            fj.h r0 = p130fj.h.f58183a
            fj.n.a.a(r0)
            fj.i r0 = p130fj.i.f58184a
            fj.n.a.a(r0)
            fj.j r0 = p130fj.j.f58185a
            fj.q r0 = fj.n.a.a(r0)
            p130fj.n.f58189a = r0
            fj.k r0 = p130fj.k.f58186a
            fj.n.a.a(r0)
            fj.l r0 = p130fj.l.f58187a
            fj.q r0 = fj.n.a.a(r0)
            p130fj.n.f58190b = r0
            fj.m r0 = p130fj.m.f58188a
            fj.q r0 = fj.n.a.a(r0)
            p130fj.n.f58191c = r0
            fj.d r0 = p130fj.d.f58179a
            fj.n.a.a(r0)
            return
    }
}
