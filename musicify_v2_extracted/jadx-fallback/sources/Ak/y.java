package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends Ak.z<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ak.z f710a;

    public y(Ak.z r1) {
            r0 = this;
            r0.<init>()
            r0.f710a = r1
            return
    }

    @Override // Ak.z
    public final void a(Ak.C r5, java.lang.Object r6) throws java.io.IOException {
            r4 = this;
            if (r6 != 0) goto L3
            goto L16
        L3:
            int r0 = java.lang.reflect.Array.getLength(r6)
            r1 = 0
        L8:
            if (r1 >= r0) goto L16
            Ak.z r2 = r4.f710a
            java.lang.Object r3 = java.lang.reflect.Array.get(r6, r1)
            r2.a(r5, r3)
            int r1 = r1 + 1
            goto L8
        L16:
            return
    }
}
