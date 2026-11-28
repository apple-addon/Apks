package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final W.H0.a f24410a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements W.G0 {
        @Override // W.G0
        public final void a(W.D0.a r1) {
                r0 = this;
                return
        }
    }

    static {
            java.lang.String r0 = android.os.Build.FINGERPRINT
            if (r0 == 0) goto L1d
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = "robolectric"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1d
            W.H0$a r0 = new W.H0$a
            r0.<init>()
            goto L1e
        L1d:
            r0 = 0
        L1e:
            W.H0.f24410a = r0
            return
    }
}
