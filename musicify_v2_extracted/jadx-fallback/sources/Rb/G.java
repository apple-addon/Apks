package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.UtilsKt$systemMotionEnabledFlow$1", f = "Utils.kt", l = {261}, m = "invokeSuspend")
public final class G extends p150gi.i implements p308oi.p<Pj.t<? super java.lang.Boolean>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f16982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f16983c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.database.ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Pj.t<java.lang.Boolean> f16984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f16985b;

        public a(Pj.t<? super java.lang.Boolean> r1, android.content.Context r2, android.os.Handler r3) {
                r0 = this;
                r0.f16984a = r1
                r0.f16985b = r2
                r0.<init>(r3)
                return
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean r1) {
                r0 = this;
                android.content.Context r1 = r0.f16985b
                kotlin.jvm.internal.l.d(r1)
                boolean r1 = Rb.I.b(r1)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                Pj.t<java.lang.Boolean> r0 = r0.f16984a
                r0.e(r1)
                return
        }
    }

    public G(android.content.Context r1, kotlin.coroutines.Continuation<? super Rb.G> r2) {
            r0 = this;
            r0.f16983c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Rb.G r0 = new Rb.G
            android.content.Context r1 = r1.f16983c
            r0.<init>(r1, r3)
            r0.f16982b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Pj.t<? super java.lang.Boolean> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Pj.t r1 = (Pj.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Rb.G r0 = (Rb.G) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f16981a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L51
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f16982b
            Pj.t r7 = (Pj.t) r7
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r1.<init>(r3)
            Rb.G$a r3 = new Rb.G$a
            android.content.Context r4 = r6.f16983c
            r3.<init>(r7, r4, r1)
            android.content.ContentResolver r1 = r4.getContentResolver()
            java.lang.String r4 = "transition_animation_scale"
            android.net.Uri r4 = android.provider.Settings.Global.getUriFor(r4)
            r5 = 0
            r1.registerContentObserver(r4, r5, r3)
            java.lang.String r4 = "window_animation_scale"
            android.net.Uri r4 = android.provider.Settings.Global.getUriFor(r4)
            r1.registerContentObserver(r4, r5, r3)
            Rb.F r4 = new Rb.F
            r4.<init>(r1, r5, r3)
            r6.f16981a = r2
            java.lang.Object r6 = Pj.r.a(r7, r4, r6)
            if (r6 != r0) goto L51
            return r0
        L51:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
