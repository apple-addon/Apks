package p398t8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements p398t8.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t8.e.a f76164b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static p398t8.e f76165c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, p398t8.d> f76166a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final synchronized p398t8.e a() {
                r1 = this;
                monitor-enter(r1)
                t8.e r0 = p398t8.e.f76165c     // Catch: java.lang.Throwable -> Ld
                if (r0 != 0) goto Lf
                t8.e r0 = new t8.e     // Catch: java.lang.Throwable -> Ld
                r0.<init>()     // Catch: java.lang.Throwable -> Ld
                p398t8.e.f76165c = r0     // Catch: java.lang.Throwable -> Ld
                goto Lf
            Ld:
                r0 = move-exception
                goto L16
            Lf:
                t8.e r0 = p398t8.e.f76165c     // Catch: java.lang.Throwable -> Ld
                kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> Ld
                monitor-exit(r1)
                return r0
            L16:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76167a = null;

        static {
                t8.d[] r0 = p398t8.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                t8.d r1 = p398t8.d.START     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                t8.d r1 = p398t8.d.COMPLETE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                t8.d r1 = p398t8.d.IDLE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                t8.d r1 = p398t8.d.REQUEST_RECEIVED     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                t8.d r1 = p398t8.d.CANCEL     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                t8.d r1 = p398t8.d.ERROR     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                t8.e.b.f76167a = r0
                return
        }
    }

    static {
            t8.e$a r0 = new t8.e$a
            r0.<init>()
            p398t8.e.f76164b = r0
            return
    }

    public e() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f76166a = r0
            return
    }

    public static final synchronized p398t8.e a() {
            java.lang.Class<t8.e> r0 = p398t8.e.class
            monitor-enter(r0)
            t8.e$a r1 = p398t8.e.f76164b     // Catch: java.lang.Throwable -> Lb
            t8.e r1 = r1.a()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)
            return r1
        Lb:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }

    public final boolean b(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.HashMap<java.lang.String, t8.d> r1 = r1.f76166a
            java.lang.Object r1 = r1.get(r2)
            t8.d r1 = (p398t8.d) r1
            if (r1 == 0) goto L15
            t8.d r2 = p398t8.d.IDLE
            if (r1 != r2) goto L15
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final boolean c(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.HashMap<java.lang.String, t8.d> r1 = r1.f76166a
            java.lang.Object r1 = r1.get(r2)
            t8.d r1 = (p398t8.d) r1
            if (r1 == 0) goto L15
            t8.d r2 = p398t8.d.COMPLETE
            if (r1 != r2) goto L15
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final void d(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.HashMap<java.lang.String, t8.d> r2 = r2.f76166a
            java.lang.Object r0 = r2.get(r3)
            t8.d r0 = (p398t8.d) r0
            t8.d r1 = p398t8.d.COMPLETE
            if (r0 != r1) goto L14
            r2.remove(r3)
        L14:
            return
    }

    public final void e() {
            r5 = this;
            java.util.HashMap<java.lang.String, t8.d> r5 = r5.f76166a
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r1 = r5.entrySet()
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2f
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            t8.d r4 = p398t8.d.IDLE
            if (r3 != r4) goto Lf
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            r0.put(r3, r2)
            goto Lf
        L2f:
            java.util.Set r5 = r5.keySet()
            java.util.Set r0 = r0.keySet()
            java.util.Collection r0 = (java.util.Collection) r0
            r5.removeAll(r0)
            return
    }

    @Override // p398t8.c
    public final java.lang.String getIdForDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float r1) {
            r0 = this;
            return
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b r4, p398t8.d r5) {
            r3 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.l.g(r5, r0)
            t8.d r0 = p398t8.d.SERVICE_CANCEL_ALL
            java.util.HashMap<java.lang.String, t8.d> r3 = r3.f76166a
            if (r5 == r0) goto L38
            t8.d r0 = p398t8.d.SERVICE_COMPLETE_ALL
            if (r5 == r0) goto L38
            t8.d r0 = p398t8.d.SERVICE_OUT_OF_STORAGE
            if (r5 != r0) goto L14
            goto L38
        L14:
            if (r4 == 0) goto L37
            r4.getId()
            r5.toString()
            int[] r0 = t8.e.b.f76167a
            int r1 = r5.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L30;
                case 2: goto L28;
                case 3: goto L28;
                case 4: goto L28;
                case 5: goto L28;
                case 6: goto L28;
                default: goto L27;
            }
        L27:
            return
        L28:
            java.lang.String r4 = r4.getId()
            r3.put(r4, r5)
            return
        L30:
            java.lang.String r4 = r4.getId()
            r3.remove(r4)
        L37:
            return
        L38:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r5 = r3.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L45:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            t8.d r2 = p398t8.d.REQUEST_RECEIVED
            if (r1 == r2) goto L69
            java.lang.Object r1 = r0.getValue()
            t8.d r2 = p398t8.d.IDLE
            if (r1 == r2) goto L69
            java.lang.Object r1 = r0.getValue()
            t8.d r2 = p398t8.d.START
            if (r1 != r2) goto L45
        L69:
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r4.put(r1, r0)
            goto L45
        L75:
            r4.size()
            java.util.Set r3 = r3.keySet()
            java.util.Set r4 = r4.keySet()
            java.util.Collection r4 = (java.util.Collection) r4
            r3.removeAll(r4)
            return
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }
}
