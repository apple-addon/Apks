package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T<T> implements K2.l0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f9958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K2.d0<T> f9959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K2.Y f9960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K2.O f9961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f9962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Zj.c f9963f;

    public T(java.io.File r2, K2.d0 r3, K2.Y r4, K2.O r5) {
            r1 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "coordinator"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f9958a = r2
            r1.f9959b = r3
            r1.f9960c = r4
            r1.f9961d = r5
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r3 = 0
            r2.<init>(r3)
            r1.f9962e = r2
            Zj.c r2 = Zj.d.a()
            r1.f9963f = r2
            return
    }

    @Override // K2.l0
    public final java.lang.Object a(K2.J r12, p150gi.c r13) {
            r11 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = "Unable to rename "
            boolean r3 = r13 instanceof K2.S
            if (r3 == 0) goto L17
            r3 = r13
            K2.S r3 = (K2.S) r3
            int r4 = r3.f9957g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.f9957g = r4
            goto L1c
        L17:
            K2.S r3 = new K2.S
            r3.<init>(r11, r13)
        L1c:
            java.lang.Object r13 = r3.f9955e
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f9957g
            r6 = 2
            r7 = 0
            if (r5 == 0) goto L56
            if (r5 == r1) goto L46
            if (r5 != r6) goto L3e
            K2.V r11 = r3.f9954d
            java.lang.Object r12 = r3.f9953c
            java.io.File r12 = (java.io.File) r12
            java.lang.Object r4 = r3.f9952b
            Zj.a r4 = (Zj.a) r4
            K2.T r3 = r3.f9951a
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L3b
            goto Ld1
        L3b:
            r13 = move-exception
            goto L130
        L3e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L46:
            java.lang.Object r11 = r3.f9953c
            Zj.a r11 = (Zj.a) r11
            java.lang.Object r12 = r3.f9952b
            oi.p r12 = (p308oi.p) r12
            K2.T r5 = r3.f9951a
            p020ai.r.b(r13)
            r13 = r11
            r11 = r5
            goto L94
        L56:
            p020ai.r.b(r13)
            java.util.concurrent.atomic.AtomicBoolean r13 = r11.f9962e
            boolean r13 = r13.get()
            if (r13 != 0) goto L14a
            java.io.File r13 = r11.f9958a
            java.io.File r5 = r13.getCanonicalFile()
            java.io.File r5 = r5.getParentFile()
            if (r5 == 0) goto L83
            r5.mkdirs()
            boolean r5 = r5.isDirectory()
            if (r5 == 0) goto L77
            goto L83
        L77:
            java.io.IOException r11 = new java.io.IOException
            java.lang.String r12 = "Unable to create parent directories of "
            java.lang.String r12 = J3.G.b(r13, r12)
            r11.<init>(r12)
            throw r11
        L83:
            r3.f9951a = r11
            r3.f9952b = r12
            Zj.c r13 = r11.f9963f
            r3.f9953c = r13
            r3.f9957g = r1
            java.lang.Object r5 = r13.a(r3)
            if (r5 != r4) goto L94
            goto Lcc
        L94:
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> L139
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L139
            r8.<init>()     // Catch: java.lang.Throwable -> L139
            java.io.File r9 = r11.f9958a     // Catch: java.lang.Throwable -> L139
            java.lang.String r9 = r9.getAbsolutePath()     // Catch: java.lang.Throwable -> L139
            r8.append(r9)     // Catch: java.lang.Throwable -> L139
            java.lang.String r9 = ".tmp"
            r8.append(r9)     // Catch: java.lang.Throwable -> L139
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L139
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L139
            K2.V r8 = new K2.V     // Catch: java.lang.Throwable -> L139 java.io.IOException -> L13b
            K2.d0<T> r9 = r11.f9959b     // Catch: java.lang.Throwable -> L139 java.io.IOException -> L13b
            java.lang.String r10 = "serializer"
            kotlin.jvm.internal.l.g(r9, r10)     // Catch: java.lang.Throwable -> L139 java.io.IOException -> L13b
            r8.<init>(r5, r9)     // Catch: java.lang.Throwable -> L139 java.io.IOException -> L13b
            r3.f9951a = r11     // Catch: java.lang.Throwable -> L12b
            r3.f9952b = r13     // Catch: java.lang.Throwable -> L12b
            r3.f9953c = r5     // Catch: java.lang.Throwable -> L12b
            r3.f9954d = r8     // Catch: java.lang.Throwable -> L12b
            r3.f9957g = r6     // Catch: java.lang.Throwable -> L12b
            java.lang.Object r12 = r12.invoke(r8, r3)     // Catch: java.lang.Throwable -> L12b
            if (r12 != r4) goto Lcd
        Lcc:
            return r4
        Lcd:
            r3 = r11
            r4 = r13
            r12 = r5
            r11 = r8
        Ld1:
            kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3b
            r11.close()     // Catch: java.lang.Throwable -> Ld8
            r11 = r7
            goto Ld9
        Ld8:
            r11 = move-exception
        Ld9:
            if (r11 != 0) goto L12a
            boolean r11 = r12.exists()     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            if (r11 == 0) goto L122
            java.io.File r11 = r3.f9958a     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            java.nio.file.Path r13 = r12.toPath()     // Catch: java.io.IOException -> Lf8 java.lang.Throwable -> L11c
            java.nio.file.Path r11 = r11.toPath()     // Catch: java.io.IOException -> Lf8 java.lang.Throwable -> L11c
            java.nio.file.CopyOption[] r5 = new java.nio.file.CopyOption[r1]     // Catch: java.io.IOException -> Lf8 java.lang.Throwable -> L11c
            java.nio.file.StandardCopyOption r6 = java.nio.file.StandardCopyOption.REPLACE_EXISTING     // Catch: java.io.IOException -> Lf8 java.lang.Throwable -> L11c
            r5[r0] = r6     // Catch: java.io.IOException -> Lf8 java.lang.Throwable -> L11c
            java.nio.file.Files.move(r13, r11, r5)     // Catch: java.io.IOException -> Lf8 java.lang.Throwable -> L11c
            r0 = r1
            goto Lf8
        Lf6:
            r13 = r4
            goto L146
        Lf8:
            if (r0 == 0) goto Lfb
            goto L122
        Lfb:
            java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            r13.<init>(r2)     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            r13.append(r12)     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            java.lang.String r0 = " to "
            r13.append(r0)     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            java.io.File r0 = r3.f9958a     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            r13.append(r0)     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            java.lang.String r0 = ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file."
            r13.append(r0)     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            java.lang.String r13 = r13.toString()     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            r11.<init>(r13)     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
            throw r11     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
        L11c:
            r11 = move-exception
            goto Lf6
        L11e:
            r11 = move-exception
            r5 = r12
            r13 = r4
            goto L13c
        L122:
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L11c
            r4.b(r7)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L12a:
            throw r11     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
        L12b:
            r11 = move-exception
            r4 = r13
            r12 = r5
            r13 = r11
            r11 = r8
        L130:
            r11.close()     // Catch: java.lang.Throwable -> L134
            goto L138
        L134:
            r11 = move-exception
            L0.a.g(r13, r11)     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
        L138:
            throw r13     // Catch: java.lang.Throwable -> L11c java.io.IOException -> L11e
        L139:
            r11 = move-exception
            goto L146
        L13b:
            r11 = move-exception
        L13c:
            boolean r12 = r5.exists()     // Catch: java.lang.Throwable -> L139
            if (r12 == 0) goto L145
            r5.delete()     // Catch: java.lang.Throwable -> L139
        L145:
            throw r11     // Catch: java.lang.Throwable -> L139
        L146:
            r13.b(r7)
            throw r11
        L14a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "StorageConnection has already been disposed."
            r11.<init>(r12)
            throw r11
    }

    @Override // K2.l0
    public final java.lang.Object b(K2.m0 r9, p150gi.c r10) {
            r8 = this;
            boolean r0 = r10 instanceof K2.Q
            if (r0 == 0) goto L13
            r0 = r10
            K2.Q r0 = (K2.Q) r0
            int r1 = r0.f9950f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9950f = r1
            goto L18
        L13:
            K2.Q r0 = new K2.Q
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f9948d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9950f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L34
            boolean r8 = r0.f9947c
            K2.M r9 = r0.f9946b
            K2.T r0 = r0.f9945a
            p020ai.r.b(r10)     // Catch: java.lang.Throwable -> L2e
            goto L6d
        L2e:
            r10 = move-exception
            r7 = r10
            r10 = r8
            r8 = r0
            r0 = r7
            goto L85
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            p020ai.r.b(r10)
            java.util.concurrent.atomic.AtomicBoolean r10 = r8.f9962e
            boolean r10 = r10.get()
            if (r10 != 0) goto L97
            Zj.c r10 = r8.f9963f
            boolean r10 = r10.f()
            K2.M r2 = new K2.M     // Catch: java.lang.Throwable -> L8e
            java.io.File r5 = r8.f9958a     // Catch: java.lang.Throwable -> L8e
            K2.d0<T> r6 = r8.f9959b     // Catch: java.lang.Throwable -> L8e
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L8e
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L82
            r0.f9945a = r8     // Catch: java.lang.Throwable -> L82
            r0.f9946b = r2     // Catch: java.lang.Throwable -> L82
            r0.f9947c = r10     // Catch: java.lang.Throwable -> L82
            r0.f9950f = r4     // Catch: java.lang.Throwable -> L82
            java.lang.Object r9 = r9.invoke(r2, r5, r0)     // Catch: java.lang.Throwable -> L82
            if (r9 != r1) goto L69
            return r1
        L69:
            r0 = r8
            r8 = r10
            r10 = r9
            r9 = r2
        L6d:
            r9.close()     // Catch: java.lang.Throwable -> L72
            r9 = r3
            goto L73
        L72:
            r9 = move-exception
        L73:
            if (r9 != 0) goto L7d
            if (r8 == 0) goto L7c
            Zj.c r8 = r0.f9963f
            r8.b(r3)
        L7c:
            return r10
        L7d:
            throw r9     // Catch: java.lang.Throwable -> L7e
        L7e:
            r9 = move-exception
            r10 = r8
            r8 = r0
            goto L8f
        L82:
            r9 = move-exception
            r0 = r9
            r9 = r2
        L85:
            r9.close()     // Catch: java.lang.Throwable -> L89
            goto L8d
        L89:
            r9 = move-exception
            L0.a.g(r0, r9)     // Catch: java.lang.Throwable -> L8e
        L8d:
            throw r0     // Catch: java.lang.Throwable -> L8e
        L8e:
            r9 = move-exception
        L8f:
            if (r10 == 0) goto L96
            Zj.c r8 = r8.f9963f
            r8.b(r3)
        L96:
            throw r9
        L97:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "StorageConnection has already been disposed."
            r8.<init>(r9)
            throw r8
    }

    @Override // K2.InterfaceC1573a
    public final void close() {
            r2 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.f9962e
            r1 = 1
            r0.set(r1)
            K2.O r2 = r2.f9961d
            r2.invoke()
            return
    }

    @Override // K2.l0
    public final K2.Y e() {
            r0 = this;
            K2.Y r0 = r0.f9960c
            return r0
    }
}
