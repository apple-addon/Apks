package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ni.H f13491a = null;

    static {
            Ni.H r0 = new Ni.H
            r0.<init>()
            Ni.H.f13491a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            r1 = 1
            Ei.b r2 = (Ei.InterfaceC1069b) r2
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = Ni.C1678d.l
            Ei.a0 r2 = (Ei.a0) r2
            boolean r0 = Bi.m.A(r2)
            if (r0 == 0) goto L1e
            Fi.l r0 = new Fi.l
            r0.<init>(r2, r1)
            Ei.b r2 = p232kj.d.b(r2, r0)
            if (r2 == 0) goto L1e
            goto L1f
        L1e:
            r1 = 0
        L1f:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
