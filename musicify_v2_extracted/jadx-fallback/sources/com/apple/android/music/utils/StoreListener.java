package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
public final class StoreListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> f51171a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener.b> f51172b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.storeapi.model.Error> f51173c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a.b> f51174d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a.C0056a> f51175e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener.a> f51176f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener.c> f51177g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<I7.b> f51178h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.lifecycle.MutableLiveData f51179i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> f51180j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final androidx.lifecycle.MutableLiveData<java.lang.Boolean> f51181k = null;
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<android.content.Intent> l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> f51182m = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.utils.StoreListener.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.utils.StoreListener.a[] $VALUES = null;
        public static final com.apple.android.music.utils.StoreListener.a DISMISS_DIALOGS = null;
        public static final com.apple.android.music.utils.StoreListener.a DISMISS_SIGNIN_DIALOG = null;
        public static final com.apple.android.music.utils.StoreListener.a SIGN_IN_CANCELLED = null;

        static {
                com.apple.android.music.utils.StoreListener$a r0 = new com.apple.android.music.utils.StoreListener$a
                java.lang.String r1 = "SIGN_IN_CANCELLED"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.utils.StoreListener.a.SIGN_IN_CANCELLED = r0
                com.apple.android.music.utils.StoreListener$a r1 = new com.apple.android.music.utils.StoreListener$a
                java.lang.String r2 = "DISMISS_SIGNIN_DIALOG"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.utils.StoreListener.a.DISMISS_SIGNIN_DIALOG = r1
                com.apple.android.music.utils.StoreListener$a r2 = new com.apple.android.music.utils.StoreListener$a
                java.lang.String r3 = "DISMISS_DIALOGS"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.utils.StoreListener.a.DISMISS_DIALOGS = r2
                com.apple.android.music.utils.StoreListener$a[] r0 = new com.apple.android.music.utils.StoreListener.a[]{r0, r1, r2}
                com.apple.android.music.utils.StoreListener.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.utils.StoreListener.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.utils.StoreListener.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.utils.StoreListener$a> r0 = com.apple.android.music.utils.StoreListener.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.utils.StoreListener$a r1 = (com.apple.android.music.utils.StoreListener.a) r1
                return r1
        }

        public static com.apple.android.music.utils.StoreListener.a[] values() {
                com.apple.android.music.utils.StoreListener$a[] r0 = com.apple.android.music.utils.StoreListener.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.utils.StoreListener$a[] r0 = (com.apple.android.music.utils.StoreListener.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Bundle f51183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f51184b;

        public c() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public c(android.os.Bundle r1) {
                r0 = this;
                r0.<init>()
                r0.f51183a = r1
                return
        }
    }

    static {
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51171a = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51172b = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51173c = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51176f = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51177g = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51174d = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51178h = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51179i = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51180j = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51181k = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51175e = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.l = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.utils.StoreListener.f51182m = r0
            return
    }

    public static void a(androidx.lifecycle.C r3) {
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r0 = com.apple.android.music.utils.StoreListener.f51171a
            if (r0 == 0) goto Lc
            r0.removeObservers(r3)
        Lc:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$c> r0 = com.apple.android.music.utils.StoreListener.f51177g
            if (r0 == 0) goto L13
            r0.removeObservers(r3)
        L13:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.storeapi.model.Error> r0 = com.apple.android.music.utils.StoreListener.f51173c
            if (r0 == 0) goto L1a
            r0.removeObservers(r3)
        L1a:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$b> r0 = com.apple.android.music.utils.StoreListener.f51172b
            if (r0 == 0) goto L21
            r0.removeObservers(r3)
        L21:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$a> r0 = com.apple.android.music.utils.StoreListener.f51176f
            if (r0 == 0) goto L28
            r0.removeObservers(r3)
        L28:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a$b> r0 = com.apple.android.music.utils.StoreListener.f51174d
            if (r0 == 0) goto L2f
            r0.removeObservers(r3)
        L2f:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<I7.b> r0 = com.apple.android.music.utils.StoreListener.f51178h
            if (r0 == 0) goto L36
            r0.removeObservers(r3)
        L36:
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.utils.StoreListener.f51179i
            if (r0 == 0) goto L3d
            r0.removeObservers(r3)
        L3d:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = com.apple.android.music.utils.StoreListener.f51180j
            if (r0 == 0) goto L44
            r0.removeObservers(r3)
        L44:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a$a> r0 = com.apple.android.music.utils.StoreListener.f51175e
            if (r0 == 0) goto L56
            com.apple.android.music.library3.e r1 = new com.apple.android.music.library3.e
            r2 = 2
            r1.<init>(r3, r2)
            com.apple.android.music.utils.StoreListener$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.utils.StoreListener$sam$androidx_lifecycle_Observer$0
            r2.<init>(r1)
            r0.removeObserver(r2)
        L56:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<android.content.Intent> r0 = com.apple.android.music.utils.StoreListener.l
            if (r0 == 0) goto L68
            K.F r1 = new K.F
            r2 = 4
            r1.<init>(r3, r2)
            com.apple.android.music.utils.StoreListener$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.utils.StoreListener$sam$androidx_lifecycle_Observer$0
            r2.<init>(r1)
            r0.removeObserver(r2)
        L68:
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = com.apple.android.music.utils.StoreListener.f51182m
            if (r0 == 0) goto L7a
            E8.a r1 = new E8.a
            r2 = 5
            r1.<init>(r3, r2)
            com.apple.android.music.utils.StoreListener$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.utils.StoreListener$sam$androidx_lifecycle_Observer$0
            r3.<init>(r1)
            r0.removeObserver(r3)
        L7a:
            return
    }

    public static void b(G7.a r1) {
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r0 = com.apple.android.music.utils.StoreListener.f51171a
            if (r0 == 0) goto L7
            r0.hasActiveObservers()
        L7:
            r1.toString()
            if (r0 == 0) goto Lf
            r0.postEvent(r1)
        Lf:
            return
    }

    @p020ai.InterfaceC2824d
    public static void c(com.apple.android.music.utils.StoreListener.c r1) {
            android.os.Bundle r0 = r1.f51183a
            java.util.Objects.toString(r0)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<com.apple.android.music.utils.StoreListener$c> r0 = com.apple.android.music.utils.StoreListener.f51177g
            if (r0 == 0) goto Lc
            r0.postEvent(r1)
        Lc:
            return
    }
}
