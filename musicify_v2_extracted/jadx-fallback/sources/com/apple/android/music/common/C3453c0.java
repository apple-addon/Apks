package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.MainActivity$showWhatsNewAndPrivacyWhenReady$1", f = "MainActivity.kt", l = {431, 1142, 436}, m = "invokeSuspend")
public final class C3453c0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.MainActivity f41353b;

    /* JADX INFO: renamed from: com.apple.android.music.common.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivity$showWhatsNewAndPrivacyWhenReady$1$1", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<java.lang.Boolean, java.lang.Boolean, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f41354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f41355b;

        @Override // p308oi.q
        public final java.lang.Object invoke(java.lang.Boolean r2, java.lang.Boolean r3, kotlin.coroutines.Continuation<? super java.lang.Boolean> r4) {
                r1 = this;
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r1 = r2.booleanValue()
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r2 = r3.booleanValue()
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.common.c0$a r3 = new com.apple.android.music.common.c0$a
                r0 = 3
                r3.<init>(r0, r4)
                r3.f41354a = r1
                r3.f41355b = r2
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r3.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                boolean r2 = r1.f41354a
                boolean r1 = r1.f41355b
                if (r2 != 0) goto Lf
                if (r1 != 0) goto Lf
                r1 = 1
                goto L10
            Lf:
                r1 = 0
            L10:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.c0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivity$showWhatsNewAndPrivacyWhenReady$1$2", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<java.lang.Boolean, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f41356a;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.c0$b r1 = new com.apple.android.music.common.c0$b
                r0 = 2
                r1.<init>(r0, r3)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                r1.f41356a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Boolean r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                r1.booleanValue()
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.c0$b r0 = (com.apple.android.music.common.C3453c0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                boolean r1 = r1.f41356a
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.c0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C3453c0(com.apple.android.music.common.MainActivity r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f41353b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.common.c0 r1 = new com.apple.android.music.common.c0
            com.apple.android.music.common.MainActivity r0 = r0.f41353b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.c0 r0 = (com.apple.android.music.common.C3453c0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f41352a
            com.apple.android.music.common.MainActivity r2 = r12.f41353b
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2b
            if (r1 == r6) goto L27
            if (r1 == r5) goto L23
            if (r1 != r4) goto L1b
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L17
            goto La3
        L17:
            r0 = move-exception
            r12 = r0
            goto Laf
        L1b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L23:
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L17
            goto L83
        L27:
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L17
            goto L5f
        L2b:
            p020ai.r.b(r13)
            int r13 = com.apple.android.music.common.MainActivity.f40503n1
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r13 = r2.V()
            r13.onPrivacyPagePending()
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r13 = r2.V()     // Catch: java.lang.Throwable -> L17
            Qj.g r13 = r13.getOffersOrStorePagesVisible()     // Catch: java.lang.Throwable -> L17
            com.apple.android.music.account.DialogConnectorViewModel r1 = r2.U()     // Catch: java.lang.Throwable -> L17
            Qj.g r1 = r1.getAnyDialogVisible()     // Catch: java.lang.Throwable -> L17
            com.apple.android.music.common.c0$a r7 = new com.apple.android.music.common.c0$a     // Catch: java.lang.Throwable -> L17
            r7.<init>(r4, r3)     // Catch: java.lang.Throwable -> L17
            Qj.f0 r8 = new Qj.f0     // Catch: java.lang.Throwable -> L17
            r8.<init>(r13, r1, r7)     // Catch: java.lang.Throwable -> L17
            com.apple.android.music.common.c0$b r13 = new com.apple.android.music.common.c0$b     // Catch: java.lang.Throwable -> L17
            r13.<init>(r5, r3)     // Catch: java.lang.Throwable -> L17
            r12.f41352a = r6     // Catch: java.lang.Throwable -> L17
            java.lang.Object r13 = com.apple.android.music.library3.Q0.w(r8, r13, r12)     // Catch: java.lang.Throwable -> L17
            if (r13 != r0) goto L5f
            goto La2
        L5f:
            androidx.lifecycle.D r6 = r2.f61764a     // Catch: java.lang.Throwable -> L17
            androidx.lifecycle.u$b r7 = androidx.lifecycle.AbstractC2922u.b.RESUMED     // Catch: java.lang.Throwable -> L17
            Xj.c r13 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L17
            Oj.e r13 = Uj.q.f22955a     // Catch: java.lang.Throwable -> L17
            Oj.e r9 = r13.z0()     // Catch: java.lang.Throwable -> L17
            ei.e r13 = r12.getContext()     // Catch: java.lang.Throwable -> L17
            boolean r8 = r9.o0(r13)     // Catch: java.lang.Throwable -> L17
            if (r8 != 0) goto L8b
            androidx.lifecycle.u$b r13 = r6.f31431d     // Catch: java.lang.Throwable -> L17
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED     // Catch: java.lang.Throwable -> L17
            if (r13 == r1) goto L85
            int r13 = r13.compareTo(r7)     // Catch: java.lang.Throwable -> L17
            if (r13 < 0) goto L8b
            kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L17
        L83:
            r11 = r12
            goto L9a
        L85:
            androidx.lifecycle.y r12 = new androidx.lifecycle.y     // Catch: java.lang.Throwable -> L17
            r12.<init>(r3)     // Catch: java.lang.Throwable -> L17
            throw r12     // Catch: java.lang.Throwable -> L17
        L8b:
            com.apple.android.music.common.c0$c r10 = new com.apple.android.music.common.c0$c     // Catch: java.lang.Throwable -> L17
            r10.<init>()     // Catch: java.lang.Throwable -> L17
            r12.f41352a = r5     // Catch: java.lang.Throwable -> L17
            r11 = r12
            java.lang.Object r12 = androidx.lifecycle.k0.a(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L17
            if (r12 != r0) goto L9a
            goto La2
        L9a:
            r11.f41352a = r4     // Catch: java.lang.Throwable -> L17
            java.lang.Object r12 = com.apple.android.music.common.MainActivity.e1(r2, r11)     // Catch: java.lang.Throwable -> L17
            if (r12 != r0) goto La3
        La2:
            return r0
        La3:
            int r12 = com.apple.android.music.common.MainActivity.f40503n1
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r12 = r2.V()
            r12.onPrivacyPageSettled()
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Laf:
            int r13 = com.apple.android.music.common.MainActivity.f40503n1
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r13 = r2.V()
            r13.onPrivacyPageSettled()
            throw r12
    }
}
