package com.google.android.gms.dynamite;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.b f52844b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.c f52845c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.dynamite.d f52846d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static java.lang.Boolean f52847e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static java.lang.String f52848f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f52849g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f52850h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static java.lang.Boolean f52851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.ThreadLocal f52852j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p460we.c f52853k = null;
    public static final com.google.android.gms.dynamite.a l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static p460we.e f52854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static p460we.f f52855n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f52856a;

    /* JADX INFO: compiled from: MusicApp */
    @com.google.android.gms.common.util.DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static java.lang.ClassLoader sClassLoader;

        public DynamiteLoaderClassLoader() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.lang.Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: compiled from: MusicApp */
        public interface a {
            int a(android.content.Context r1, java.lang.String r2, boolean r3) throws com.google.android.gms.dynamite.DynamiteModule.a;

            int b(android.content.Context r1, java.lang.String r2);
        }

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0629b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52857a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f52858b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f52859c;

            public C0629b() {
                    r1 = this;
                    r1.<init>()
                    r0 = 0
                    r1.f52857a = r0
                    r1.f52858b = r0
                    r1.f52859c = r0
                    return
            }
        }

        com.google.android.gms.dynamite.DynamiteModule.b.C0629b a(android.content.Context r1, java.lang.String r2, com.google.android.gms.dynamite.DynamiteModule.b.a r3) throws com.google.android.gms.dynamite.DynamiteModule.a;
    }

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.f52852j = r0
            we.c r0 = new we.c
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.f52853k = r0
            com.google.android.gms.dynamite.a r0 = new com.google.android.gms.dynamite.a
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.l = r0
            com.google.android.gms.dynamite.b r0 = new com.google.android.gms.dynamite.b
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.f52844b = r0
            com.google.android.gms.dynamite.c r0 = new com.google.android.gms.dynamite.c
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.f52845c = r0
            com.google.android.gms.dynamite.d r0 = new com.google.android.gms.dynamite.d
            r0.<init>()
            com.google.android.gms.dynamite.DynamiteModule.f52846d = r0
            return
    }

    public DynamiteModule(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f52856a = r1
            return
    }

    public static int a(android.content.Context r5, java.lang.String r6) {
            java.lang.String r0 = ".ModuleDescriptor"
            java.lang.String r1 = "com.google.android.gms.dynamite.descriptors."
            r2 = 0
            android.content.Context r5 = r5.getApplicationContext()     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            java.lang.ClassLoader r5 = r5.getClassLoader()     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            int r3 = r6.length()     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            int r3 = r3 + 61
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            r4.<init>(r3)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            r4.append(r1)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            r4.append(r6)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            r4.append(r0)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            java.lang.Class r5 = r5.loadClass(r0)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            java.lang.String r0 = "MODULE_ID"
            java.lang.reflect.Field r0 = r5.getDeclaredField(r0)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            java.lang.String r1 = "MODULE_VERSION"
            java.lang.reflect.Field r5 = r5.getDeclaredField(r1)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            r1 = 0
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            boolean r3 = p283ne.C5537l.a(r3, r6)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            if (r3 != 0) goto L5d
            java.lang.Object r5 = r0.get(r1)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            int r5 = r5.length()     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            int r5 = r5 + 50
            int r0 = r6.length()     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            int r5 = r5 + r0
            int r5 = r5 + 1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            r0.<init>(r5)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            return r2
        L5b:
            r5 = move-exception
            goto L62
        L5d:
            int r5 = r5.getInt(r1)     // Catch: java.lang.Exception -> L5b java.lang.ClassNotFoundException -> L70
            return r5
        L62:
            java.lang.String r5 = r5.getMessage()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r6 = "Failed to load module descriptor class: "
            r6.concat(r5)
            goto L7b
        L70:
            int r5 = r6.length()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            int r5 = r5 + 45
            r6.<init>(r5)
        L7b:
            return r2
    }

    public static com.google.android.gms.dynamite.DynamiteModule c(android.content.Context r23, com.google.android.gms.dynamite.DynamiteModule.b r24, java.lang.String r25) throws com.google.android.gms.dynamite.DynamiteModule.a {
            r1 = r23
            r2 = r24
            r3 = r25
            java.lang.String r0 = "VersionPolicy returned invalid code:"
            java.lang.String r4 = "."
            java.lang.String r5 = " and remote version is "
            java.lang.String r6 = " found. Local version is "
            java.lang.String r7 = "No acceptable module "
            android.content.Context r8 = r1.getApplicationContext()
            if (r8 == 0) goto L2e4
            java.lang.ThreadLocal r9 = com.google.android.gms.dynamite.DynamiteModule.f52852j
            java.lang.Object r10 = r9.get()
            we.d r10 = (p460we.d) r10
            we.d r11 = new we.d
            r11.<init>()
            r9.set(r11)
            we.c r12 = com.google.android.gms.dynamite.DynamiteModule.f52853k
            java.lang.Object r13 = r12.get()
            java.lang.Long r13 = (java.lang.Long) r13
            long r14 = r13.longValue()
            r16 = 0
            long r18 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L2c5
            r20 = r14
            java.lang.Long r14 = java.lang.Long.valueOf(r18)     // Catch: java.lang.Throwable -> L89
            r12.set(r14)     // Catch: java.lang.Throwable -> L89
            com.google.android.gms.dynamite.a r14 = com.google.android.gms.dynamite.DynamiteModule.l     // Catch: java.lang.Throwable -> L89
            com.google.android.gms.dynamite.DynamiteModule$b$b r14 = r2.a(r1, r3, r14)     // Catch: java.lang.Throwable -> L89
            int r15 = r14.f52857a     // Catch: java.lang.Throwable -> L89
            r18 = r15
            int r15 = r14.f52858b     // Catch: java.lang.Throwable -> L89
            int r19 = r3.length()     // Catch: java.lang.Throwable -> L89
            int r19 = r19 + 26
            java.lang.String r18 = java.lang.String.valueOf(r18)     // Catch: java.lang.Throwable -> L89
            int r18 = r18.length()     // Catch: java.lang.Throwable -> L89
            int r19 = r19 + r18
            int r19 = r19 + 19
            int r18 = r3.length()     // Catch: java.lang.Throwable -> L89
            int r19 = r19 + r18
            r18 = r15
            r15 = 1
            int r19 = r19 + 1
            java.lang.String r18 = java.lang.String.valueOf(r18)     // Catch: java.lang.Throwable -> L89
            int r18 = r18.length()     // Catch: java.lang.Throwable -> L89
            int r15 = r19 + r18
            r18 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L89
            r4.<init>(r15)     // Catch: java.lang.Throwable -> L89
            int r4 = r14.f52859c     // Catch: java.lang.Throwable -> L89
            if (r4 == 0) goto L27d
            r15 = -1
            if (r4 != r15) goto L87
            int r4 = r14.f52857a     // Catch: java.lang.Throwable -> L89
            if (r4 == 0) goto L27d
            r4 = r15
        L87:
            r15 = 1
            goto L8c
        L89:
            r0 = move-exception
            goto L2c8
        L8c:
            if (r4 != r15) goto L92
            int r15 = r14.f52858b     // Catch: java.lang.Throwable -> L89
            if (r15 == 0) goto L27d
        L92:
            r5 = -1
            if (r4 != r5) goto Lb5
            java.lang.String r0 = "Selected local version of "
            r0.concat(r3)     // Catch: java.lang.Throwable -> L89
            com.google.android.gms.dynamite.DynamiteModule r0 = new com.google.android.gms.dynamite.DynamiteModule     // Catch: java.lang.Throwable -> L89
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L89
            int r1 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r1 != 0) goto La7
            r12.remove()
            goto Laa
        La7:
            r12.set(r13)
        Laa:
            android.database.Cursor r1 = r11.f82326a
            if (r1 == 0) goto Lb1
            r1.close()
        Lb1:
            r9.set(r10)
            return r0
        Lb5:
            r15 = 1
            if (r4 != r15) goto L25e
            int r0 = r14.f52858b     // Catch: java.lang.Throwable -> L89 com.google.android.gms.dynamite.DynamiteModule.a -> L200
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r4 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            boolean r5 = e(r1)     // Catch: java.lang.Throwable -> L1ec
            if (r5 == 0) goto L1ee
            java.lang.Boolean r5 = com.google.android.gms.dynamite.DynamiteModule.f52847e     // Catch: java.lang.Throwable -> L1ec
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1ec
            if (r5 == 0) goto L1e4
            boolean r4 = r5.booleanValue()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r5 = 2
            if (r4 == 0) goto L163
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            int r4 = r4 + 40
            java.lang.String r6 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            int r6 = r6.length()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            int r4 = r4 + r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r4 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            we.f r6 = com.google.android.gms.dynamite.DynamiteModule.f52855n     // Catch: java.lang.Throwable -> L160
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L160
            if (r6 == 0) goto L158
            java.lang.Object r4 = r9.get()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            we.d r4 = (p460we.d) r4     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            if (r4 == 0) goto L150
            android.database.Cursor r7 = r4.f82326a     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            if (r7 == 0) goto L150
            android.content.Context r7 = r1.getApplicationContext()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            android.database.Cursor r4 = r4.f82326a     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            ve.b r9 = new ve.b     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r12 = 0
            r9.<init>(r12)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r9 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r9)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            int r12 = com.google.android.gms.dynamite.DynamiteModule.f52850h     // Catch: java.lang.Throwable -> L14d
            if (r12 < r5) goto L10c
            r15 = 1
            goto L10d
        L10c:
            r15 = 0
        L10d:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L14d
            if (r15 == 0) goto L11f
            ve.b r5 = new ve.b     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            ve.b r7 = new ve.b     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r7.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            ve.a r0 = r6.M3(r5, r3, r0, r7)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            goto L12d
        L11f:
            ve.b r5 = new ve.b     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            ve.b r7 = new ve.b     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r7.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            ve.a r0 = r6.j1(r5, r3, r0, r7)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L12d:
            java.lang.Object r0 = p441ve.b.j1(r0)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            if (r0 == 0) goto L145
            com.google.android.gms.dynamite.DynamiteModule r4 = new com.google.android.gms.dynamite.DynamiteModule     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            goto L23a
        L13c:
            r0 = move-exception
            goto L1f8
        L13f:
            r0 = move-exception
            goto L202
        L142:
            r0 = move-exception
            goto L203
        L145:
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            java.lang.String r4 = "Failed to get module context"
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            throw r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L14d:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L14d
            throw r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L150:
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            java.lang.String r4 = "No result cursor"
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            throw r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L158:
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            java.lang.String r4 = "DynamiteLoaderV2 was not cached."
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            throw r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L160:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L160
            throw r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L163:
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            int r4 = r4 + 40
            java.lang.String r6 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            int r6 = r6.length()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            int r4 = r4 + r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            we.e r4 = h(r1)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            if (r4 == 0) goto L1dc
            android.os.Parcel r6 = r4.A()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r7 = 6
            android.os.Parcel r6 = r4.s(r6, r7)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            int r7 = r6.readInt()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r6.recycle()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r6 = 3
            if (r7 < r6) goto L1b1
            java.lang.Object r5 = r9.get()     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            we.d r5 = (p460we.d) r5     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            if (r5 == 0) goto L1a9
            ve.b r6 = new ve.b     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            android.database.Cursor r5 = r5.f82326a     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            ve.b r7 = new ve.b     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r7.<init>(r5)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            ve.a r0 = r4.O3(r6, r3, r0, r7)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            goto L1c6
        L1a9:
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            java.lang.String r4 = "No cached result cursor holder"
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            throw r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L1b1:
            if (r7 != r5) goto L1bd
            ve.b r5 = new ve.b     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            ve.a r0 = r4.M3(r5, r3, r0)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            goto L1c6
        L1bd:
            ve.b r5 = new ve.b     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            ve.a r0 = r4.j1(r5, r3, r0)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L1c6:
            java.lang.Object r0 = p441ve.b.j1(r0)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            if (r0 == 0) goto L1d4
            com.google.android.gms.dynamite.DynamiteModule r4 = new com.google.android.gms.dynamite.DynamiteModule     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            goto L23a
        L1d4:
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            java.lang.String r4 = "Failed to load remote module."
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            throw r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L1dc:
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            java.lang.String r4 = "Failed to create IDynamiteLoader."
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            throw r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L1e4:
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            java.lang.String r4 = "Failed to determine which loading route to use."
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
            throw r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L1ec:
            r0 = move-exception
            goto L1f6
        L1ee:
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L1ec
            java.lang.String r5 = "Remote loading disabled"
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L1ec
            throw r0     // Catch: java.lang.Throwable -> L1ec
        L1f6:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1ec
            throw r0     // Catch: java.lang.Throwable -> L13c com.google.android.gms.dynamite.DynamiteModule.a -> L13f android.os.RemoteException -> L142
        L1f8:
            com.google.android.gms.dynamite.DynamiteModule$a r4 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L89 com.google.android.gms.dynamite.DynamiteModule.a -> L200
            java.lang.String r5 = "Failed to load remote module."
            r4.<init>(r5, r0)     // Catch: java.lang.Throwable -> L89 com.google.android.gms.dynamite.DynamiteModule.a -> L200
            throw r4     // Catch: java.lang.Throwable -> L89 com.google.android.gms.dynamite.DynamiteModule.a -> L200
        L200:
            r0 = move-exception
            goto L20b
        L202:
            throw r0     // Catch: java.lang.Throwable -> L89 com.google.android.gms.dynamite.DynamiteModule.a -> L200
        L203:
            com.google.android.gms.dynamite.DynamiteModule$a r4 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L89 com.google.android.gms.dynamite.DynamiteModule.a -> L200
            java.lang.String r5 = "Failed to load remote module."
            r4.<init>(r5, r0)     // Catch: java.lang.Throwable -> L89 com.google.android.gms.dynamite.DynamiteModule.a -> L200
            throw r4     // Catch: java.lang.Throwable -> L89 com.google.android.gms.dynamite.DynamiteModule.a -> L200
        L20b:
            java.lang.String r4 = r0.getMessage()     // Catch: java.lang.Throwable -> L89
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L89
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L89
            int r4 = r4 + 30
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L89
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L89
            int r4 = r14.f52857a     // Catch: java.lang.Throwable -> L89
            if (r4 == 0) goto L256
            com.google.android.gms.dynamite.e r5 = new com.google.android.gms.dynamite.e     // Catch: java.lang.Throwable -> L89
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L89
            com.google.android.gms.dynamite.DynamiteModule$b$b r1 = r2.a(r1, r3, r5)     // Catch: java.lang.Throwable -> L89
            int r1 = r1.f52859c     // Catch: java.lang.Throwable -> L89
            r5 = -1
            if (r1 != r5) goto L256
            java.lang.String r0 = "Selected local version of "
            r0.concat(r3)     // Catch: java.lang.Throwable -> L89
            com.google.android.gms.dynamite.DynamiteModule r4 = new com.google.android.gms.dynamite.DynamiteModule     // Catch: java.lang.Throwable -> L89
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L89
        L23a:
            int r0 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r0 != 0) goto L244
            we.c r0 = com.google.android.gms.dynamite.DynamiteModule.f52853k
            r0.remove()
            goto L249
        L244:
            we.c r0 = com.google.android.gms.dynamite.DynamiteModule.f52853k
            r0.set(r13)
        L249:
            android.database.Cursor r0 = r11.f82326a
            if (r0 == 0) goto L250
            r0.close()
        L250:
            java.lang.ThreadLocal r0 = com.google.android.gms.dynamite.DynamiteModule.f52852j
            r0.set(r10)
            return r4
        L256:
            com.google.android.gms.dynamite.DynamiteModule$a r1 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L89
            java.lang.String r2 = "Remote load failed. No local fallback found."
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L89
            throw r1     // Catch: java.lang.Throwable -> L89
        L25e:
            com.google.android.gms.dynamite.DynamiteModule$a r1 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L89
            java.lang.String r2 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L89
            int r2 = r2.length()     // Catch: java.lang.Throwable -> L89
            int r2 = r2 + 36
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L89
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L89
            r3.append(r0)     // Catch: java.lang.Throwable -> L89
            r3.append(r4)     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L89
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L89
            throw r1     // Catch: java.lang.Throwable -> L89
        L27d:
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L89
            int r1 = r14.f52857a     // Catch: java.lang.Throwable -> L89
            int r2 = r14.f52858b     // Catch: java.lang.Throwable -> L89
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L89
            int r4 = r4 + 46
            java.lang.String r8 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L89
            int r8 = r8.length()     // Catch: java.lang.Throwable -> L89
            int r4 = r4 + r8
            int r4 = r4 + 23
            java.lang.String r8 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L89
            int r8 = r8.length()     // Catch: java.lang.Throwable -> L89
            int r4 = r4 + r8
            r22 = 1
            int r4 = r4 + 1
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L89
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L89
            r8.append(r7)     // Catch: java.lang.Throwable -> L89
            r8.append(r3)     // Catch: java.lang.Throwable -> L89
            r8.append(r6)     // Catch: java.lang.Throwable -> L89
            r8.append(r1)     // Catch: java.lang.Throwable -> L89
            r8.append(r5)     // Catch: java.lang.Throwable -> L89
            r8.append(r2)     // Catch: java.lang.Throwable -> L89
            r1 = r18
            r8.append(r1)     // Catch: java.lang.Throwable -> L89
            java.lang.String r1 = r8.toString()     // Catch: java.lang.Throwable -> L89
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L89
            throw r0     // Catch: java.lang.Throwable -> L89
        L2c5:
            r0 = move-exception
            r20 = r14
        L2c8:
            int r1 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r1 != 0) goto L2d2
            we.c r1 = com.google.android.gms.dynamite.DynamiteModule.f52853k
            r1.remove()
            goto L2d7
        L2d2:
            we.c r1 = com.google.android.gms.dynamite.DynamiteModule.f52853k
            r1.set(r13)
        L2d7:
            android.database.Cursor r1 = r11.f82326a
            if (r1 == 0) goto L2de
            r1.close()
        L2de:
            java.lang.ThreadLocal r1 = com.google.android.gms.dynamite.DynamiteModule.f52852j
            r1.set(r10)
            throw r0
        L2e4:
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a
            java.lang.String r1 = "null application Context"
            r0.<init>(r1)
            throw r0
    }

    public static int d(android.content.Context r11, java.lang.String r12, boolean r13) {
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r1 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Boolean r0 = com.google.android.gms.dynamite.DynamiteModule.f52847e     // Catch: java.lang.Throwable -> L4b
            r2 = 1
            r3 = 0
            r4 = 0
            if (r0 != 0) goto Lb9
            android.content.Context r0 = r11.getApplicationContext()     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> La5
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> La5
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader> r5 = com.google.android.gms.dynamite.DynamiteModule.DynamiteLoaderClassLoader.class
            java.lang.String r5 = r5.getName()     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> La5
            java.lang.Class r0 = r0.loadClass(r5)     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> La5
            java.lang.String r5 = "sClassLoader"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r5)     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> La5
            java.lang.Class r5 = r0.getDeclaringClass()     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> La5
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> La5
            java.lang.Object r6 = r0.get(r4)     // Catch: java.lang.Throwable -> L37
            java.lang.ClassLoader r6 = (java.lang.ClassLoader) r6     // Catch: java.lang.Throwable -> L37
            java.lang.ClassLoader r7 = java.lang.ClassLoader.getSystemClassLoader()     // Catch: java.lang.Throwable -> L37
            if (r6 != r7) goto L3a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L37
            goto La1
        L37:
            r0 = move-exception
            goto La3
        L3a:
            if (r6 == 0) goto L42
            g(r6)     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L3f
        L3f:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L37
            goto La1
        L42:
            boolean r6 = e(r11)     // Catch: java.lang.Throwable -> L37
            if (r6 != 0) goto L4f
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L37
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4b
            return r3
        L4b:
            r0 = move-exception
            r12 = r0
            goto L1d2
        L4f:
            boolean r6 = com.google.android.gms.dynamite.DynamiteModule.f52849g     // Catch: java.lang.Throwable -> L37
            if (r6 != 0) goto L98
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L37
            boolean r7 = r6.equals(r4)     // Catch: java.lang.Throwable -> L37
            if (r7 == 0) goto L5c
            goto L98
        L5c:
            int r7 = f(r11, r12, r13, r2)     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            java.lang.String r8 = com.google.android.gms.dynamite.DynamiteModule.f52848f     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            if (r8 == 0) goto L8b
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            if (r8 == 0) goto L6b
            goto L8b
        L6b:
            java.lang.ClassLoader r8 = p460we.b.a()     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            if (r8 == 0) goto L72
            goto L80
        L72:
            dalvik.system.DelegateLastClassLoader r8 = new dalvik.system.DelegateLastClassLoader     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            java.lang.String r9 = com.google.android.gms.dynamite.DynamiteModule.f52848f     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            p283ne.C5538m.h(r9)     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            java.lang.ClassLoader r10 = java.lang.ClassLoader.getSystemClassLoader()     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            r8.<init>(r9, r10)     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
        L80:
            g(r8)     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            r0.set(r4, r8)     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            com.google.android.gms.dynamite.DynamiteModule.f52847e = r6     // Catch: java.lang.Throwable -> L37 com.google.android.gms.dynamite.DynamiteModule.a -> L8e
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L37
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4b
            return r7
        L8b:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L37
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4b
            return r7
        L8e:
            java.lang.ClassLoader r6 = java.lang.ClassLoader.getSystemClassLoader()     // Catch: java.lang.Throwable -> L37
            r0.set(r4, r6)     // Catch: java.lang.Throwable -> L37
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L37
            goto La1
        L98:
            java.lang.ClassLoader r6 = java.lang.ClassLoader.getSystemClassLoader()     // Catch: java.lang.Throwable -> L37
            r0.set(r4, r6)     // Catch: java.lang.Throwable -> L37
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L37
        La1:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L37
            goto Lb7
        La3:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L37
            throw r0     // Catch: java.lang.Throwable -> L4b java.lang.Throwable -> La5 java.lang.Throwable -> La5 java.lang.Throwable -> La5
        La5:
            r0 = move-exception
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L4b
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L4b
            int r0 = r0 + 30
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4b
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L4b
        Lb7:
            com.google.android.gms.dynamite.DynamiteModule.f52847e = r0     // Catch: java.lang.Throwable -> L4b
        Lb9:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4b
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto Ldf
            int r11 = f(r11, r12, r13, r3)     // Catch: java.lang.Throwable -> Lc5 com.google.android.gms.dynamite.DynamiteModule.a -> Lc9
            return r11
        Lc5:
            r0 = move-exception
            r12 = r0
            goto L1d4
        Lc9:
            r0 = move-exception
            r12 = r0
            java.lang.String r12 = r12.getMessage()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> Lc5
            int r12 = r12.length()     // Catch: java.lang.Throwable -> Lc5
            int r12 = r12 + 42
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc5
            r13.<init>(r12)     // Catch: java.lang.Throwable -> Lc5
            return r3
        Ldf:
            we.e r5 = h(r11)     // Catch: java.lang.Throwable -> Lc5
            if (r5 != 0) goto Le7
            goto L1c8
        Le7:
            android.os.Parcel r0 = r5.A()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r1 = 6
            android.os.Parcel r0 = r5.s(r0, r1)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            int r1 = r0.readInt()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r0.recycle()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r0 = 3
            if (r1 < r0) goto L16b
            java.lang.ThreadLocal r0 = com.google.android.gms.dynamite.DynamiteModule.f52852j     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            java.lang.Object r1 = r0.get()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            we.d r1 = (p460we.d) r1     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            if (r1 == 0) goto L112
            android.database.Cursor r1 = r1.f82326a     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            if (r1 == 0) goto L112
            int r3 = r1.getInt(r3)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            goto L1c8
        L10e:
            r0 = move-exception
            r12 = r0
            goto L1af
        L112:
            ve.b r6 = new ve.b     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r6.<init>(r11)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            we.c r1 = com.google.android.gms.dynamite.DynamiteModule.f52853k     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            java.lang.Object r1 = r1.get()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            java.lang.Long r1 = (java.lang.Long) r1     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            long r9 = r1.longValue()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r7 = r12
            r8 = r13
            ve.a r12 = r5.N3(r6, r7, r8, r9)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            java.lang.Object r12 = p441ve.b.j1(r12)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            android.database.Cursor r12 = (android.database.Cursor) r12     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            if (r12 == 0) goto L165
            boolean r13 = r12.moveToFirst()     // Catch: java.lang.Throwable -> L15a android.os.RemoteException -> L15d
            if (r13 != 0) goto L138
            goto L165
        L138:
            int r13 = r12.getInt(r3)     // Catch: java.lang.Throwable -> L15a android.os.RemoteException -> L15d
            if (r13 <= 0) goto L151
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L15a android.os.RemoteException -> L15d
            we.d r0 = (p460we.d) r0     // Catch: java.lang.Throwable -> L15a android.os.RemoteException -> L15d
            if (r0 == 0) goto L14d
            android.database.Cursor r1 = r0.f82326a     // Catch: java.lang.Throwable -> L15a android.os.RemoteException -> L15d
            if (r1 != 0) goto L14d
            r0.f82326a = r12     // Catch: java.lang.Throwable -> L15a android.os.RemoteException -> L15d
            goto L14e
        L14d:
            r2 = r3
        L14e:
            if (r2 == 0) goto L151
            goto L152
        L151:
            r4 = r12
        L152:
            if (r4 == 0) goto L157
            r4.close()     // Catch: java.lang.Throwable -> Lc5
        L157:
            r3 = r13
            goto L1c8
        L15a:
            r0 = move-exception
            r13 = r0
            goto L160
        L15d:
            r0 = move-exception
            r13 = r0
            goto L163
        L160:
            r4 = r12
            goto L1cc
        L163:
            r4 = r12
            goto L1b0
        L165:
            if (r12 == 0) goto L1c8
            r12.close()     // Catch: java.lang.Throwable -> Lc5
            goto L1c8
        L16b:
            r7 = r12
            r8 = r13
            r12 = 2
            if (r1 != r12) goto L18f
            ve.b r12 = new ve.b     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r12.<init>(r11)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            android.os.Parcel r13 = r5.A()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            Ie.j.b(r13, r12)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r13.writeString(r7)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r13.writeInt(r8)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r12 = 5
            android.os.Parcel r12 = r5.s(r13, r12)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            int r13 = r12.readInt()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r12.recycle()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            goto L157
        L18f:
            ve.b r12 = new ve.b     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r12.<init>(r11)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            android.os.Parcel r13 = r5.A()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            Ie.j.b(r13, r12)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r13.writeString(r7)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r13.writeInt(r8)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            android.os.Parcel r12 = r5.s(r13, r0)     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            int r13 = r12.readInt()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            r12.recycle()     // Catch: android.os.RemoteException -> L10e java.lang.Throwable -> L1c9
            goto L157
        L1ad:
            r13 = r12
            goto L1cc
        L1af:
            r13 = r12
        L1b0:
            java.lang.String r12 = r13.getMessage()     // Catch: java.lang.Throwable -> L1c9
            java.lang.String r12 = java.lang.String.valueOf(r12)     // Catch: java.lang.Throwable -> L1c9
            int r12 = r12.length()     // Catch: java.lang.Throwable -> L1c9
            int r12 = r12 + 42
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1c9
            r13.<init>(r12)     // Catch: java.lang.Throwable -> L1c9
            if (r4 == 0) goto L1c8
            r4.close()     // Catch: java.lang.Throwable -> Lc5
        L1c8:
            return r3
        L1c9:
            r0 = move-exception
            r12 = r0
            goto L1ad
        L1cc:
            if (r4 == 0) goto L1d1
            r4.close()     // Catch: java.lang.Throwable -> Lc5
        L1d1:
            throw r13     // Catch: java.lang.Throwable -> Lc5
        L1d2:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4b
            throw r12     // Catch: java.lang.Throwable -> Lc5
        L1d4:
            p283ne.C5538m.h(r11)     // Catch: java.lang.Exception -> L1d7
        L1d7:
            throw r12
    }

    public static boolean e(android.content.Context r5) {
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1 = 0
            boolean r1 = r0.equals(r1)
            r2 = 1
            if (r1 == 0) goto Lb
            return r2
        Lb:
            java.lang.Boolean r1 = com.google.android.gms.dynamite.DynamiteModule.f52851i
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14
            return r2
        L14:
            java.lang.Boolean r0 = com.google.android.gms.dynamite.DynamiteModule.f52851i
            r1 = 0
            if (r0 != 0) goto L51
            android.content.pm.PackageManager r0 = r5.getPackageManager()
            r3 = 268435456(0x10000000, float:2.524355E-29)
            java.lang.String r4 = "com.google.android.gms.chimera"
            android.content.pm.ProviderInfo r0 = r0.resolveContentProvider(r4, r3)
            je.f r3 = p206je.C5159f.f61155b
            r4 = 10000000(0x989680, float:1.4012985E-38)
            int r5 = r3.b(r5, r4)
            if (r5 != 0) goto L3d
            if (r0 == 0) goto L3d
            java.lang.String r5 = "com.google.android.gms"
            java.lang.String r3 = r0.packageName
            boolean r5 = r5.equals(r3)
            if (r5 == 0) goto L3d
            r1 = r2
        L3d:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
            com.google.android.gms.dynamite.DynamiteModule.f52851i = r5
            if (r1 == 0) goto L51
            android.content.pm.ApplicationInfo r5 = r0.applicationInfo
            if (r5 == 0) goto L51
            int r5 = r5.flags
            r5 = r5 & 129(0x81, float:1.81E-43)
            if (r5 != 0) goto L51
            com.google.android.gms.dynamite.DynamiteModule.f52849g = r2
        L51:
            return r1
    }

    public static int f(android.content.Context r14, java.lang.String r15, boolean r16, boolean r17) throws com.google.android.gms.dynamite.DynamiteModule.a {
            java.lang.String r1 = "V2 version check failed: "
            r2 = 0
            we.c r0 = com.google.android.gms.dynamite.DynamiteModule.f52853k     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            long r3 = r0.longValue()     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            java.lang.String r0 = "api_force_staging"
            java.lang.String r5 = "api"
            r6 = 1
            r7 = r16
            if (r6 == r7) goto L19
            r0 = r5
        L19:
            android.net.Uri$Builder r5 = new android.net.Uri$Builder     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            r5.<init>()     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            java.lang.String r7 = "content"
            android.net.Uri$Builder r5 = r5.scheme(r7)     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            java.lang.String r7 = "com.google.android.gms.chimera"
            android.net.Uri$Builder r5 = r5.authority(r7)     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            android.net.Uri$Builder r0 = r5.path(r0)     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            android.net.Uri$Builder r0 = r0.appendPath(r15)     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            java.lang.String r5 = "requestStartUptime"
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r5, r3)     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            android.net.Uri r8 = r0.build()     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            android.content.ContentResolver r14 = r14.getContentResolver()     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            android.content.ContentProviderClient r7 = r14.acquireUnstableContentProviderClient(r8)     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            r14 = 0
            r3 = 2
            if (r7 != 0) goto L4f
        L4c:
            r8 = r2
            goto Le5
        L4f:
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            android.database.Cursor r4 = r7.query(r8, r9, r10, r11, r12)     // Catch: android.os.RemoteException -> L59 java.lang.Throwable -> Ld5
            if (r4 != 0) goto L5d
        L59:
            r7.release()     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            goto L4c
        L5d:
            int r0 = r4.getCount()     // Catch: java.lang.Throwable -> L93
            int r5 = r4.getColumnCount()     // Catch: java.lang.Throwable -> L93
            android.database.MatrixCursor r8 = new android.database.MatrixCursor     // Catch: java.lang.Throwable -> L93
            java.lang.String[] r9 = r4.getColumnNames()     // Catch: java.lang.Throwable -> L93
            r8.<init>(r9, r0)     // Catch: java.lang.Throwable -> L93
            r9 = r14
        L6f:
            if (r9 >= r0) goto Lce
            boolean r10 = r4.moveToPosition(r9)     // Catch: java.lang.Throwable -> L93
            if (r10 == 0) goto Lc6
            java.lang.Object[] r10 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L93
            r11 = r14
        L7a:
            if (r11 >= r5) goto Lc0
            int r12 = r4.getType(r11)     // Catch: java.lang.Throwable -> L93
            if (r12 == 0) goto Lbb
            if (r12 == r6) goto Lb0
            if (r12 == r3) goto La5
            r13 = 3
            if (r12 == r13) goto L9e
            r13 = 4
            if (r12 != r13) goto L96
            byte[] r12 = r4.getBlob(r11)     // Catch: java.lang.Throwable -> L93
            r10[r11] = r12     // Catch: java.lang.Throwable -> L93
            goto Lbd
        L93:
            r0 = move-exception
            r5 = r0
            goto Ld8
        L96:
            android.os.RemoteException r0 = new android.os.RemoteException     // Catch: java.lang.Throwable -> L93
            java.lang.String r5 = "Unknown column type"
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L93
            throw r0     // Catch: java.lang.Throwable -> L93
        L9e:
            java.lang.String r12 = r4.getString(r11)     // Catch: java.lang.Throwable -> L93
            r10[r11] = r12     // Catch: java.lang.Throwable -> L93
            goto Lbd
        La5:
            double r12 = r4.getDouble(r11)     // Catch: java.lang.Throwable -> L93
            java.lang.Double r12 = java.lang.Double.valueOf(r12)     // Catch: java.lang.Throwable -> L93
            r10[r11] = r12     // Catch: java.lang.Throwable -> L93
            goto Lbd
        Lb0:
            long r12 = r4.getLong(r11)     // Catch: java.lang.Throwable -> L93
            java.lang.Long r12 = java.lang.Long.valueOf(r12)     // Catch: java.lang.Throwable -> L93
            r10[r11] = r12     // Catch: java.lang.Throwable -> L93
            goto Lbd
        Lbb:
            r10[r11] = r2     // Catch: java.lang.Throwable -> L93
        Lbd:
            int r11 = r11 + 1
            goto L7a
        Lc0:
            r8.addRow(r10)     // Catch: java.lang.Throwable -> L93
            int r9 = r9 + 1
            goto L6f
        Lc6:
            android.os.RemoteException r0 = new android.os.RemoteException     // Catch: java.lang.Throwable -> L93
            java.lang.String r5 = "Cursor read incomplete (ContentProvider dead?)"
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L93
            throw r0     // Catch: java.lang.Throwable -> L93
        Lce:
            r4.close()     // Catch: android.os.RemoteException -> L59 java.lang.Throwable -> Ld5
            r7.release()     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            goto Le5
        Ld5:
            r0 = move-exception
            r14 = r0
            goto Le1
        Ld8:
            r4.close()     // Catch: java.lang.Throwable -> Ldc
            goto Le0
        Ldc:
            r0 = move-exception
            r5.addSuppressed(r0)     // Catch: android.os.RemoteException -> L59 java.lang.Throwable -> Ld5
        Le0:
            throw r5     // Catch: android.os.RemoteException -> L59 java.lang.Throwable -> Ld5
        Le1:
            r7.release()     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            throw r14     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
        Le5:
            if (r8 == 0) goto L15d
            boolean r0 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
            if (r0 == 0) goto L15d
            int r0 = r8.getInt(r14)     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
            if (r0 <= 0) goto L13a
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r4 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
            java.lang.String r3 = r8.getString(r3)     // Catch: java.lang.Throwable -> L10b
            com.google.android.gms.dynamite.DynamiteModule.f52848f = r3     // Catch: java.lang.Throwable -> L10b
            java.lang.String r3 = "loaderVersion"
            int r3 = r8.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L10b
            if (r3 < 0) goto L10e
            int r3 = r8.getInt(r3)     // Catch: java.lang.Throwable -> L10b
            com.google.android.gms.dynamite.DynamiteModule.f52850h = r3     // Catch: java.lang.Throwable -> L10b
            goto L10e
        L10b:
            r0 = move-exception
            r14 = r0
            goto L13c
        L10e:
            java.lang.String r3 = "disableStandaloneDynamiteLoader2"
            int r3 = r8.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L10b
            if (r3 < 0) goto L122
            int r3 = r8.getInt(r3)     // Catch: java.lang.Throwable -> L10b
            if (r3 == 0) goto L11e
            r3 = r6
            goto L11f
        L11e:
            r3 = r14
        L11f:
            com.google.android.gms.dynamite.DynamiteModule.f52849g = r3     // Catch: java.lang.Throwable -> L10b
            goto L123
        L122:
            r3 = r14
        L123:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L10b
            java.lang.ThreadLocal r4 = com.google.android.gms.dynamite.DynamiteModule.f52852j     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
            we.d r4 = (p460we.d) r4     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
            if (r4 == 0) goto L135
            android.database.Cursor r5 = r4.f82326a     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
            if (r5 != 0) goto L135
            r4.f82326a = r8     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
            goto L136
        L135:
            r6 = r14
        L136:
            r14 = r3
            if (r6 == 0) goto L13a
            goto L144
        L13a:
            r2 = r8
            goto L144
        L13c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L10b
            throw r14     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
        L13e:
            r0 = move-exception
            r14 = r0
            goto L165
        L141:
            r0 = move-exception
            r14 = r0
            goto L167
        L144:
            if (r17 == 0) goto L157
            if (r14 != 0) goto L149
            goto L157
        L149:
            com.google.android.gms.dynamite.DynamiteModule$a r14 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            java.lang.String r0 = "forcing fallback to container DynamiteLoader impl"
            r14.<init>(r0)     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
            throw r14     // Catch: java.lang.Throwable -> L151 java.lang.Exception -> L154
        L151:
            r0 = move-exception
            r14 = r0
            goto L190
        L154:
            r0 = move-exception
            r14 = r0
            goto L168
        L157:
            if (r2 == 0) goto L15c
            r2.close()
        L15c:
            return r0
        L15d:
            com.google.android.gms.dynamite.DynamiteModule$a r14 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
            java.lang.String r0 = "Failed to connect to dynamite module ContentResolver."
            r14.<init>(r0)     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
            throw r14     // Catch: java.lang.Throwable -> L13e java.lang.Exception -> L141
        L165:
            r2 = r8
            goto L190
        L167:
            r2 = r8
        L168:
            boolean r0 = r14 instanceof com.google.android.gms.dynamite.DynamiteModule.a     // Catch: java.lang.Throwable -> L151
            if (r0 != 0) goto L18f
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a     // Catch: java.lang.Throwable -> L151
            java.lang.String r3 = r14.getMessage()     // Catch: java.lang.Throwable -> L151
            java.lang.String r4 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L151
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L151
            int r4 = r4 + 25
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L151
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L151
            r5.append(r1)     // Catch: java.lang.Throwable -> L151
            r5.append(r3)     // Catch: java.lang.Throwable -> L151
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Throwable -> L151
            r0.<init>(r1, r14)     // Catch: java.lang.Throwable -> L151
            throw r0     // Catch: java.lang.Throwable -> L151
        L18f:
            throw r14     // Catch: java.lang.Throwable -> L151
        L190:
            if (r2 == 0) goto L195
            r2.close()
        L195:
            throw r14
    }

    public static void g(java.lang.ClassLoader r3) throws com.google.android.gms.dynamite.DynamiteModule.a {
            java.lang.String r0 = "com.google.android.gms.dynamite.IDynamiteLoaderV2"
            java.lang.String r1 = "com.google.android.gms.dynamiteloader.DynamiteLoaderV2"
            java.lang.Class r3 = r3.loadClass(r1)     // Catch: java.lang.Throwable -> L30
            r1 = 0
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L30
            java.lang.reflect.Constructor r3 = r3.getConstructor(r2)     // Catch: java.lang.Throwable -> L30
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L30
            java.lang.Object r3 = r3.newInstance(r1)     // Catch: java.lang.Throwable -> L30
            android.os.IBinder r3 = (android.os.IBinder) r3     // Catch: java.lang.Throwable -> L30
            if (r3 != 0) goto L1b
            r3 = 0
            goto L2d
        L1b:
            android.os.IInterface r1 = r3.queryLocalInterface(r0)     // Catch: java.lang.Throwable -> L30
            boolean r2 = r1 instanceof p460we.f     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L27
            r3 = r1
            we.f r3 = (p460we.f) r3     // Catch: java.lang.Throwable -> L30
            goto L2d
        L27:
            we.f r1 = new we.f     // Catch: java.lang.Throwable -> L30
            r1.<init>(r3, r0)     // Catch: java.lang.Throwable -> L30
            r3 = r1
        L2d:
            com.google.android.gms.dynamite.DynamiteModule.f52855n = r3     // Catch: java.lang.Throwable -> L30
            return
        L30:
            r3 = move-exception
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a
            java.lang.String r1 = "Failed to instantiate dynamite loader"
            r0.<init>(r1, r3)
            throw r0
    }

    public static p460we.e h(android.content.Context r4) {
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r0 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r0)
            we.e r1 = com.google.android.gms.dynamite.DynamiteModule.f52854m     // Catch: java.lang.Throwable -> L9
            if (r1 == 0) goto Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return r1
        L9:
            r4 = move-exception
            goto L58
        Lb:
            r1 = 0
            java.lang.String r2 = "com.google.android.gms"
            r3 = 3
            android.content.Context r4 = r4.createPackageContext(r2, r3)     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
            java.lang.String r2 = "com.google.android.gms.chimera.container.DynamiteLoaderImpl"
            java.lang.Class r4 = r4.loadClass(r2)     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
            java.lang.Object r4 = r4.newInstance()     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
            android.os.IBinder r4 = (android.os.IBinder) r4     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
            if (r4 != 0) goto L27
            r2 = r1
            goto L3d
        L27:
            java.lang.String r2 = "com.google.android.gms.dynamite.IDynamiteLoader"
            android.os.IInterface r2 = r4.queryLocalInterface(r2)     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
            boolean r3 = r2 instanceof p460we.e     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
            if (r3 == 0) goto L36
            we.e r2 = (p460we.e) r2     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
            goto L3d
        L34:
            r4 = move-exception
            goto L43
        L36:
            we.e r2 = new we.e     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
            java.lang.String r3 = "com.google.android.gms.dynamite.IDynamiteLoader"
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
        L3d:
            if (r2 == 0) goto L56
            com.google.android.gms.dynamite.DynamiteModule.f52854m = r2     // Catch: java.lang.Throwable -> L9 java.lang.Exception -> L34
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return r2
        L43:
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L9
            java.lang.String r4 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L9
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L9
            int r4 = r4 + 45
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L9
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return r1
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r4
    }

    public final android.os.IBinder b(java.lang.String r3) throws com.google.android.gms.dynamite.DynamiteModule.a {
            r2 = this;
            android.content.Context r2 = r2.f52856a     // Catch: java.lang.Throwable -> L11
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.Throwable -> L11
            java.lang.Class r2 = r2.loadClass(r3)     // Catch: java.lang.Throwable -> L11
            java.lang.Object r2 = r2.newInstance()     // Catch: java.lang.Throwable -> L11
            android.os.IBinder r2 = (android.os.IBinder) r2     // Catch: java.lang.Throwable -> L11
            return r2
        L11:
            r2 = move-exception
            com.google.android.gms.dynamite.DynamiteModule$a r0 = new com.google.android.gms.dynamite.DynamiteModule$a
            java.lang.String r1 = "Failed to instantiate module class: "
            java.lang.String r3 = r1.concat(r3)
            r0.<init>(r3, r2)
            throw r0
    }
}
