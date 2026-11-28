package F5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F5.f f3888a = null;

    static {
            F5.f r0 = new F5.f
            r0.<init>()
            F5.f.f3888a = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<F5.f> r1 = F5.f.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public f() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int a() {
            androidx.window.extensions.WindowExtensions r0 = androidx.window.extensions.WindowExtensionsProvider.getWindowExtensions()     // Catch: java.lang.NullPointerException -> L9 java.lang.UnsupportedOperationException -> Le java.lang.NoClassDefFoundError -> L13
            int r0 = r0.getVendorApiLevel()     // Catch: java.lang.NullPointerException -> L9 java.lang.UnsupportedOperationException -> Le java.lang.NoClassDefFoundError -> L13
            return r0
        L9:
            int r0 = F5.c.f3881a
            F5.i r0 = F5.i.STRICT
            goto L17
        Le:
            int r0 = F5.c.f3881a
            F5.i r0 = F5.i.STRICT
            goto L17
        L13:
            int r0 = F5.c.f3881a
            F5.i r0 = F5.i.STRICT
        L17:
            r0 = 0
            return r0
    }
}
