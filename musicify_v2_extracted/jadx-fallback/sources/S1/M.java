package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S1.L f19025a;

    public M(S1.L r1) {
            r0 = this;
            r0.f19025a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Boolean invoke() {
            r3 = this;
            S1.L r3 = r3.f19025a
            m1.A r0 = S1.L.j(r3)
            r1 = 0
            if (r0 == 0) goto L10
            boolean r2 = r0.b()
            if (r2 == 0) goto L10
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 == 0) goto L1b
            O1.l r3 = r3.m7getPopupContentSizebOM6tXw()
            if (r3 == 0) goto L1b
            r3 = 1
            goto L1c
        L1b:
            r3 = 0
        L1c:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
    }
}
