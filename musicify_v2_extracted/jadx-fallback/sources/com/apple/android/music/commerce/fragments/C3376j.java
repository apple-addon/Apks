package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$loadStudentReverifiedPage$1", f = "GoogleWelcomeUpsellFragment.kt", l = {85, 89}, m = "invokeSuspend")
public final class C3376j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment f40249b;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment$loadStudentReverifiedPage$1$1", f = "GoogleWelcomeUpsellFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment f40250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse f40251b;

        public a(com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r1, com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r2, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.C3376j.a> r3) {
                r0 = this;
                r0.f40250a = r1
                r0.f40251b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.fragments.j$a r2 = new com.apple.android.music.commerce.fragments.j$a
                com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r0 = r1.f40250a
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r1 = r1.f40251b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.fragments.j$a r0 = (com.apple.android.music.commerce.fragments.C3376j.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                r3 = 0
                com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r0 = r2.f40250a
                r0.showLoader(r3, r3)
                com.apple.android.music.commerce.model.FuseSkuDetailsResponse r3 = new com.apple.android.music.commerce.model.FuseSkuDetailsResponse
                r3.<init>()
                r0.p1(r3)
                com.apple.android.music.common.views.CustomTextButton r3 = r0.f40072Q
                if (r3 == 0) goto L1f
                com.apple.android.music.commerce.fragments.i r1 = new com.apple.android.music.commerce.fragments.i
                r1.<init>(r0)
                r3.setOnClickListener(r1)
            L1f:
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                r3.getName()
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r2 = r2.f40251b
                java.util.Objects.toString(r2)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public C3376j(com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.C3376j> r2) {
            r0 = this;
            r0.f40249b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.commerce.fragments.j r1 = new com.apple.android.music.commerce.fragments.j
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r0 = r0.f40249b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.fragments.j r0 = (com.apple.android.music.commerce.fragments.C3376j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f40248a
            r2 = 2
            r3 = 1
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r4 = r8.f40249b
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r9)
            goto L71
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1a:
            p020ai.r.b(r9)
            goto L50
        L1e:
            p020ai.r.b(r9)
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.lang.String r1 = "x-android-apple-music-source"
            java.lang.String r5 = "GooglePlay"
            r9.put(r1, r5)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r4.q1()
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r5 = r4.n1()
            java.util.HashMap r5 = r5.getParams()
            if (r5 == 0) goto L45
            java.lang.String r6 = "type"
            java.lang.String r7 = "1"
            java.lang.Object r6 = r5.put(r6, r7)
            java.lang.String r6 = (java.lang.String) r6
        L45:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r8.f40248a = r3
            java.lang.Object r9 = r1.updateUnidaysStatus(r9, r5, r8)
            if (r9 != r0) goto L50
            goto L70
        L50:
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r9 = (com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse) r9
            java.lang.String r1 = r4.f40071M
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.getName()
            java.util.Objects.toString(r9)
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            com.apple.android.music.commerce.fragments.j$a r3 = new com.apple.android.music.commerce.fragments.j$a
            r5 = 0
            r3.<init>(r4, r9, r5)
            r8.f40248a = r2
            java.lang.Object r8 = Nj.C1699g.f(r1, r3, r8)
            if (r8 != r0) goto L71
        L70:
            return r0
        L71:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
