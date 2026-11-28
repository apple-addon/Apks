package Id;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@javax.inject.Singleton
public final class k implements Id.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Id.k.a f7607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Id.i f7608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f7609c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f7610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.Map<java.lang.String, java.lang.String> f7611b;

        public a(android.content.Context r2) {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.f7611b = r0
                r1.f7610a = r2
                return
        }

        public final Id.d a(java.lang.String r14) {
                r13 = this;
                java.lang.String r0 = "."
                java.lang.String r1 = "Could not instantiate "
                java.util.Map<java.lang.String, java.lang.String> r2 = r13.f7611b
                r3 = 0
                r4 = 0
                if (r2 != 0) goto L7d
                android.content.Context r2 = r13.f7610a
                android.content.pm.PackageManager r5 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L12
                if (r5 != 0) goto L14
            L12:
                r2 = r4
                goto L26
            L14:
                android.content.ComponentName r6 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L12
                java.lang.Class<com.google.android.datatransport.runtime.backends.TransportBackendDiscovery> r7 = com.google.android.datatransport.runtime.backends.TransportBackendDiscovery.class
                r6.<init>(r2, r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L12
                r2 = 128(0x80, float:1.8E-43)
                android.content.pm.ServiceInfo r2 = r5.getServiceInfo(r6, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L12
                if (r2 != 0) goto L24
                goto L12
            L24:
                android.os.Bundle r2 = r2.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L12
            L26:
                if (r2 != 0) goto L2b
                java.util.Map r2 = java.util.Collections.EMPTY_MAP
                goto L7b
            L2b:
                java.util.HashMap r5 = new java.util.HashMap
                r5.<init>()
                java.util.Set r6 = r2.keySet()
                java.util.Iterator r6 = r6.iterator()
            L38:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto L7a
                java.lang.Object r7 = r6.next()
                java.lang.String r7 = (java.lang.String) r7
                java.lang.Object r8 = r2.get(r7)
                boolean r9 = r8 instanceof java.lang.String
                if (r9 == 0) goto L38
                java.lang.String r9 = "backend:"
                boolean r9 = r7.startsWith(r9)
                if (r9 == 0) goto L38
                java.lang.String r8 = (java.lang.String) r8
                java.lang.String r9 = ","
                r10 = -1
                java.lang.String[] r8 = r8.split(r9, r10)
                int r9 = r8.length
                r10 = r3
            L5f:
                if (r10 >= r9) goto L38
                r11 = r8[r10]
                java.lang.String r11 = r11.trim()
                boolean r12 = r11.isEmpty()
                if (r12 == 0) goto L6e
                goto L77
            L6e:
                r12 = 8
                java.lang.String r12 = r7.substring(r12)
                r5.put(r11, r12)
            L77:
                int r10 = r10 + 1
                goto L5f
            L7a:
                r2 = r5
            L7b:
                r13.f7611b = r2
            L7d:
                java.util.Map<java.lang.String, java.lang.String> r13 = r13.f7611b
                java.lang.Object r13 = r13.get(r14)
                java.lang.String r13 = (java.lang.String) r13
                if (r13 != 0) goto L88
                return r4
            L88:
                java.lang.Class r14 = java.lang.Class.forName(r13)     // Catch: java.lang.reflect.InvocationTargetException -> La1 java.lang.NoSuchMethodException -> La5 java.lang.InstantiationException -> La9 java.lang.IllegalAccessException -> Lb5 java.lang.ClassNotFoundException -> Lc1
                java.lang.Class<Id.d> r2 = Id.d.class
                java.lang.Class r14 = r14.asSubclass(r2)     // Catch: java.lang.reflect.InvocationTargetException -> La1 java.lang.NoSuchMethodException -> La5 java.lang.InstantiationException -> La9 java.lang.IllegalAccessException -> Lb5 java.lang.ClassNotFoundException -> Lc1
                java.lang.Class[] r2 = new java.lang.Class[r3]     // Catch: java.lang.reflect.InvocationTargetException -> La1 java.lang.NoSuchMethodException -> La5 java.lang.InstantiationException -> La9 java.lang.IllegalAccessException -> Lb5 java.lang.ClassNotFoundException -> Lc1
                java.lang.reflect.Constructor r14 = r14.getDeclaredConstructor(r2)     // Catch: java.lang.reflect.InvocationTargetException -> La1 java.lang.NoSuchMethodException -> La5 java.lang.InstantiationException -> La9 java.lang.IllegalAccessException -> Lb5 java.lang.ClassNotFoundException -> Lc1
                java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch: java.lang.reflect.InvocationTargetException -> La1 java.lang.NoSuchMethodException -> La5 java.lang.InstantiationException -> La9 java.lang.IllegalAccessException -> Lb5 java.lang.ClassNotFoundException -> Lc1
                java.lang.Object r14 = r14.newInstance(r2)     // Catch: java.lang.reflect.InvocationTargetException -> La1 java.lang.NoSuchMethodException -> La5 java.lang.InstantiationException -> La9 java.lang.IllegalAccessException -> Lb5 java.lang.ClassNotFoundException -> Lc1
                Id.d r14 = (Id.d) r14     // Catch: java.lang.reflect.InvocationTargetException -> La1 java.lang.NoSuchMethodException -> La5 java.lang.InstantiationException -> La9 java.lang.IllegalAccessException -> Lb5 java.lang.ClassNotFoundException -> Lc1
                return r14
            La1:
                r1.concat(r13)
                goto Ld0
            La5:
                r1.concat(r13)
                goto Ld0
            La9:
                java.lang.StringBuilder r14 = new java.lang.StringBuilder
                r14.<init>(r1)
                r14.append(r13)
                r14.append(r0)
                goto Ld0
            Lb5:
                java.lang.StringBuilder r14 = new java.lang.StringBuilder
                r14.<init>(r1)
                r14.append(r13)
                r14.append(r0)
                goto Ld0
            Lc1:
                java.lang.StringBuilder r14 = new java.lang.StringBuilder
                java.lang.String r0 = "Class "
                r14.<init>(r0)
                r14.append(r13)
                java.lang.String r13 = " is not found."
                r14.append(r13)
            Ld0:
                return r4
        }
    }

    @javax.inject.Inject
    public k(android.content.Context r2, Id.i r3) {
            r1 = this;
            Id.k$a r0 = new Id.k$a
            r0.<init>(r2)
            r1.<init>()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r1.f7609c = r2
            r1.f7607a = r0
            r1.f7608b = r3
            return
    }

    @Override // Id.e
    public final synchronized Id.m v(java.lang.String r6) {
            r5 = this;
            monitor-enter(r5)
            java.util.HashMap r0 = r5.f7609c     // Catch: java.lang.Throwable -> L13
            boolean r0 = r0.containsKey(r6)     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            java.util.HashMap r0 = r5.f7609c     // Catch: java.lang.Throwable -> L13
            java.lang.Object r6 = r0.get(r6)     // Catch: java.lang.Throwable -> L13
            Id.m r6 = (Id.m) r6     // Catch: java.lang.Throwable -> L13
            monitor-exit(r5)
            return r6
        L13:
            r6 = move-exception
            goto L38
        L15:
            Id.k$a r0 = r5.f7607a     // Catch: java.lang.Throwable -> L13
            Id.d r0 = r0.a(r6)     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L20
            monitor-exit(r5)
            r5 = 0
            return r5
        L20:
            Id.i r1 = r5.f7608b     // Catch: java.lang.Throwable -> L13
            Id.c r2 = new Id.c     // Catch: java.lang.Throwable -> L13
            android.content.Context r3 = r1.f7603a     // Catch: java.lang.Throwable -> L13
            Qd.a r4 = r1.f7604b     // Catch: java.lang.Throwable -> L13
            Qd.a r1 = r1.f7605c     // Catch: java.lang.Throwable -> L13
            r2.<init>(r3, r4, r1, r6)     // Catch: java.lang.Throwable -> L13
            Id.m r0 = r0.create(r2)     // Catch: java.lang.Throwable -> L13
            java.util.HashMap r1 = r5.f7609c     // Catch: java.lang.Throwable -> L13
            r1.put(r6, r0)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r5)
            return r0
        L38:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L13
            throw r6
    }
}
