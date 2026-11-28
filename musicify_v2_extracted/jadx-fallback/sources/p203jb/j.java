package p203jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.storeapi.stores.BagInMemoryStore f61053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p108ei.e f61054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f61055d;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<jb.j.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ jb.j.a[] $VALUES = null;

        /* JADX INFO: renamed from: V1, reason: collision with root package name */
        public static final jb.j.a f61056V1 = null;

        /* JADX INFO: renamed from: V2, reason: collision with root package name */
        public static final jb.j.a f61057V2 = null;

        static {
                jb.j$a r0 = new jb.j$a
                java.lang.String r1 = "V1"
                r2 = 0
                r0.<init>(r1, r2)
                jb.j.a.f61056V1 = r0
                jb.j$a r1 = new jb.j$a
                java.lang.String r2 = "V2"
                r3 = 1
                r1.<init>(r2, r3)
                jb.j.a.f61057V2 = r1
                jb.j$a[] r0 = new jb.j.a[]{r0, r1}
                jb.j.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                jb.j.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static jb.j.a valueOf(java.lang.String r1) {
                java.lang.Class<jb.j$a> r0 = jb.j.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                jb.j$a r1 = (jb.j.a) r1
                return r1
        }

        public static jb.j.a[] values() {
                jb.j$a[] r0 = jb.j.a.$VALUES
                java.lang.Object r0 = r0.clone()
                jb.j$a[] r0 = (jb.j.a[]) r0
                return r0
        }
    }

    public j() {
            r3 = this;
            r3.<init>()
            java.lang.Class<jb.j> r0 = p203jb.j.class
            java.lang.String r0 = r0.getSimpleName()
            r3.f61052a = r0
            com.apple.android.music.storeapi.stores.BagInMemoryStore r0 = new com.apple.android.music.storeapi.stores.BagInMemoryStore
            r0.<init>()
            r3.f61053b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f61055d = r0
            jb.i r0 = p203jb.i.f61050a
            A3.a r1 = new A3.a
            r2 = 5
            r1.<init>(r3, r2)
            r0.getClass()
            java.util.ArrayList<java.lang.Runnable> r3 = p203jb.i.f61051b
            r3.add(r1)
            return
    }

    public final java.lang.Object a(lb.b.a r8, jb.j.a r9, p150gi.c r10) {
            r7 = this;
            com.apple.android.music.storeapi.modelprivate.BagKey$Companion r0 = com.apple.android.music.storeapi.modelprivate.BagKey.Companion
            com.apple.android.music.storeapi.modelprivate.BagKey r3 = r0.fromCurrent()
            monitor-enter(r7)
            com.apple.android.music.storeapi.stores.BagInMemoryStore r0 = r7.f61053b     // Catch: java.lang.Throwable -> L7c
            Nj.r r0 = r0.bagForKey(r3)     // Catch: java.lang.Throwable -> L7c
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L2f
            boolean r4 = r0.z()     // Catch: java.lang.Throwable -> L2b
            if (r4 != r2) goto L2f
            java.lang.Object r4 = r0.c()     // Catch: java.lang.Throwable -> L2b
            com.apple.android.music.storeapi.model.Bag r4 = (com.apple.android.music.storeapi.model.Bag) r4     // Catch: java.lang.Throwable -> L2b
            if (r4 == 0) goto L2f
            boolean r4 = r4.expired()     // Catch: java.lang.Throwable -> L2b
            if (r4 != r2) goto L2f
            lb.b$a r4 = lb.b.a.AllowsExpiredBag     // Catch: java.lang.Throwable -> L2b
            if (r8 == r4) goto L2f
            r0 = r1
            goto L2f
        L2b:
            r0 = move-exception
            r8 = r0
            r1 = r7
            goto L7f
        L2f:
            if (r0 == 0) goto L47
            boolean r4 = r0.z()     // Catch: java.lang.Throwable -> L2b
            if (r4 != r2) goto L47
            java.lang.Object r4 = r0.c()     // Catch: java.lang.Throwable -> L2b
            com.apple.android.music.storeapi.model.Bag r4 = (com.apple.android.music.storeapi.model.Bag) r4     // Catch: java.lang.Throwable -> L2b
            if (r4 == 0) goto L47
            boolean r4 = r4.expired()     // Catch: java.lang.Throwable -> L2b
            if (r4 != r2) goto L47
            lb.b$a r4 = lb.b.a.None     // Catch: java.lang.Throwable -> L2b
        L47:
            lb.b$a r4 = lb.b.a.IgnoresCache     // Catch: java.lang.Throwable -> L7c
            if (r8 != r4) goto L4c
            goto L4d
        L4c:
            r1 = r0
        L4d:
            if (r1 != 0) goto L65
            java.util.Objects.toString(r3)     // Catch: java.lang.Throwable -> L2b
            ei.e r0 = r10.getContext()     // Catch: java.lang.Throwable -> L2b
            r7.f61054c = r0     // Catch: java.lang.Throwable -> L2b
            Nj.s r1 = new Nj.s     // Catch: java.lang.Throwable -> L2b
            r1.<init>()     // Catch: java.lang.Throwable -> L2b
            com.apple.android.music.storeapi.stores.BagInMemoryStore r0 = r7.f61053b     // Catch: java.lang.Throwable -> L2b
            r0.cacheBag(r1, r3)     // Catch: java.lang.Throwable -> L2b
        L62:
            r0 = r2
            r2 = r1
            goto L67
        L65:
            r2 = 0
            goto L62
        L67:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r7)
            if (r0 == 0) goto L75
            r1 = r7
            r4 = r8
            r5 = r9
            r6 = r10
            java.lang.Object r7 = r1.c(r2, r3, r4, r5, r6)
            return r7
        L75:
            r1 = r7
            r6 = r10
            java.lang.Object r7 = r1.b(r2, r6)
            return r7
        L7c:
            r0 = move-exception
            r1 = r7
            r8 = r0
        L7f:
            monitor-exit(r1)
            throw r8
    }

    public final java.lang.Object b(Nj.r r6, p150gi.c r7) {
            r5 = this;
            boolean r0 = r7 instanceof p203jb.l
            if (r0 == 0) goto L13
            r0 = r7
            jb.l r0 = (p203jb.l) r0
            int r1 = r0.f61066e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61066e = r1
            goto L18
        L13:
            jb.l r0 = new jb.l
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f61064c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61066e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            boolean r5 = r0.f61063b
            jb.j r6 = r0.f61062a
            p020ai.r.b(r7)
            goto L4b
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p020ai.r.b(r7)
            boolean r7 = r6.z()
            r0.f61062a = r5
            r0.f61063b = r7
            r0.f61066e = r3
            java.lang.Object r6 = r6.l(r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
        L4b:
            com.apple.android.music.storeapi.model.Bag r7 = (com.apple.android.music.storeapi.model.Bag) r7
            if (r5 == 0) goto L52
            com.apple.android.music.storeapi.model.Bag$Source r0 = com.apple.android.music.storeapi.model.Bag.Source.Cache
            goto L54
        L52:
            com.apple.android.music.storeapi.model.Bag$Source r0 = com.apple.android.music.storeapi.model.Bag.Source.NetworkInFlight
        L54:
            r7.setSource(r0)
            java.lang.String r6 = r6.f61052a
            r7.toString()
            if (r5 == 0) goto L5e
        L5e:
            return r7
    }

    public final java.lang.Object c(Nj.r r6, com.apple.android.music.storeapi.modelprivate.BagKey r7, lb.b.a r8, jb.j.a r9, p150gi.c r10) {
            r5 = this;
            boolean r0 = r10 instanceof p203jb.m
            if (r0 == 0) goto L13
            r0 = r10
            jb.m r0 = (p203jb.m) r0
            int r1 = r0.f61072f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61072f = r1
            goto L18
        L13:
            jb.m r0 = new jb.m
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r10 = r0.f61070d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61072f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            com.apple.android.music.storeapi.modelprivate.BagKey r7 = r0.f61069c
            Nj.r r6 = r0.f61068b
            jb.j r5 = r0.f61067a
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L30
            goto L71
        L30:
            r8 = move-exception
            goto Lb4
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            com.apple.android.music.storeapi.modelprivate.BagKey r7 = r0.f61069c
            Nj.r r6 = r0.f61068b
            jb.j r5 = r0.f61067a
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L30
            goto L5d
        L45:
            p020ai.r.b(r10)
            jb.j$a r10 = jb.j.a.f61056V1     // Catch: java.lang.Exception -> L30
            if (r9 != r10) goto L60
            com.apple.android.music.storeapi.modelprivate.PrivateStoreApi$Companion r8 = com.apple.android.music.storeapi.modelprivate.PrivateStoreApi.Companion     // Catch: java.lang.Exception -> L30
            r0.f61067a = r5     // Catch: java.lang.Exception -> L30
            r0.f61068b = r6     // Catch: java.lang.Exception -> L30
            r0.f61069c = r7     // Catch: java.lang.Exception -> L30
            r0.f61072f = r4     // Catch: java.lang.Exception -> L30
            java.lang.Object r10 = Hb.e.b(r0)     // Catch: java.lang.Exception -> L30
            if (r10 != r1) goto L5d
            goto L70
        L5d:
            com.apple.android.music.storeapi.model.Bag r10 = (com.apple.android.music.storeapi.model.Bag) r10     // Catch: java.lang.Exception -> L30
            goto L73
        L60:
            com.apple.android.music.storeapi.modelprivate.PrivateStoreApi$Companion r9 = com.apple.android.music.storeapi.modelprivate.PrivateStoreApi.Companion     // Catch: java.lang.Exception -> L30
            r0.f61067a = r5     // Catch: java.lang.Exception -> L30
            r0.f61068b = r6     // Catch: java.lang.Exception -> L30
            r0.f61069c = r7     // Catch: java.lang.Exception -> L30
            r0.f61072f = r3     // Catch: java.lang.Exception -> L30
            java.lang.Object r10 = Hb.h.a(r8, r0)     // Catch: java.lang.Exception -> L30
            if (r10 != r1) goto L71
        L70:
            return r1
        L71:
            com.apple.android.music.storeapi.model.Bag r10 = (com.apple.android.music.storeapi.model.Bag) r10     // Catch: java.lang.Exception -> L30
        L73:
            r5.getClass()     // Catch: java.lang.Exception -> L30
            java.util.Objects.toString(r10)     // Catch: java.lang.Exception -> L30
            if (r6 == 0) goto L7e
            r6.u(r10)     // Catch: java.lang.Exception -> L30
        L7e:
            com.apple.android.music.storeapi.modelprivate.BagKey$Companion r8 = com.apple.android.music.storeapi.modelprivate.BagKey.Companion     // Catch: java.lang.Exception -> L30
            com.apple.android.music.storeapi.modelprivate.BagKey r8 = r8.fromCurrent()     // Catch: java.lang.Exception -> L30
            com.apple.android.music.storeapi.stores.BagInMemoryStore r9 = r5.f61053b     // Catch: java.lang.Exception -> L30
            Nj.r r0 = r9.bagForKey(r8)     // Catch: java.lang.Exception -> L30
            if (r0 != 0) goto L91
            if (r6 == 0) goto L91
            r9.cacheBag(r6, r8)     // Catch: java.lang.Exception -> L30
        L91:
            lb.a r8 = Oc.c.h()     // Catch: java.lang.Exception -> L30
            Ck.b0 r8 = r8.a()     // Catch: java.lang.Exception -> L30
            java.lang.Object r8 = r8.f2301a     // Catch: java.lang.Exception -> L30
            android.content.Context r8 = (android.content.Context) r8     // Catch: java.lang.Exception -> L30
            java.util.ArrayList r9 = r5.f61055d     // Catch: java.lang.Exception -> L30
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Exception -> L30
        La3:
            boolean r0 = r9.hasNext()     // Catch: java.lang.Exception -> L30
            if (r0 == 0) goto Lb3
            java.lang.Object r0 = r9.next()     // Catch: java.lang.Exception -> L30
            oi.p r0 = (p308oi.p) r0     // Catch: java.lang.Exception -> L30
            r0.invoke(r10, r8)     // Catch: java.lang.Exception -> L30
            goto La3
        Lb3:
            return r10
        Lb4:
            java.lang.String r9 = r5.f61052a
            boolean r9 = r8 instanceof p361rb.a
            if (r9 == 0) goto Led
            lb.a r9 = Oc.c.h()
            ai.t r9 = r9.f64293e
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Led
            lb.a r9 = Oc.c.h()
            Ck.b0 r9 = r9.a()
            java.lang.Object r9 = r9.f2301a
            android.content.Context r9 = (android.content.Context) r9
            java.lang.String r10 = "connectivity"
            java.lang.Object r9 = r9.getSystemService(r10)
            java.lang.String r10 = "null cannot be cast to non-null type android.net.ConnectivityManager"
            kotlin.jvm.internal.l.e(r9, r10)
            android.net.ConnectivityManager r9 = (android.net.ConnectivityManager) r9
            jb.k r10 = new jb.k
            r10.<init>(r9, r5)
            r9.registerDefaultNetworkCallback(r10)
        Led:
            if (r6 == 0) goto Lf2
            r6.t(r8)
        Lf2:
            monitor-enter(r5)
            com.apple.android.music.storeapi.stores.BagInMemoryStore r6 = r5.f61053b     // Catch: java.lang.Throwable -> Lfc
            r6.remove(r7)     // Catch: java.lang.Throwable -> Lfc
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lfc
            monitor-exit(r5)
            throw r8
        Lfc:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
    }
}
