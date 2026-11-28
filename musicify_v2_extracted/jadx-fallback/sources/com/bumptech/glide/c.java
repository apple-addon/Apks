package com.bumptech.glide;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements android.content.ComponentCallbacks2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile com.bumptech.glide.c f52342h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile boolean f52343j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.b f52344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Mc.d f52345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.e f52346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lc.g f52347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Xc.i f52348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Xc.c f52349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f52350g;

    public c(android.content.Context r2, Kc.m r3, Mc.d r4, Lc.b r5, Lc.g r6, Xc.i r7, Xc.c r8, int r9, com.bumptech.glide.d.a r10, F.C1093a r11, java.util.List r12, java.util.List r13, Yc.a r14, com.bumptech.glide.f r15) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f52350g = r0
            r1.f52344a = r5
            r1.f52347d = r6
            r1.f52345b = r4
            r1.f52348e = r7
            r1.f52349f = r8
            com.bumptech.glide.i r5 = new com.bumptech.glide.i
            r5.<init>(r1, r13, r14)
            r4 = r6
            E1.s r6 = new E1.s
            r6.<init>()
            r7 = r10
            r10 = r3
            r3 = r2
            com.bumptech.glide.e r2 = new com.bumptech.glide.e
            r8 = r12
            r12 = r9
            r9 = r8
            r8 = r11
            r11 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1.f52346c = r2
            return
    }

    public static com.bumptech.glide.c a(android.content.Context r3) {
            com.bumptech.glide.c r0 = com.bumptech.glide.c.f52342h
            if (r0 != 0) goto L74
            android.content.Context r0 = r3.getApplicationContext()
            java.lang.Class<com.bumptech.glide.GeneratedAppGlideModuleImpl> r1 = com.bumptech.glide.GeneratedAppGlideModuleImpl.class
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.NoSuchMethodException -> L2c java.lang.IllegalAccessException -> L35 java.lang.InstantiationException -> L3e java.lang.ClassNotFoundException -> L47
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.NoSuchMethodException -> L2c java.lang.IllegalAccessException -> L35 java.lang.InstantiationException -> L3e java.lang.ClassNotFoundException -> L47
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.NoSuchMethodException -> L2c java.lang.IllegalAccessException -> L35 java.lang.InstantiationException -> L3e java.lang.ClassNotFoundException -> L47
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.NoSuchMethodException -> L2c java.lang.IllegalAccessException -> L35 java.lang.InstantiationException -> L3e java.lang.ClassNotFoundException -> L47
            java.lang.Object r0 = r1.newInstance(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.NoSuchMethodException -> L2c java.lang.IllegalAccessException -> L35 java.lang.InstantiationException -> L3e java.lang.ClassNotFoundException -> L47
            com.bumptech.glide.GeneratedAppGlideModule r0 = (com.bumptech.glide.GeneratedAppGlideModule) r0     // Catch: java.lang.reflect.InvocationTargetException -> L23 java.lang.NoSuchMethodException -> L2c java.lang.IllegalAccessException -> L35 java.lang.InstantiationException -> L3e java.lang.ClassNotFoundException -> L47
            goto L4e
        L23:
            r3 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."
            r0.<init>(r1, r3)
            throw r0
        L2c:
            r3 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."
            r0.<init>(r1, r3)
            throw r0
        L35:
            r3 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."
            r0.<init>(r1, r3)
            throw r0
        L3e:
            r3 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation."
            r0.<init>(r1, r3)
            throw r0
        L47:
            java.lang.String r0 = "Glide"
            r1 = 5
            android.util.Log.isLoggable(r0, r1)
            r0 = 0
        L4e:
            java.lang.Class<com.bumptech.glide.c> r1 = com.bumptech.glide.c.class
            monitor-enter(r1)
            com.bumptech.glide.c r2 = com.bumptech.glide.c.f52342h     // Catch: java.lang.Throwable -> L71
            if (r2 != 0) goto L6f
            boolean r2 = com.bumptech.glide.c.f52343j     // Catch: java.lang.Throwable -> L71
            if (r2 != 0) goto L67
            r2 = 1
            com.bumptech.glide.c.f52343j = r2     // Catch: java.lang.Throwable -> L71
            r2 = 0
            c(r3, r0)     // Catch: java.lang.Throwable -> L63
            com.bumptech.glide.c.f52343j = r2     // Catch: java.lang.Throwable -> L71
            goto L6f
        L63:
            r3 = move-exception
            com.bumptech.glide.c.f52343j = r2     // Catch: java.lang.Throwable -> L71
            throw r3     // Catch: java.lang.Throwable -> L71
        L67:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "Glide has been called recursively, this is probably an internal library error!"
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L71
            throw r3     // Catch: java.lang.Throwable -> L71
        L6f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L71
            goto L74
        L71:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L71
            throw r3
        L74:
            com.bumptech.glide.c r3 = com.bumptech.glide.c.f52342h
            return r3
    }

    public static Xc.i b(android.content.Context r1) {
            java.lang.String r0 = "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed)."
            P0.o.h(r1, r0)
            com.bumptech.glide.c r1 = a(r1)
            Xc.i r1 = r1.f52348e
            return r1
    }

    public static void c(android.content.Context r23, com.bumptech.glide.GeneratedAppGlideModule r24) {
            r13 = r24
            r0 = 1
            com.bumptech.glide.d r1 = new com.bumptech.glide.d
            r1.<init>()
            android.content.Context r2 = r23.getApplicationContext()
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            r4 = 2
            r5 = 3
            if (r13 == 0) goto L1b
            boolean r6 = r13.c()
            if (r6 == 0) goto L19
            goto L1b
        L19:
            r12 = r3
            goto L81
        L1b:
            java.lang.String r3 = "ManifestParser"
            android.util.Log.isLoggable(r3, r5)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            android.content.pm.PackageManager r7 = r2.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            java.lang.String r8 = r2.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            r9 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r7 = r7.getApplicationInfo(r8, r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            if (r7 == 0) goto L78
            android.os.Bundle r8 = r7.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            if (r8 != 0) goto L3a
            goto L78
        L3a:
            boolean r8 = android.util.Log.isLoggable(r3, r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            if (r8 == 0) goto L45
            android.os.Bundle r8 = r7.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            java.util.Objects.toString(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
        L45:
            android.os.Bundle r8 = r7.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            java.util.Set r8 = r8.keySet()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            java.util.Iterator r8 = r8.iterator()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
        L4f:
            boolean r9 = r8.hasNext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            if (r9 == 0) goto L74
            java.lang.Object r9 = r8.next()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            java.lang.String r9 = (java.lang.String) r9     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            java.lang.String r10 = "GlideModule"
            android.os.Bundle r11 = r7.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            java.lang.Object r11 = r11.get(r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            boolean r10 = r10.equals(r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            if (r10 == 0) goto L4f
            Yc.b r9 = Yc.d.a(r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            r6.add(r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            android.util.Log.isLoggable(r3, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            goto L4f
        L74:
            android.util.Log.isLoggable(r3, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            goto L80
        L78:
            android.util.Log.isLoggable(r3, r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L7c
            goto L80
        L7c:
            r7 = 6
            android.util.Log.isLoggable(r3, r7)
        L80:
            r12 = r6
        L81:
            java.lang.String r3 = "Glide"
            if (r13 == 0) goto Lbb
            java.util.Set r6 = r13.d()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto Lbb
            java.util.Set r6 = r13.d()
            java.util.Iterator r7 = r12.iterator()
        L97:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lbb
            java.lang.Object r8 = r7.next()
            Yc.b r8 = (Yc.b) r8
            java.lang.Class r9 = r8.getClass()
            boolean r9 = r6.contains(r9)
            if (r9 != 0) goto Lae
            goto L97
        Lae:
            boolean r9 = android.util.Log.isLoggable(r3, r5)
            if (r9 == 0) goto Lb7
            r8.toString()
        Lb7:
            r7.remove()
            goto L97
        Lbb:
            boolean r3 = android.util.Log.isLoggable(r3, r5)
            if (r3 == 0) goto Ld9
            java.util.Iterator r3 = r12.iterator()
        Lc5:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Ld9
            java.lang.Object r5 = r3.next()
            Yc.b r5 = (Yc.b) r5
            java.lang.Class r5 = r5.getClass()
            r5.toString()
            goto Lc5
        Ld9:
            if (r13 == 0) goto Le0
            Xc.i$b r3 = r13.e()
            goto Le1
        Le0:
            r3 = 0
        Le1:
            r1.f52363n = r3
            java.util.Iterator r3 = r12.iterator()
        Le7:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Lf7
            java.lang.Object r5 = r3.next()
            Yc.b r5 = (Yc.b) r5
            r5.getClass()
            goto Le7
        Lf7:
            if (r13 == 0) goto Lfc
            r13.b(r2, r1)
        Lfc:
            Nc.a r3 = r1.f52357g
            r5 = 4
            if (r3 != 0) goto L14a
            Nc.a$a r3 = new Nc.a$a
            r3.<init>()
            int r6 = Nc.a.f13372c
            if (r6 != 0) goto L118
            java.lang.Runtime r6 = java.lang.Runtime.getRuntime()
            int r6 = r6.availableProcessors()
            int r6 = java.lang.Math.min(r5, r6)
            Nc.a.f13372c = r6
        L118:
            int r15 = Nc.a.f13372c
            java.lang.String r6 = "source"
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L142
            java.util.concurrent.ThreadPoolExecutor r14 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r19 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.PriorityBlockingQueue r20 = new java.util.concurrent.PriorityBlockingQueue
            r20.<init>()
            Nc.a$b r7 = new Nc.a$b
            r8 = 0
            r7.<init>(r3, r6, r8)
            r17 = 0
            r16 = r15
            r21 = r7
            r14.<init>(r15, r16, r17, r19, r20, r21)
            Nc.a r3 = new Nc.a
            r3.<init>(r14)
            r1.f52357g = r3
            goto L14a
        L142:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Name must be non-null and non-empty, but given: source"
            r0.<init>(r1)
            throw r0
        L14a:
            Nc.a r3 = r1.f52358h
            if (r3 != 0) goto L185
            int r3 = Nc.a.f13372c
            Nc.a$a r3 = new Nc.a$a
            r3.<init>()
            java.lang.String r6 = "disk-cache"
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L17d
            java.util.concurrent.ThreadPoolExecutor r14 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r19 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.PriorityBlockingQueue r20 = new java.util.concurrent.PriorityBlockingQueue
            r20.<init>()
            Nc.a$b r7 = new Nc.a$b
            r15 = 1
            r7.<init>(r3, r6, r15)
            r17 = 0
            r16 = r15
            r21 = r7
            r14.<init>(r15, r16, r17, r19, r20, r21)
            Nc.a r3 = new Nc.a
            r3.<init>(r14)
            r1.f52358h = r3
            goto L185
        L17d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Name must be non-null and non-empty, but given: disk-cache"
            r0.<init>(r1)
            throw r0
        L185:
            Nc.a r3 = r1.f52364o
            if (r3 != 0) goto L1d6
            int r3 = Nc.a.f13372c
            if (r3 != 0) goto L19b
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            int r3 = r3.availableProcessors()
            int r3 = java.lang.Math.min(r5, r3)
            Nc.a.f13372c = r3
        L19b:
            int r3 = Nc.a.f13372c
            if (r3 < r5) goto L1a1
            r15 = r4
            goto L1a2
        L1a1:
            r15 = r0
        L1a2:
            Nc.a$a r3 = new Nc.a$a
            r3.<init>()
            java.lang.String r4 = "animation"
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 != 0) goto L1ce
            java.util.concurrent.ThreadPoolExecutor r14 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r19 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.PriorityBlockingQueue r20 = new java.util.concurrent.PriorityBlockingQueue
            r20.<init>()
            Nc.a$b r5 = new Nc.a$b
            r5.<init>(r3, r4, r0)
            r17 = 0
            r16 = r15
            r21 = r5
            r14.<init>(r15, r16, r17, r19, r20, r21)
            Nc.a r3 = new Nc.a
            r3.<init>(r14)
            r1.f52364o = r3
            goto L1d6
        L1ce:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Name must be non-null and non-empty, but given: animation"
            r0.<init>(r1)
            throw r0
        L1d6:
            Mc.e r3 = r1.f52360j
            if (r3 != 0) goto L1e6
            Mc.e$a r3 = new Mc.e$a
            r3.<init>(r2)
            Mc.e r4 = new Mc.e
            r4.<init>(r3)
            r1.f52360j = r4
        L1e6:
            Xc.c r3 = r1.f52361k
            if (r3 != 0) goto L1f1
            Xc.c r3 = new Xc.c
            r3.<init>()
            r1.f52361k = r3
        L1f1:
            Lc.b r3 = r1.f52354d
            if (r3 != 0) goto L20b
            Mc.e r3 = r1.f52360j
            int r3 = r3.f12426a
            if (r3 <= 0) goto L204
            Lc.h r4 = new Lc.h
            long r5 = (long) r3
            r4.<init>(r5)
            r1.f52354d = r4
            goto L20b
        L204:
            Lc.c r3 = new Lc.c
            r3.<init>()
            r1.f52354d = r3
        L20b:
            Lc.g r3 = r1.f52355e
            if (r3 != 0) goto L21a
            Lc.g r3 = new Lc.g
            Mc.e r4 = r1.f52360j
            int r4 = r4.f12428c
            r3.<init>(r4)
            r1.f52355e = r3
        L21a:
            Mc.d r3 = r1.f52356f
            if (r3 != 0) goto L22a
            Mc.d r3 = new Mc.d
            Mc.e r4 = r1.f52360j
            int r4 = r4.f12427b
            long r4 = (long) r4
            r3.<init>(r4)
            r1.f52356f = r3
        L22a:
            D5.j r3 = r1.f52359i
            if (r3 != 0) goto L23a
            D5.j r3 = new D5.j
            Ei.C r4 = new Ei.C
            r4.<init>(r2, r0)
            r3.<init>(r4)
            r1.f52359i = r3
        L23a:
            Kc.m r0 = r1.f52353c
            if (r0 != 0) goto L253
            Kc.m r3 = new Kc.m
            Mc.d r4 = r1.f52356f
            D5.j r5 = r1.f52359i
            Nc.a r6 = r1.f52358h
            Nc.a r7 = r1.f52357g
            Nc.a r8 = Nc.a.a()
            Nc.a r9 = r1.f52364o
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r1.f52353c = r3
        L253:
            java.util.List<ad.g<java.lang.Object>> r0 = r1.f52365p
            if (r0 != 0) goto L25c
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.f52365p = r0
            goto L262
        L25c:
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
            r1.f52365p = r0
        L262:
            com.bumptech.glide.f$a r0 = r1.f52352b
            r0.getClass()
            com.bumptech.glide.f r14 = new com.bumptech.glide.f
            r14.<init>(r0)
            Xc.i r6 = new Xc.i
            Xc.i$b r0 = r1.f52363n
            r6.<init>(r0)
            com.bumptech.glide.c r0 = new com.bumptech.glide.c
            r3 = r2
            Kc.m r2 = r1.f52353c
            r4 = r3
            Mc.d r3 = r1.f52356f
            r5 = r4
            Lc.b r4 = r1.f52354d
            r7 = r5
            Lc.g r5 = r1.f52355e
            r8 = r7
            Xc.c r7 = r1.f52361k
            com.bumptech.glide.d$a r9 = r1.f52362m
            F.a r10 = r1.f52351a
            java.util.List<ad.g<java.lang.Object>> r11 = r1.f52365p
            int r1 = r1.l
            r22 = r8
            r8 = r1
            r1 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r1.registerComponentCallbacks(r0)
            com.bumptech.glide.c.f52342h = r0
            return
    }

    public static com.bumptech.glide.l d(android.content.Context r1) {
            Xc.i r0 = b(r1)
            com.bumptech.glide.l r1 = r0.c(r1)
            return r1
    }

    public static com.bumptech.glide.l e(android.view.View r13) {
            android.content.Context r0 = r13.getContext()
            Xc.i r0 = b(r0)
            r0.getClass()
            char[] r1 = p103ed.l.f57242a
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r3 = 0
            r4 = 1
            if (r1 != r2) goto L1b
            r1 = r4
            goto L1c
        L1b:
            r1 = r3
        L1c:
            if (r1 != 0) goto L2b
            android.content.Context r13 = r13.getContext()
            android.content.Context r13 = r13.getApplicationContext()
            com.bumptech.glide.l r13 = r0.c(r13)
            return r13
        L2b:
            android.content.Context r1 = r13.getContext()
            java.lang.String r2 = "Unable to obtain a request manager for a view without a Context"
            P0.o.h(r1, r2)
            android.content.Context r1 = r13.getContext()
            android.app.Activity r1 = Xc.i.a(r1)
            if (r1 != 0) goto L4b
            android.content.Context r13 = r13.getContext()
            android.content.Context r13 = r13.getApplicationContext()
            com.bumptech.glide.l r13 = r0.c(r13)
            return r13
        L4b:
            boolean r2 = r1 instanceof androidx.fragment.app.ActivityC2871t
            if (r2 == 0) goto Le5
            androidx.fragment.app.t r1 = (androidx.fragment.app.ActivityC2871t) r1
            F.a<android.view.View, androidx.fragment.app.o> r2 = r0.f26300c
            r2.clear()
            androidx.fragment.app.H r5 = r1.M()
            androidx.fragment.app.Q r5 = r5.f30883c
            java.util.List r5 = r5.f()
            java.util.List r5 = (java.util.List) r5
            Xc.i.b(r5, r2)
            r5 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r5 = r1.findViewById(r5)
            r6 = 0
        L6d:
            boolean r7 = r13.equals(r5)
            if (r7 != 0) goto L8b
            java.lang.Object r6 = r2.get(r13)
            androidx.fragment.app.o r6 = (androidx.fragment.app.ComponentCallbacksC2867o) r6
            if (r6 == 0) goto L7c
            goto L8b
        L7c:
            android.view.ViewParent r7 = r13.getParent()
            boolean r7 = r7 instanceof android.view.View
            if (r7 == 0) goto L8b
            android.view.ViewParent r13 = r13.getParent()
            android.view.View r13 = (android.view.View) r13
            goto L6d
        L8b:
            r2.clear()
            if (r6 == 0) goto Le0
            android.content.Context r13 = r6.getContext()
            java.lang.String r1 = "You cannot start a load on a fragment before it is attached or after it is destroyed"
            P0.o.h(r13, r1)
            android.os.Looper r13 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r13 != r1) goto La4
            r3 = r4
        La4:
            if (r3 != 0) goto Lb3
            android.content.Context r13 = r6.getContext()
            android.content.Context r13 = r13.getApplicationContext()
            com.bumptech.glide.l r13 = r0.c(r13)
            return r13
        Lb3:
            androidx.fragment.app.t r13 = r6.getActivity()
            if (r13 == 0) goto Lc1
            r6.getActivity()
            com.apple.android.music.library3.W r13 = r0.f26301d
            r13.getClass()
        Lc1:
            androidx.fragment.app.G r11 = r6.getChildFragmentManager()
            android.content.Context r8 = r6.getContext()
            android.content.Context r13 = r8.getApplicationContext()
            com.bumptech.glide.c r9 = a(r13)
            androidx.lifecycle.u r10 = r6.getLifecycle()
            boolean r12 = r6.isVisible()
            Xc.g r7 = r0.f26302e
            com.bumptech.glide.l r13 = r7.a(r8, r9, r10, r11, r12)
            return r13
        Le0:
            com.bumptech.glide.l r13 = r0.d(r1)
            return r13
        Le5:
            android.content.Context r13 = r13.getContext()
            android.content.Context r13 = r13.getApplicationContext()
            com.bumptech.glide.l r13 = r0.c(r13)
            return r13
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            return
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
            r3 = this;
            p103ed.l.a()
            r0 = 0
            Mc.d r2 = r3.f52345b
            r2.e(r0)
            Lc.b r0 = r3.f52344a
            r0.d()
            Lc.g r3 = r3.f52347d
            r3.a()
            return
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r9) {
            r8 = this;
            p103ed.l.a()
            java.util.ArrayList r0 = r8.f52350g
            monitor-enter(r0)
            java.util.ArrayList r1 = r8.f52350g     // Catch: java.lang.Throwable -> L1c
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1c
        Lc:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L1c
            if (r2 == 0) goto L1e
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L1c
            com.bumptech.glide.l r2 = (com.bumptech.glide.l) r2     // Catch: java.lang.Throwable -> L1c
            r2.getClass()     // Catch: java.lang.Throwable -> L1c
            goto Lc
        L1c:
            r8 = move-exception
            goto L62
        L1e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            Mc.d r1 = r8.f52345b
            r1.getClass()
            r0 = 15
            r2 = 20
            r3 = 40
            if (r9 < r3) goto L32
            r4 = 0
            r1.e(r4)
            goto L40
        L32:
            if (r9 >= r2) goto L36
            if (r9 != r0) goto L40
        L36:
            monitor-enter(r1)
            long r4 = r1.f57234b     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r1)
            r6 = 2
            long r4 = r4 / r6
            r1.e(r4)
        L40:
            Lc.b r1 = r8.f52344a
            r1.a(r9)
            Lc.g r8 = r8.f52347d
            monitor-enter(r8)
            if (r9 < r3) goto L50
            r8.a()     // Catch: java.lang.Throwable -> L4e
            goto L5b
        L4e:
            r9 = move-exception
            goto L5d
        L50:
            if (r9 >= r2) goto L54
            if (r9 != r0) goto L5b
        L54:
            int r9 = r8.f11670e     // Catch: java.lang.Throwable -> L4e
            int r9 = r9 / 2
            r8.c(r9)     // Catch: java.lang.Throwable -> L4e
        L5b:
            monitor-exit(r8)
            return
        L5d:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L4e
            throw r9
        L5f:
            r8 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5f
            throw r8
        L62:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r8
    }
}
