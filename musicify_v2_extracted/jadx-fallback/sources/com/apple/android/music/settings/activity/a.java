package com.apple.android.music.settings.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$initContent$1", f = "AccountSettingsSubscriptionActivity.kt", l = {84, 89, 89}, m = "invokeSuspend")
public final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity f49118b;

    /* JADX INFO: renamed from: com.apple.android.music.settings.activity.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$initContent$1$1", f = "AccountSettingsSubscriptionActivity.kt", l = {92}, m = "invokeSuspend")
    public static final class C0573a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49119a;

        public C0573a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings.activity.a$a r0 = new com.apple.android.music.settings.activity.a$a
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings.activity.a$a r0 = (com.apple.android.music.settings.activity.a.C0573a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f49119a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                Qb.a r4 = Qb.a.f15781a
                r3.f49119a = r2
                r4.getClass()
                r1 = 2
                java.lang.Object r3 = Qb.a.d(r4, r2, r3, r1)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public a(com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings.activity.a> r2) {
            r0 = this;
            r0.f49118b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.settings.activity.a r1 = new com.apple.android.music.settings.activity.a
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity r0 = r0.f49118b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.settings.activity.a r0 = (com.apple.android.music.settings.activity.a) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f49117a
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity r2 = r6.f49118b
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            p020ai.r.b(r7)
            goto L77
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1d:
            p020ai.r.b(r7)
            goto L59
        L21:
            p020ai.r.b(r7)
            goto L31
        L25:
            p020ai.r.b(r7)
            r6.f49117a = r5
            java.io.Serializable r7 = com.apple.android.music.utils.I0.l(r6)
            if (r7 != r0) goto L31
            goto L76
        L31:
            com.apple.android.music.utils.StoreLoc r7 = (com.apple.android.music.utils.StoreLoc) r7
            int r1 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.f49111U0
            java.util.Objects.toString(r7)
            Qb.a r7 = Qb.a.f15781a
            r7.getClass()
            boolean r7 = Qb.a.h()
            if (r7 != 0) goto L61
            ja.a1 r7 = p202ja.a1.f60659a
            r6.f49117a = r4
            r7.getClass()
            ja.E0 r7 = p202ja.a1.j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r5 = p202ja.a1.f60666h
            java.lang.Object r7 = r7.e(r5, r1, r6)
            if (r7 != r0) goto L59
            goto L76
        L59:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L99
        L61:
            ja.a1 r7 = p202ja.a1.f60659a
            r6.f49117a = r3
            r7.getClass()
            ja.E0 r7 = p202ja.a1.j()
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60682z
            java.lang.String r5 = ""
            java.lang.Object r7 = r7.e(r1, r5, r6)
            if (r7 != r0) goto L77
        L76:
            return r0
        L77:
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            int r6 = r7.length()
            if (r6 != 0) goto L99
            int r6 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.f49111U0
            androidx.lifecycle.x r6 = E.a.g(r2)
            com.apple.android.music.settings.activity.a$a r7 = new com.apple.android.music.settings.activity.a$a
            r0 = 0
            r7.<init>(r4, r0)
            Nj.J0 r6 = Nj.C1699g.c(r6, r0, r0, r7, r3)
            S.B0 r7 = new S.B0
            r0 = 6
            r7.<init>(r2, r0)
            r6.G(r7)
            goto La1
        L99:
            int r6 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.f49111U0
            r2.Z0()
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.Y0(r2)
        La1:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
