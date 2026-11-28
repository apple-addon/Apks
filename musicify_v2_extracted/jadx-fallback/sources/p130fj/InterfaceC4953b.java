package p130fj;

/* JADX INFO: renamed from: fj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4953b {

    /* JADX INFO: renamed from: fj.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p130fj.InterfaceC4953b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p130fj.InterfaceC4953b.a f58175a = null;

        static {
                fj.b$a r0 = new fj.b$a
                r0.<init>()
                p130fj.InterfaceC4953b.a.f58175a = r0
                return
        }

        @Override // p130fj.InterfaceC4953b
        public final java.lang.String a(Ei.InterfaceC1075h r1, p130fj.q r2) {
                r0 = this;
                boolean r0 = r1 instanceof Ei.g0
                if (r0 == 0) goto L15
                Ei.g0 r1 = (Ei.g0) r1
                dj.f r0 = r1.getName()
                java.lang.String r1 = "getName(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                r1 = 0
                java.lang.String r0 = r2.P(r0, r1)
                return r0
            L15:
                dj.d r0 = p151gj.h.g(r1)
                java.lang.String r1 = "getFqName(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.String r0 = r2.H(r0)
                return r0
        }
    }

    /* JADX INFO: renamed from: fj.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0686b implements p130fj.InterfaceC4953b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p130fj.InterfaceC4953b.C0686b f58176a = null;

        static {
                fj.b$b r0 = new fj.b$b
                r0.<init>()
                p130fj.InterfaceC4953b.C0686b.f58176a = r0
                return
        }

        @Override // p130fj.InterfaceC4953b
        public final java.lang.String a(Ei.InterfaceC1075h r1, p130fj.q r2) {
                r0 = this;
                boolean r0 = r1 instanceof Ei.g0
                if (r0 == 0) goto L15
                Ei.g0 r1 = (Ei.g0) r1
                dj.f r0 = r1.getName()
                java.lang.String r1 = "getName(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                r1 = 0
                java.lang.String r0 = r2.P(r0, r1)
                return r0
            L15:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
            L1a:
                dj.f r2 = r1.getName()
                r0.add(r2)
                Ei.k r1 = r1.d()
                boolean r2 = r1 instanceof Ei.InterfaceC1072e
                if (r2 != 0) goto L1a
                bi.I r1 = new bi.I
                r1.<init>(r0)
                java.lang.String r0 = Bj.a.l(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: fj.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p130fj.InterfaceC4953b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p130fj.InterfaceC4953b.c f58177a = null;

        static {
                fj.b$c r0 = new fj.b$c
                r0.<init>()
                p130fj.InterfaceC4953b.c.f58177a = r0
                return
        }

        public static java.lang.String b(Ei.InterfaceC1075h r2) {
                dj.f r0 = r2.getName()
                java.lang.String r1 = "getName(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.String r0 = Bj.a.k(r0)
                boolean r1 = r2 instanceof Ei.g0
                if (r1 == 0) goto L12
                goto L60
            L12:
                Ei.k r2 = r2.d()
                java.lang.String r1 = "getContainingDeclaration(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                boolean r1 = r2 instanceof Ei.InterfaceC1072e
                if (r1 == 0) goto L26
                Ei.h r2 = (Ei.InterfaceC1075h) r2
                java.lang.String r2 = b(r2)
                goto L41
            L26:
                boolean r1 = r2 instanceof Ei.I
                if (r1 == 0) goto L40
                Ei.I r2 = (Ei.I) r2
                dj.c r2 = r2.c()
                dj.d r2 = r2.f56897a
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r2, r1)
                java.util.List r2 = p087dj.d.e(r2)
                java.lang.String r2 = Bj.a.l(r2)
                goto L41
            L40:
                r2 = 0
            L41:
                if (r2 == 0) goto L60
                java.lang.String r1 = ""
                boolean r1 = r2.equals(r1)
                if (r1 != 0) goto L60
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r2)
                r2 = 46
                r1.append(r2)
                r1.append(r0)
                java.lang.String r2 = r1.toString()
                return r2
            L60:
                return r0
        }

        @Override // p130fj.InterfaceC4953b
        public final java.lang.String a(Ei.InterfaceC1075h r1, p130fj.q r2) {
                r0 = this;
                java.lang.String r0 = b(r1)
                return r0
        }
    }

    java.lang.String a(Ei.InterfaceC1075h r1, p130fj.q r2);
}
