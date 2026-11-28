package D5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements D5.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String[] f2665a = null;

    static {
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            D5.e.f2665a = r0
            return
    }

    @Override // D5.i
    public final java.lang.String[] a() {
            r0 = this;
            java.lang.String[] r0 = D5.e.f2665a
            return r0
    }

    @Override // D5.i
    public final org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily"
            r1.<init>(r0)
            throw r1
    }
}
