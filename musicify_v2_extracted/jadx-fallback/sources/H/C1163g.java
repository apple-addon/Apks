package H;

/* JADX INFO: renamed from: H.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1163g extends kotlin.jvm.internal.n implements p308oi.p<H.EnumC1176m0, H.EnumC1176m0, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H.O0 f5798a;

    public C1163g(H.O0 r1) {
            r0 = this;
            r0.f5798a = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final java.lang.Boolean invoke(H.EnumC1176m0 r2, H.EnumC1176m0 r3) {
            r1 = this;
            H.m0 r2 = (H.EnumC1176m0) r2
            H.m0 r3 = (H.EnumC1176m0) r3
            H.m0 r0 = H.EnumC1176m0.PostExit
            if (r2 != r0) goto L16
            if (r3 != r0) goto L16
            H.O0 r1 = r1.f5798a
            H.f1 r1 = r1.a()
            boolean r1 = r1.f5796e
            if (r1 != 0) goto L16
            r1 = 1
            goto L17
        L16:
            r1 = 0
        L17:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
