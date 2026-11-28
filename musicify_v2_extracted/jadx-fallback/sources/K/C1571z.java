package K;

/* JADX INFO: renamed from: K.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1", f = "AndroidExternalSurface.android.kt", l = {130, 136}, m = "invokeSuspend", v = 1)
public final class C1571z extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f9848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ K.TextureViewSurfaceTextureListenerC1546m f9849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.view.Surface f9850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f9852f;

    /* JADX INFO: renamed from: K.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements K.v1, K.w1, Nj.G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K.TextureViewSurfaceTextureListenerC1546m f9853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.G f9854b;

        public a(K.TextureViewSurfaceTextureListenerC1546m r1, Nj.G r2) {
                r0 = this;
                r0.<init>()
                r0.f9853a = r1
                r0.f9854b = r2
                return
        }

        @Override // K.w1
        public final void b(Ck.C1019d r1) {
                r0 = this;
                K.m r0 = r0.f9853a
                r0.f9424c = r1
                return
        }

        @Override // Nj.G
        public final p108ei.e getCoroutineContext() {
                r0 = this;
                Nj.G r0 = r0.f9854b
                ei.e r0 = r0.getCoroutineContext()
                return r0
        }
    }

    public C1571z(K.TextureViewSurfaceTextureListenerC1546m r1, android.view.Surface r2, int r3, int r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f9849c = r1
            r0.f9850d = r2
            r0.f9851e = r3
            r0.f9852f = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            K.z r0 = new K.z
            K.m r1 = r6.f9849c
            android.view.Surface r2 = r6.f9850d
            int r3 = r6.f9851e
            int r4 = r6.f9852f
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f9848b = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            K.z r0 = (K.C1571z) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f9847a
            K.m r2 = r10.f9849c
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r11)
            goto L5f
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1a:
            java.lang.Object r1 = r10.f9848b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r11)
            goto L39
        L22:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f9848b
            r1 = r11
            Nj.G r1 = (Nj.G) r1
            Nj.J0 r11 = r2.f9425d
            if (r11 == 0) goto L39
            r10.f9848b = r1
            r10.f9847a = r4
            java.lang.Object r11 = Nj.C1727u0.g(r11, r10)
            if (r11 != r0) goto L39
            goto L5e
        L39:
            K.z$a r5 = new K.z$a
            r5.<init>(r2, r1)
            Sb.V1$b r4 = r2.f9423b
            if (r4 == 0) goto L5f
            java.lang.Integer r7 = new java.lang.Integer
            int r11 = r10.f9851e
            r7.<init>(r11)
            java.lang.Integer r8 = new java.lang.Integer
            int r11 = r10.f9852f
            r8.<init>(r11)
            r11 = 0
            r10.f9848b = r11
            r10.f9847a = r3
            android.view.Surface r6 = r10.f9850d
            r9 = r10
            java.lang.Object r10 = r4.k(r5, r6, r7, r8, r9)
            if (r10 != r0) goto L5f
        L5e:
            return r0
        L5f:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
