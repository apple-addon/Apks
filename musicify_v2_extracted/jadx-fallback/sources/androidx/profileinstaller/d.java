package androidx.profileinstaller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T1.f<androidx.profileinstaller.d.c> f33035a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f33036b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static androidx.profileinstaller.d.c f33037c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static android.content.pm.PackageInfo a(android.content.pm.PackageManager r2, android.content.Context r3) throws android.content.pm.PackageManager.NameNotFoundException {
                java.lang.String r3 = r3.getPackageName()
                r0 = 0
                android.content.pm.PackageManager$PackageInfoFlags r0 = android.content.pm.PackageManager.PackageInfoFlags.of(r0)
                android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f33039b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f33040c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f33041d;

        public b(long r1, int r3, int r4, long r5) {
                r0 = this;
                r0.<init>()
                r0.f33038a = r3
                r0.f33039b = r4
                r0.f33040c = r1
                r0.f33041d = r5
                return
        }

        public static androidx.profileinstaller.d.b a(java.io.File r9) throws java.io.IOException {
                java.io.DataInputStream r1 = new java.io.DataInputStream
                java.io.FileInputStream r0 = new java.io.FileInputStream
                r0.<init>(r9)
                r1.<init>(r0)
                androidx.profileinstaller.d$b r2 = new androidx.profileinstaller.d$b     // Catch: java.lang.Throwable -> L23
                int r5 = r1.readInt()     // Catch: java.lang.Throwable -> L23
                int r6 = r1.readInt()     // Catch: java.lang.Throwable -> L23
                long r3 = r1.readLong()     // Catch: java.lang.Throwable -> L23
                long r7 = r1.readLong()     // Catch: java.lang.Throwable -> L23
                r2.<init>(r3, r5, r6, r7)     // Catch: java.lang.Throwable -> L23
                r1.close()
                return r2
            L23:
                r0 = move-exception
                r9 = r0
                r1.close()     // Catch: java.lang.Throwable -> L29
                goto L2d
            L29:
                r0 = move-exception
                r9.addSuppressed(r0)
            L2d:
                throw r9
        }

        public final void b(java.io.File r4) throws java.io.IOException {
                r3 = this;
                r4.delete()
                java.io.DataOutputStream r0 = new java.io.DataOutputStream
                java.io.FileOutputStream r1 = new java.io.FileOutputStream
                r1.<init>(r4)
                r0.<init>(r1)
                int r4 = r3.f33038a     // Catch: java.lang.Throwable -> L25
                r0.writeInt(r4)     // Catch: java.lang.Throwable -> L25
                int r4 = r3.f33039b     // Catch: java.lang.Throwable -> L25
                r0.writeInt(r4)     // Catch: java.lang.Throwable -> L25
                long r1 = r3.f33040c     // Catch: java.lang.Throwable -> L25
                r0.writeLong(r1)     // Catch: java.lang.Throwable -> L25
                long r3 = r3.f33041d     // Catch: java.lang.Throwable -> L25
                r0.writeLong(r3)     // Catch: java.lang.Throwable -> L25
                r0.close()
                return
            L25:
                r3 = move-exception
                r0.close()     // Catch: java.lang.Throwable -> L2a
                goto L2e
            L2a:
                r4 = move-exception
                r3.addSuppressed(r4)
            L2e:
                throw r3
        }

        public final boolean equals(java.lang.Object r7) {
                r6 = this;
                r0 = 1
                if (r6 != r7) goto L4
                return r0
            L4:
                r1 = 0
                if (r7 == 0) goto L2b
                boolean r2 = r7 instanceof androidx.profileinstaller.d.b
                if (r2 != 0) goto Lc
                goto L2b
            Lc:
                androidx.profileinstaller.d$b r7 = (androidx.profileinstaller.d.b) r7
                int r2 = r6.f33039b
                int r3 = r7.f33039b
                if (r2 != r3) goto L2b
                long r2 = r6.f33040c
                long r4 = r7.f33040c
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L2b
                int r2 = r6.f33038a
                int r3 = r7.f33038a
                if (r2 != r3) goto L2b
                long r2 = r6.f33041d
                long r6 = r7.f33041d
                int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r6 != 0) goto L2b
                return r0
            L2b:
                return r1
        }

        public final int hashCode() {
                r5 = this;
                int r0 = r5.f33039b
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                long r1 = r5.f33040c
                java.lang.Long r1 = java.lang.Long.valueOf(r1)
                int r2 = r5.f33038a
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                long r3 = r5.f33041d
                java.lang.Long r5 = java.lang.Long.valueOf(r3)
                java.lang.Object[] r5 = new java.lang.Object[]{r0, r1, r2, r5}
                int r5 = java.util.Objects.hash(r5)
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    static {
            T1.f r0 = new T1.f
            r0.<init>()
            androidx.profileinstaller.d.f33035a = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.profileinstaller.d.f33036b = r0
            r0 = 0
            androidx.profileinstaller.d.f33037c = r0
            return
    }

    public static long a(android.content.Context r3) throws android.content.pm.PackageManager.NameNotFoundException {
            android.content.Context r0 = r3.getApplicationContext()
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 < r2) goto L15
            android.content.pm.PackageInfo r3 = androidx.profileinstaller.d.a.a(r0, r3)
            long r0 = r3.lastUpdateTime
            return r0
        L15:
            java.lang.String r3 = r3.getPackageName()
            r1 = 0
            android.content.pm.PackageInfo r3 = r0.getPackageInfo(r3, r1)
            long r0 = r3.lastUpdateTime
            return r0
    }

    public static androidx.profileinstaller.d.c b() {
            androidx.profileinstaller.d$c r0 = new androidx.profileinstaller.d$c
            r0.<init>()
            androidx.profileinstaller.d.f33037c = r0
            T1.f<androidx.profileinstaller.d$c> r1 = androidx.profileinstaller.d.f33035a
            r1.u(r0)
            androidx.profileinstaller.d$c r0 = androidx.profileinstaller.d.f33037c
            return r0
    }

    public static void c(android.content.Context r19, boolean r20) {
            if (r20 != 0) goto L8
            androidx.profileinstaller.d$c r0 = androidx.profileinstaller.d.f33037c
            if (r0 == 0) goto L8
            goto L101
        L8:
            java.lang.Object r1 = androidx.profileinstaller.d.f33036b
            monitor-enter(r1)
            if (r20 != 0) goto L16
            androidx.profileinstaller.d$c r0 = androidx.profileinstaller.d.f33037c     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L16
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            return
        L13:
            r0 = move-exception
            goto L102
        L16:
            r2 = 0
            r4 = 1
            r5 = 0
            android.content.res.AssetManager r0 = r19.getAssets()     // Catch: java.lang.Throwable -> L13 java.io.IOException -> L40
            java.lang.String r6 = "dexopt/baseline.prof"
            android.content.res.AssetFileDescriptor r6 = r0.openFd(r6)     // Catch: java.lang.Throwable -> L13 java.io.IOException -> L40
            long r7 = r6.getLength()     // Catch: java.lang.Throwable -> L33
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 <= 0) goto L2e
            r0 = r4
            goto L2f
        L2e:
            r0 = r5
        L2f:
            r6.close()     // Catch: java.lang.Throwable -> L13 java.io.IOException -> L40
            goto L41
        L33:
            r0 = move-exception
            r7 = r0
            if (r6 == 0) goto L3f
            r6.close()     // Catch: java.lang.Throwable -> L3b
            goto L3f
        L3b:
            r0 = move-exception
            r7.addSuppressed(r0)     // Catch: java.lang.Throwable -> L13 java.io.IOException -> L40
        L3f:
            throw r7     // Catch: java.lang.Throwable -> L13 java.io.IOException -> L40
        L40:
            r0 = r5
        L41:
            int r6 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L13
            r7 = 30
            if (r6 != r7) goto L4d
            b()     // Catch: java.lang.Throwable -> L13
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            goto L101
        L4d:
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> L13
            java.io.File r7 = new java.io.File     // Catch: java.lang.Throwable -> L13
            java.lang.String r8 = "/data/misc/profiles/ref/"
            java.lang.String r9 = r19.getPackageName()     // Catch: java.lang.Throwable -> L13
            r7.<init>(r8, r9)     // Catch: java.lang.Throwable -> L13
            java.lang.String r8 = "primary.prof"
            r6.<init>(r7, r8)     // Catch: java.lang.Throwable -> L13
            long r7 = r6.length()     // Catch: java.lang.Throwable -> L13
            boolean r6 = r6.exists()     // Catch: java.lang.Throwable -> L13
            if (r6 == 0) goto L6f
            int r6 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r6 <= 0) goto L6f
            r6 = r4
            goto L70
        L6f:
            r6 = r5
        L70:
            java.io.File r9 = new java.io.File     // Catch: java.lang.Throwable -> L13
            java.io.File r10 = new java.io.File     // Catch: java.lang.Throwable -> L13
            java.lang.String r11 = "/data/misc/profiles/cur/0/"
            java.lang.String r12 = r19.getPackageName()     // Catch: java.lang.Throwable -> L13
            r10.<init>(r11, r12)     // Catch: java.lang.Throwable -> L13
            java.lang.String r11 = "primary.prof"
            r9.<init>(r10, r11)     // Catch: java.lang.Throwable -> L13
            long r17 = r9.length()     // Catch: java.lang.Throwable -> L13
            boolean r9 = r9.exists()     // Catch: java.lang.Throwable -> L13
            if (r9 == 0) goto L92
            int r2 = (r17 > r2 ? 1 : (r17 == r2 ? 0 : -1))
            if (r2 <= 0) goto L92
            r2 = r4
            goto L93
        L92:
            r2 = r5
        L93:
            long r13 = a(r19)     // Catch: java.lang.Throwable -> L13 android.content.pm.PackageManager.NameNotFoundException -> Lfd
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L13
            java.io.File r9 = r19.getFilesDir()     // Catch: java.lang.Throwable -> L13
            java.lang.String r10 = "profileInstalled"
            r3.<init>(r9, r10)     // Catch: java.lang.Throwable -> L13
            boolean r9 = r3.exists()     // Catch: java.lang.Throwable -> L13
            if (r9 == 0) goto Lb2
            androidx.profileinstaller.d$b r9 = androidx.profileinstaller.d.b.a(r3)     // Catch: java.lang.Throwable -> L13 java.io.IOException -> Lad
            goto Lb3
        Lad:
            b()     // Catch: java.lang.Throwable -> L13
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            goto L101
        Lb2:
            r9 = 0
        Lb3:
            r10 = 2
            if (r9 == 0) goto Lc3
            long r11 = r9.f33040c     // Catch: java.lang.Throwable -> L13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 != 0) goto Lc3
            int r11 = r9.f33039b     // Catch: java.lang.Throwable -> L13
            if (r11 != r10) goto Lc1
            goto Lc3
        Lc1:
            r5 = r11
            goto Lcf
        Lc3:
            if (r0 != 0) goto Lc8
            r5 = 327680(0x50000, float:4.59177E-40)
            goto Lcf
        Lc8:
            if (r6 == 0) goto Lcc
            r5 = r4
            goto Lcf
        Lcc:
            if (r2 == 0) goto Lcf
            r5 = r10
        Lcf:
            if (r20 == 0) goto Ld6
            if (r2 == 0) goto Ld6
            if (r5 == r4) goto Ld6
            r5 = r10
        Ld6:
            if (r9 == 0) goto Le5
            int r0 = r9.f33039b     // Catch: java.lang.Throwable -> L13
            if (r0 != r10) goto Le5
            if (r5 != r4) goto Le5
            long r10 = r9.f33041d     // Catch: java.lang.Throwable -> L13
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 >= 0) goto Le5
            r5 = 3
        Le5:
            r16 = r5
            androidx.profileinstaller.d$b r12 = new androidx.profileinstaller.d$b     // Catch: java.lang.Throwable -> L13
            r15 = 1
            r12.<init>(r13, r15, r16, r17)     // Catch: java.lang.Throwable -> L13
            if (r9 == 0) goto Lf5
            boolean r0 = r9.equals(r12)     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto Lf8
        Lf5:
            r12.b(r3)     // Catch: java.lang.Throwable -> L13 java.io.IOException -> Lf8
        Lf8:
            b()     // Catch: java.lang.Throwable -> L13
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            goto L101
        Lfd:
            b()     // Catch: java.lang.Throwable -> L13
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
        L101:
            return
        L102:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L13
            throw r0
    }
}
