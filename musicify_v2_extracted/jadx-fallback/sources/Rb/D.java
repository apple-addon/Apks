package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.UtilsKt$rememberCanAddToLibrary$1$1", f = "Utils.kt", l = {458}, m = "invokeSuspend")
public final class D extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.C f16969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f16970c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.UtilsKt$rememberCanAddToLibrary$1$1$1", f = "Utils.kt", l = {463}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f16972b;

        /* JADX INFO: renamed from: Rb.D$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0187a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f16973a;

            public C0187a(p506z0.InterfaceC7000t0<java.lang.Boolean> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f16973a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    P9.a r1 = (P9.a) r1
                    java.lang.Object r1 = r1.f15328b
                    boolean r2 = r1 instanceof P9.i
                    if (r2 == 0) goto Lb
                    P9.i r1 = (P9.i) r1
                    goto Lc
                Lb:
                    r1 = 0
                Lc:
                    if (r1 != 0) goto L11
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
                L11:
                    com.apple.android.music.storeapi.model.responses.SubscriptionStatus r1 = r1.f15358c
                    com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic r1 = r1.getMusic()
                    if (r1 == 0) goto L37
                    com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicEnumsKt.toMusicStatus(r1)
                    if (r1 == 0) goto L37
                    com.apple.android.music.model.subscription.MusicStatus r2 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
                    if (r1 != r2) goto L2b
                    boolean r1 = A.b.g()
                    if (r1 == 0) goto L2b
                    r1 = 1
                    goto L2c
                L2b:
                    r1 = 0
                L2c:
                    java.util.List<java.lang.String> r2 = Rb.I.f16989a
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    z0.t0<java.lang.Boolean> r0 = r0.f16973a
                    r0.setValue(r1)
                L37:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(p506z0.InterfaceC7000t0<java.lang.Boolean> r1, kotlin.coroutines.Continuation<? super Rb.D.a> r2) {
                r0 = this;
                r0.f16972b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Rb.D$a r1 = new Rb.D$a
                z0.t0<java.lang.Boolean> r0 = r0.f16972b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Rb.D$a r0 = (Rb.D.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f16971a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L58
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                java.util.List<java.lang.String> r5 = Rb.I.f16989a
                boolean r5 = A.b.g()
                if (r5 == 0) goto L2d
                Qb.a r5 = Qb.a.f15781a
                r5.getClass()
                boolean r5 = Qb.a.h()
                if (r5 == 0) goto L2d
                r5 = r2
                goto L2e
            L2d:
                r5 = 0
            L2e:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                z0.t0<java.lang.Boolean> r1 = r4.f16972b
                r1.setValue(r5)
                P9.f r5 = P9.f.f15333a
                r5.getClass()
                Qj.k0 r5 = P9.f.f15342j
                Rb.D$a$a r3 = new Rb.D$a$a
                r3.<init>(r1)
                r4.f16971a = r2
                Rb.E r1 = new Rb.E
                r1.<init>(r3)
                Qj.i0 r5 = r5.f16132a
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L53
                goto L55
            L53:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L55:
                if (r4 != r0) goto L58
                return r0
            L58:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public D(androidx.lifecycle.C r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2, kotlin.coroutines.Continuation<? super Rb.D> r3) {
            r0 = this;
            r0.f16969b = r1
            r0.f16970c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Rb.D r2 = new Rb.D
            androidx.lifecycle.C r0 = r1.f16969b
            z0.t0<java.lang.Boolean> r1 = r1.f16970c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Rb.D r0 = (Rb.D) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f16968a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L2d
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.STARTED
            Rb.D$a r1 = new Rb.D$a
            z0.t0<java.lang.Boolean> r3 = r5.f16970c
            r4 = 0
            r1.<init>(r3, r4)
            r5.f16968a = r2
            androidx.lifecycle.C r2 = r5.f16969b
            java.lang.Object r5 = androidx.lifecycle.P.b(r2, r6, r1, r5)
            if (r5 != r0) goto L2d
            return r0
        L2d:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
