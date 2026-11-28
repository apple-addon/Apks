package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f9095b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f9096c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J4.w4.a f9097a;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        android.content.ComponentName A();

        boolean B();

        android.media.session.MediaSession.Token C();

        int getType();

        int getUid();

        android.os.Bundle u();

        java.lang.String v();

        java.lang.Object w();

        java.lang.String x();

        int y();

        android.os.Bundle z();
    }

    static {
            java.lang.String r0 = "media3.session"
            p509z3.x.a(r0)
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.w4.f9095b = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            J4.w4.f9096c = r0
            return
    }

    public w4(int r12, int r13, int r14, java.lang.String r15, J4.r r16, android.os.Bundle r17, android.media.session.MediaSession.Token r18) {
            r11 = this;
            r11.<init>()
            J4.x4 r0 = new J4.x4
            r15.getClass()
            android.os.IBinder r8 = r16.asBinder()
            r17.getClass()
            java.lang.String r6 = ""
            r7 = 0
            r2 = 0
            r1 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r9 = r17
            r10 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f9097a = r0
            return
    }

    public w4(android.content.Context r13, android.content.ComponentName r14) {
            r12 = this;
            r12.<init>()
            android.content.pm.PackageManager r13 = r13.getPackageManager()
            java.lang.String r0 = r14.getPackageName()
            r1 = 0
            android.content.pm.ApplicationInfo r0 = r13.getApplicationInfo(r0, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L14
            int r0 = r0.uid     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L14
        L12:
            r2 = r0
            goto L16
        L14:
            r0 = -1
            goto L12
        L16:
            java.lang.String r0 = "androidx.media3.session.MediaLibraryService"
            boolean r0 = a(r13, r0, r14)
            r1 = 101(0x65, float:1.42E-43)
            if (r0 == 0) goto L23
            r13 = 2
        L21:
            r3 = r13
            goto L36
        L23:
            java.lang.String r0 = "androidx.media3.session.MediaSessionService"
            boolean r0 = a(r13, r0, r14)
            if (r0 == 0) goto L2d
            r13 = 1
            goto L21
        L2d:
            java.lang.String r0 = "android.media.browse.MediaBrowserService"
            boolean r13 = a(r13, r0, r14)
            if (r13 == 0) goto L5a
            r3 = r1
        L36:
            if (r3 == r1) goto L51
            J4.x4 r1 = new J4.x4
            java.lang.String r6 = r14.getPackageName()
            java.lang.String r7 = r14.getClassName()
            android.os.Bundle r10 = android.os.Bundle.EMPTY
            r4 = 1000000(0xf4240, float:1.401298E-39)
            r11 = 0
            r5 = 0
            r9 = 0
            r8 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f9097a = r1
            goto L59
        L51:
            r8 = r14
            J4.y4 r13 = new J4.y4
            r13.<init>(r8, r2)
            r12.f9097a = r13
        L59:
            return
        L5a:
            r8 = r14
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Failed to resolve SessionToken for "
            r13.<init>(r14)
            r13.append(r8)
            java.lang.String r14 = ". Manifest doesn't declare one of either MediaSessionService, MediaLibraryService, MediaBrowserService or MediaBrowserServiceCompat. Use service's full name."
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
    }

    public static boolean a(android.content.pm.PackageManager r3, java.lang.String r4, android.content.ComponentName r5) {
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r4)
            java.lang.String r4 = r5.getPackageName()
            r0.setPackage(r4)
            r4 = 128(0x80, float:1.8E-43)
            java.util.List r3 = r3.queryIntentServices(r0, r4)
            r4 = 0
            if (r3 == 0) goto L3a
            r0 = r4
        L16:
            int r1 = r3.size()
            if (r0 >= r1) goto L3a
            java.lang.Object r1 = r3.get(r0)
            android.content.pm.ResolveInfo r1 = (android.content.pm.ResolveInfo) r1
            if (r1 == 0) goto L37
            android.content.pm.ServiceInfo r1 = r1.serviceInfo
            if (r1 != 0) goto L29
            goto L37
        L29:
            java.lang.String r1 = r1.name
            java.lang.String r2 = r5.getClassName()
            boolean r1 = android.text.TextUtils.equals(r1, r2)
            if (r1 == 0) goto L37
            r3 = 1
            return r3
        L37:
            int r0 = r0 + 1
            goto L16
        L3a:
            return r4
    }

    public final android.os.Bundle b() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            J4.w4$a r3 = r3.f9097a
            boolean r1 = r3 instanceof J4.x4
            java.lang.String r2 = J4.w4.f9095b
            if (r1 == 0) goto L12
            r1 = 0
            r0.putInt(r2, r1)
            goto L16
        L12:
            r1 = 1
            r0.putInt(r2, r1)
        L16:
            android.os.Bundle r3 = r3.z()
            java.lang.String r1 = J4.w4.f9096c
            r0.putBundle(r1, r3)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof J4.w4
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            J4.w4 r2 = (J4.w4) r2
            J4.w4$a r1 = r1.f9097a
            J4.w4$a r2 = r2.f9097a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            J4.w4$a r0 = r0.f9097a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            J4.w4$a r0 = r0.f9097a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
