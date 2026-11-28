package p393t3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final androidx.lifecycle.b0 a(p445vi.d r1, androidx.lifecycle.g0 r2, p374s3.a r3, p506z0.InterfaceC6988n r4) {
            boolean r4 = r2 instanceof androidx.lifecycle.InterfaceC2919q
            if (r4 == 0) goto L23
            androidx.lifecycle.f0 r4 = r2.getViewModelStore()
            androidx.lifecycle.q r2 = (androidx.lifecycle.InterfaceC2919q) r2
            androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
            java.lang.String r0 = "store"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.lifecycle.e0 r0 = new androidx.lifecycle.e0
            r0.<init>(r4, r2, r3)
            goto L29
        L23:
            r3 = 0
            r4 = 6
            androidx.lifecycle.e0 r0 = androidx.lifecycle.e0.b.a(r2, r3, r4)
        L29:
            androidx.lifecycle.b0 r1 = r0.b(r1)
            return r1
    }
}
