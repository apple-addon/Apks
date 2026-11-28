package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends Ak.z<java.lang.Iterable<java.lang.Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ak.z f709a;

    public x(Ak.z r1) {
            r0 = this;
            r0.<init>()
            r0.f709a = r1
            return
    }

    @Override // Ak.z
    public final void a(Ak.C r3, java.lang.Iterable<java.lang.Object> r4) throws java.io.IOException {
            r2 = this;
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            if (r4 != 0) goto L5
            goto L19
        L5:
            java.util.Iterator r4 = r4.iterator()
        L9:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L19
            java.lang.Object r0 = r4.next()
            Ak.z r1 = r2.f709a
            r1.a(r3, r0)
            goto L9
        L19:
            return
    }
}
