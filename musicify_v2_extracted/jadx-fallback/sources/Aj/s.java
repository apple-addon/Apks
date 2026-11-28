package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Aj.s f534a = null;

    static {
            Aj.s r0 = new Aj.s
            r0.<init>()
            Aj.s.f534a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            Ei.v r1 = (Ei.InterfaceC1088v) r1
            Aj.v r0 = Aj.v.f537a
            java.lang.String r0 = "$this$Checks"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.List r0 = r1.g()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p042bi.v.m0(r0)
            Ei.n0 r0 = (Ei.n0) r0
            if (r0 == 0) goto L28
            boolean r1 = p232kj.d.a(r0)
            if (r1 != 0) goto L28
            uj.z r0 = r0.t0()
            if (r0 != 0) goto L28
            r0 = 0
            return r0
        L28:
            java.lang.String r0 = "last parameter should not have a default value or be a vararg"
            return r0
    }
}
