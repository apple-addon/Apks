package p348qj;

/* JADX INFO: renamed from: qj.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6247j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.Set<p087dj.b> f74435c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p348qj.C6249l f74436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.h f74437b;

    /* JADX INFO: renamed from: qj.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p087dj.b f74438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p348qj.C6245h f74439b;

        public a(p087dj.b r2, p348qj.C6245h r3) {
                r1 = this;
                java.lang.String r0 = "classId"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f74438a = r2
                r1.f74439b = r3
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof p348qj.C6247j.a
                if (r0 == 0) goto L12
                qj.j$a r2 = (p348qj.C6247j.a) r2
                dj.b r2 = r2.f74438a
                dj.b r1 = r1.f74438a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L12
                r1 = 1
                return r1
            L12:
                r1 = 0
                return r1
        }

        public final int hashCode() {
                r0 = this;
                dj.b r0 = r0.f74438a
                int r0 = r0.hashCode()
                return r0
        }
    }

    static {
            dj.d r0 = Bi.s.a.f1523c
            dj.c r0 = r0.g()
            dj.b r1 = new dj.b
            dj.c r2 = r0.b()
            dj.d r0 = r0.f56897a
            dj.f r0 = r0.f()
            r1.<init>(r2, r0)
            java.util.Set r0 = G.b.m(r1)
            p348qj.C6247j.f74435c = r0
            return
    }

    public C6247j(p348qj.C6249l r3) {
            r2 = this;
            java.lang.String r0 = "components"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f74436a = r3
            Ki.n r0 = new Ki.n
            r1 = 3
            r0.<init>(r2, r1)
            tj.c r3 = r3.f74441a
            tj.c$j r3 = r3.f(r0)
            r2.f74437b = r3
            return
    }

    public final Ei.InterfaceC1072e a(p087dj.b r2, p348qj.C6245h r3) {
            r1 = this;
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r2, r0)
            qj.j$a r0 = new qj.j$a
            r0.<init>(r2, r3)
            tj.h r1 = r1.f74437b
            java.lang.Object r1 = r1.invoke(r0)
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            return r1
    }
}
