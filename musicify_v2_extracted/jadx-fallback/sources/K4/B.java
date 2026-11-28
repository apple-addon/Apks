package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f10498b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile K4.B f10499c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K4.B.a f10500a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.content.Context f10501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.content.ContentResolver f10502b;

        public final boolean a(K4.B.c r2, java.lang.String r3) {
                r1 = this;
                int r0 = r2.f10505b
                android.content.Context r1 = r1.f10501a
                if (r0 >= 0) goto L13
                android.content.pm.PackageManager r1 = r1.getPackageManager()
                java.lang.String r2 = r2.f10504a
                int r1 = r1.checkPermission(r3, r2)
                if (r1 != 0) goto L1d
                goto L1b
            L13:
                int r2 = r2.f10506c
                int r1 = r1.checkPermission(r3, r0, r2)
                if (r1 != 0) goto L1d
            L1b:
                r1 = 1
                return r1
            L1d:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K4.B.c f10503a;

        public b(android.media.session.MediaSessionManager.RemoteUserInfo r4) {
                r3 = this;
                r3.<init>()
                java.lang.String r0 = r4.getPackageName()
                if (r0 == 0) goto L2b
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L23
                K4.B$c r0 = new K4.B$c
                java.lang.String r1 = r4.getPackageName()
                int r2 = r4.getPid()
                int r4 = r4.getUid()
                r0.<init>(r1, r2, r4)
                r3.f10503a = r0
                return
            L23:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r4 = "packageName should be nonempty"
                r3.<init>(r4)
                throw r3
            L2b:
                java.lang.NullPointerException r3 = new java.lang.NullPointerException
                java.lang.String r4 = "package shouldn't be null"
                r3.<init>(r4)
                throw r3
        }

        public b(java.lang.String r2, int r3, int r4) {
                r1 = this;
                r1.<init>()
                if (r2 == 0) goto L1b
                boolean r0 = android.text.TextUtils.isEmpty(r2)
                if (r0 != 0) goto L13
                K4.B$c r0 = new K4.B$c
                r0.<init>(r2, r3, r4)
                r1.f10503a = r0
                return
            L13:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "packageName should be nonempty"
                r1.<init>(r2)
                throw r1
            L1b:
                java.lang.NullPointerException r1 = new java.lang.NullPointerException
                java.lang.String r2 = "package shouldn't be null"
                r1.<init>(r2)
                throw r1
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L4
                r1 = 1
                return r1
            L4:
                boolean r0 = r2 instanceof K4.B.b
                if (r0 != 0) goto La
                r1 = 0
                return r1
            La:
                K4.B$b r2 = (K4.B.b) r2
                K4.B$c r2 = r2.f10503a
                K4.B$c r1 = r1.f10503a
                boolean r1 = r1.equals(r2)
                return r1
        }

        public final int hashCode() {
                r0 = this;
                K4.B$c r0 = r0.f10503a
                int r0 = r0.hashCode()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends K4.B.d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f10504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10506c;

        public d(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f10504a = r1
                r0.f10505b = r2
                r0.f10506c = r3
                return
        }

        public final boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof K4.B.d
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                K4.B$d r6 = (K4.B.d) r6
                int r1 = r5.f10506c
                java.lang.String r3 = r5.f10504a
                int r5 = r5.f10505b
                if (r5 < 0) goto L2b
                int r4 = r6.f10505b
                if (r4 >= 0) goto L19
                goto L2b
            L19:
                java.lang.String r4 = r6.f10504a
                boolean r3 = android.text.TextUtils.equals(r3, r4)
                if (r3 == 0) goto L2a
                int r3 = r6.f10505b
                if (r5 != r3) goto L2a
                int r5 = r6.f10506c
                if (r1 != r5) goto L2a
                return r0
            L2a:
                return r2
            L2b:
                java.lang.String r5 = r6.f10504a
                boolean r5 = android.text.TextUtils.equals(r3, r5)
                if (r5 == 0) goto L38
                int r5 = r6.f10506c
                if (r1 != r5) goto L38
                return r0
            L38:
                return r2
        }

        public final int hashCode() {
                r1 = this;
                int r0 = r1.f10506c
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.String r1 = r1.f10504a
                java.lang.Object[] r1 = new java.lang.Object[]{r1, r0}
                int r1 = java.util.Objects.hash(r1)
                return r1
        }
    }

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            K4.B.f10498b = r0
            return
    }

    public static K4.B a(android.content.Context r3) {
            java.lang.Object r0 = K4.B.f10498b
            monitor-enter(r0)
            K4.B r1 = K4.B.f10499c     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L24
            K4.B r1 = new K4.B     // Catch: java.lang.Throwable -> L22
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L22
            r1.<init>()     // Catch: java.lang.Throwable -> L22
            K4.B$a r2 = new K4.B$a     // Catch: java.lang.Throwable -> L22
            r2.<init>()     // Catch: java.lang.Throwable -> L22
            r2.f10501a = r3     // Catch: java.lang.Throwable -> L22
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.lang.Throwable -> L22
            r2.f10502b = r3     // Catch: java.lang.Throwable -> L22
            r1.f10500a = r2     // Catch: java.lang.Throwable -> L22
            K4.B.f10499c = r1     // Catch: java.lang.Throwable -> L22
            goto L24
        L22:
            r3 = move-exception
            goto L28
        L24:
            K4.B r3 = K4.B.f10499c     // Catch: java.lang.Throwable -> L22
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            return r3
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            throw r3
    }

    public final boolean b(K4.B.b r7) {
            r6 = this;
            K4.B$c r7 = r7.f10503a
            K4.B$a r6 = r6.f10500a
            android.content.Context r0 = r6.f10501a
            int r1 = r7.f10506c
            java.lang.String r2 = r7.f10504a
            r3 = 0
            android.content.pm.PackageManager r4 = r0.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            java.lang.String r5 = r7.f10504a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r5, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            if (r4 != 0) goto L18
            goto L7f
        L18:
            r4 = 1000(0x3e8, float:1.401E-42)
            if (r1 == r4) goto L67
            int r4 = android.os.Process.myUid()
            if (r1 == r4) goto L67
            java.lang.String r1 = "android.permission.MEDIA_CONTENT_CONTROL"
            int r4 = r7.f10505b
            int r5 = r7.f10506c
            int r0 = r0.checkPermission(r1, r4, r5)
            if (r0 != 0) goto L2f
            goto L67
        L2f:
            java.lang.String r0 = "android.permission.STATUS_BAR_SERVICE"
            boolean r0 = r6.a(r7, r0)
            if (r0 != 0) goto L67
            boolean r7 = r6.a(r7, r1)
            if (r7 != 0) goto L67
            android.content.ContentResolver r6 = r6.f10502b
            java.lang.String r7 = "enabled_notification_listeners"
            java.lang.String r6 = android.provider.Settings.Secure.getString(r6, r7)
            if (r6 == 0) goto L7f
            java.lang.String r7 = ":"
            java.lang.String[] r6 = r6.split(r7)
            r7 = r3
        L4e:
            int r0 = r6.length
            if (r7 >= r0) goto L7f
            r0 = r6[r7]
            android.content.ComponentName r0 = android.content.ComponentName.unflattenFromString(r0)
            if (r0 == 0) goto L64
            java.lang.String r0 = r0.getPackageName()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L64
            goto L67
        L64:
            int r7 = r7 + 1
            goto L4e
        L67:
            r6 = 1
            return r6
        L69:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Package "
            r6.<init>(r7)
            r6.append(r2)
            java.lang.String r7 = " doesn't exist"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            C3.C1005x.b(r6)
        L7f:
            return r3
    }
}
