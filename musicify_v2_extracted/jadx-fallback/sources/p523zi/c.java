package p523zi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class f87540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map f87541b;

    public c(java.lang.Class r1, java.util.Map r2) {
            r0 = this;
            r0.<init>()
            r0.f87540a = r1
            r0.f87541b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r0 = 64
            r1.append(r0)
            java.lang.Class r0 = r7.f87540a
            java.lang.String r0 = r0.getCanonicalName()
            r1.append(r0)
            java.util.Map r7 = r7.f87541b
            java.util.Set r7 = r7.entrySet()
            r0 = r7
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            zi.e r5 = p523zi.e.f87547a
            java.lang.String r3 = "("
            java.lang.String r4 = ")"
            java.lang.String r2 = ", "
            r6 = 48
            p042bi.v.h0(r0, r1, r2, r3, r4, r5, r6)
            java.lang.String r7 = r1.toString()
            return r7
    }
}
