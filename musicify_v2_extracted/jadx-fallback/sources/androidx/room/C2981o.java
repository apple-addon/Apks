package androidx.room;

/* JADX INFO: renamed from: androidx.room.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2981o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f33775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.room.C2976j f33776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f33777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nj.G f33778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f33779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33780f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.room.InterfaceC2974h f33781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Qj.o0 f33782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.room.C2981o.b f33783i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.room.C2981o.a f33784j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.room.C2981o.c f33785k;

    /* JADX INFO: renamed from: androidx.room.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.InterfaceC2973g.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.room.C2981o f33786f;

        /* JADX INFO: renamed from: androidx.room.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1", f = "MultiInstanceInvalidationClient.android.kt", l = {87}, m = "invokeSuspend")
        public static final class C0404a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.util.Set f33787a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f33788b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ java.lang.String[] f33789c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ androidx.room.C2981o f33790d;

            public C0404a(java.lang.String[] r1, androidx.room.C2981o r2, kotlin.coroutines.Continuation<? super androidx.room.C2981o.a.C0404a> r3) {
                    r0 = this;
                    r0.f33789c = r1
                    r0.f33790d = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    androidx.room.o$a$a r2 = new androidx.room.o$a$a
                    java.lang.String[] r0 = r1.f33789c
                    androidx.room.o r1 = r1.f33790d
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    androidx.room.o$a$a r0 = (androidx.room.C2981o.a.C0404a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                    r11 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r11.f33788b
                    r2 = 1
                    androidx.room.o r3 = r11.f33790d
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.util.Set r11 = r11.f33787a
                    java.util.Set r11 = (java.util.Set) r11
                    p020ai.r.b(r12)
                    goto L3f
                L13:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L1b:
                    p020ai.r.b(r12)
                    java.lang.String[] r12 = r11.f33789c
                    int r1 = r12.length
                    java.lang.Object[] r12 = java.util.Arrays.copyOf(r12, r1)
                    java.lang.String r1 = "elements"
                    kotlin.jvm.internal.l.g(r12, r1)
                    java.util.Set r12 = p042bi.n.q0(r12)
                    Qj.o0 r1 = r3.f33782h
                    r4 = r12
                    java.util.Set r4 = (java.util.Set) r4
                    r11.f33787a = r4
                    r11.f33788b = r2
                    java.lang.Object r11 = r1.emit(r12, r11)
                    if (r11 != r0) goto L3e
                    return r0
                L3e:
                    r11 = r12
                L3f:
                    androidx.room.j r12 = r3.f33776b
                    java.lang.String r0 = "tables"
                    kotlin.jvm.internal.l.g(r11, r0)
                    java.util.concurrent.locks.ReentrantLock r0 = r12.f33755e
                    r0.lock()
                    java.util.LinkedHashMap r12 = r12.f33754d     // Catch: java.lang.Throwable -> Led
                    java.util.Collection r12 = r12.values()     // Catch: java.lang.Throwable -> Led
                    java.lang.Iterable r12 = (java.lang.Iterable) r12     // Catch: java.lang.Throwable -> Led
                    java.util.List r12 = p042bi.v.M0(r12)     // Catch: java.lang.Throwable -> Led
                    r0.unlock()
                    java.lang.Iterable r12 = (java.lang.Iterable) r12
                    java.util.Iterator r12 = r12.iterator()
                L60:
                    boolean r0 = r12.hasNext()
                    if (r0 == 0) goto Lea
                    java.lang.Object r0 = r12.next()
                    androidx.room.r r0 = (androidx.room.r) r0
                    androidx.room.j$a r1 = r0.f33800a
                    r1.getClass()
                    boolean r1 = r1 instanceof androidx.room.C2981o.b
                    if (r1 != 0) goto L60
                    java.lang.String[] r1 = r0.f33802c
                    int r3 = r1.length
                    bi.z r4 = p042bi.z.f36260a
                    if (r3 == 0) goto Lda
                    r5 = 0
                    if (r3 == r2) goto Laf
                    ci.i r3 = new ci.i
                    r3.<init>()
                    r4 = r11
                    java.lang.Iterable r4 = (java.lang.Iterable) r4
                    java.util.Iterator r4 = r4.iterator()
                L8b:
                    boolean r6 = r4.hasNext()
                    if (r6 == 0) goto Laa
                    java.lang.Object r6 = r4.next()
                    java.lang.String r6 = (java.lang.String) r6
                    int r7 = r1.length
                    r8 = r5
                L99:
                    if (r8 >= r7) goto L8b
                    r9 = r1[r8]
                    boolean r10 = Gj.w.y(r9, r6, r2)
                    if (r10 == 0) goto La7
                    r3.add(r9)
                    goto L8b
                La7:
                    int r8 = r8 + 1
                    goto L99
                Laa:
                    ci.i r4 = G.b.e(r3)
                    goto Lda
                Laf:
                    r3 = r11
                    java.lang.Iterable r3 = (java.lang.Iterable) r3
                    boolean r6 = r3 instanceof java.util.Collection
                    if (r6 == 0) goto Lc0
                    r6 = r3
                    java.util.Collection r6 = (java.util.Collection) r6
                    boolean r6 = r6.isEmpty()
                    if (r6 == 0) goto Lc0
                    goto Lda
                Lc0:
                    java.util.Iterator r3 = r3.iterator()
                Lc4:
                    boolean r6 = r3.hasNext()
                    if (r6 == 0) goto Lda
                    java.lang.Object r6 = r3.next()
                    java.lang.String r6 = (java.lang.String) r6
                    r7 = r1[r5]
                    boolean r6 = Gj.w.y(r6, r7, r2)
                    if (r6 == 0) goto Lc4
                    java.util.Set<java.lang.String> r4 = r0.f33803d
                Lda:
                    r1 = r4
                    java.util.Collection r1 = (java.util.Collection) r1
                    boolean r1 = r1.isEmpty()
                    if (r1 != 0) goto L60
                    androidx.room.j$a r0 = r0.f33800a
                    r0.a(r4)
                    goto L60
                Lea:
                    kotlin.Unit r11 = kotlin.Unit.f62964a
                    return r11
                Led:
                    r11 = move-exception
                    r0.unlock()
                    throw r11
            }
        }

        public a(androidx.room.C2981o r1) {
                r0 = this;
                r0.f33786f = r1
                r0.<init>()
                java.lang.String r1 = androidx.room.InterfaceC2973g.f33746a
                r0.attachInterface(r0, r1)
                return
        }

        @Override // androidx.room.InterfaceC2973g
        public final void d0(java.lang.String[] r4) {
                r3 = this;
                java.lang.String r0 = "tables"
                kotlin.jvm.internal.l.g(r4, r0)
                androidx.room.o r3 = r3.f33786f
                Nj.G r0 = r3.f33778d
                androidx.room.o$a$a r1 = new androidx.room.o$a$a
                r2 = 0
                r1.<init>(r4, r3, r2)
                r3 = 3
                Nj.C1699g.c(r0, r2, r2, r1, r3)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.room.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends androidx.room.C2976j.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.room.C2981o f33791b;

        public b(androidx.room.C2981o r1, java.lang.String[] r2) {
                r0 = this;
                r0.f33791b = r1
                r0.<init>(r2)
                return
        }

        @Override // androidx.room.C2976j.a
        public final void a(java.util.Set<java.lang.String> r3) {
                r2 = this;
                java.lang.String r0 = "tables"
                kotlin.jvm.internal.l.g(r3, r0)
                androidx.room.o r2 = r2.f33791b
                java.util.concurrent.atomic.AtomicBoolean r0 = r2.f33779e
                boolean r0 = r0.get()
                if (r0 == 0) goto L10
                goto L24
            L10:
                androidx.room.h r0 = r2.f33781g     // Catch: android.os.RemoteException -> L24
                if (r0 == 0) goto L24
                int r2 = r2.f33780f     // Catch: android.os.RemoteException -> L24
                java.util.Collection r3 = (java.util.Collection) r3     // Catch: android.os.RemoteException -> L24
                r1 = 0
                java.lang.String[] r1 = new java.lang.String[r1]     // Catch: android.os.RemoteException -> L24
                java.lang.Object[] r3 = r3.toArray(r1)     // Catch: android.os.RemoteException -> L24
                java.lang.String[] r3 = (java.lang.String[]) r3     // Catch: android.os.RemoteException -> L24
                r0.D1(r2, r3)     // Catch: android.os.RemoteException -> L24
            L24:
                return
        }
    }

    /* JADX INFO: renamed from: androidx.room.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements android.content.ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.room.C2981o f33792a;

        public c(androidx.room.C2981o r1) {
                r0 = this;
                r0.<init>()
                r0.f33792a = r1
                return
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(android.content.ComponentName r2, android.os.IBinder r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "service"
                kotlin.jvm.internal.l.g(r3, r2)
                int r2 = androidx.room.InterfaceC2974h.a.f33749f
                java.lang.String r2 = androidx.room.InterfaceC2974h.f33748b
                android.os.IInterface r2 = r3.queryLocalInterface(r2)
                if (r2 == 0) goto L1b
                boolean r0 = r2 instanceof androidx.room.InterfaceC2974h
                if (r0 == 0) goto L1b
                androidx.room.h r2 = (androidx.room.InterfaceC2974h) r2
                goto L22
            L1b:
                androidx.room.h$a$a r2 = new androidx.room.h$a$a
                r2.<init>()
                r2.f33750f = r3
            L22:
                androidx.room.o r1 = r1.f33792a
                r1.f33781g = r2
                androidx.room.o$a r3 = r1.f33784j     // Catch: android.os.RemoteException -> L30
                java.lang.String r0 = r1.f33775a     // Catch: android.os.RemoteException -> L30
                int r2 = r2.u2(r3, r0)     // Catch: android.os.RemoteException -> L30
                r1.f33780f = r2     // Catch: android.os.RemoteException -> L30
            L30:
                return
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(android.content.ComponentName r2) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                androidx.room.o r1 = r1.f33792a
                r2 = 0
                r1.f33781g = r2
                return
        }
    }

    public C2981o(android.content.Context r2, java.lang.String r3, androidx.room.C2976j r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f33775a = r3
            r1.f33776b = r4
            android.content.Context r2 = r2.getApplicationContext()
            r1.f33777c = r2
            androidx.room.w r2 = r4.f33751a
            Nj.G r2 = r2.getCoroutineScope()
            r1.f33778d = r2
            java.util.concurrent.atomic.AtomicBoolean r2 = new java.util.concurrent.atomic.AtomicBoolean
            r3 = 1
            r2.<init>(r3)
            r1.f33779e = r2
            Pj.a r2 = Pj.a.SUSPEND
            r3 = 0
            Qj.o0 r2 = Qj.q0.a(r3, r3, r2)
            r1.f33782h = r2
            androidx.room.o$b r2 = new androidx.room.o$b
            java.lang.String[] r3 = r4.f33752b
            r2.<init>(r1, r3)
            r1.f33783i = r2
            androidx.room.o$a r2 = new androidx.room.o$a
            r2.<init>(r1)
            r1.f33784j = r2
            androidx.room.o$c r2 = new androidx.room.o$c
            r2.<init>(r1)
            r1.f33785k = r2
            return
    }
}
