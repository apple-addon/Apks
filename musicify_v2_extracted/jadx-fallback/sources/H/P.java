package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P extends kotlin.jvm.internal.n implements p308oi.p<H.EnumC1176m0, H.EnumC1176m0, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H.P f5681a = null;

    static {
            H.P r0 = new H.P
            r1 = 2
            r0.<init>(r1)
            H.P.f5681a = r0
            return
    }

    @Override // p308oi.p
    public final java.lang.Boolean invoke(H.EnumC1176m0 r1, H.EnumC1176m0 r2) {
            r0 = this;
            H.m0 r1 = (H.EnumC1176m0) r1
            H.m0 r2 = (H.EnumC1176m0) r2
            if (r1 != r2) goto Lc
            H.m0 r0 = H.EnumC1176m0.PostExit
            if (r2 != r0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
