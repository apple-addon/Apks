package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f31948a = 0;

    public static boolean a(java.lang.Throwable r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 != r1) goto L1e
            boolean r0 = r2 instanceof java.lang.NoSuchMethodError
            if (r0 == 0) goto L1e
            java.lang.String r0 = r2.getMessage()
            if (r0 == 0) goto L1e
            java.lang.String r2 = r2.getMessage()
            java.lang.String r0 = "Landroid/media/NotProvisionedException;.<init>("
            boolean r2 = r2.contains(r0)
            if (r2 == 0) goto L1e
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
    }

    public static boolean b(java.lang.Throwable r2) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 != r1) goto L1e
            boolean r0 = r2 instanceof java.lang.NoSuchMethodError
            if (r0 == 0) goto L1e
            java.lang.String r0 = r2.getMessage()
            if (r0 == 0) goto L1e
            java.lang.String r2 = r2.getMessage()
            java.lang.String r0 = "Landroid/media/ResourceBusyException;.<init>("
            boolean r2 = r2.contains(r0)
            if (r2 == 0) goto L1e
            r2 = 1
            return r2
        L1e:
            r2 = 0
            return r2
    }
}
