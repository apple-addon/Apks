package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/activity/ConsumptionOnlyActivity;", "Lcom/apple/android/music/common/activity/y;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConsumptionOnlyActivity extends com.apple.android.music.common.activity.y {

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final java.lang.String f41203Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public boolean f41204Z0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.activity.ConsumptionOnlyActivity$onSignInSuccessful$1", f = "ConsumptionOnlyActivity.kt", l = {118}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.ConsumptionOnlyActivity f41206b;

        public a(com.apple.android.music.common.activity.ConsumptionOnlyActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.activity.ConsumptionOnlyActivity.a> r2) {
                r0 = this;
                r0.f41206b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.activity.ConsumptionOnlyActivity$a r1 = new com.apple.android.music.common.activity.ConsumptionOnlyActivity$a
                com.apple.android.music.common.activity.ConsumptionOnlyActivity r0 = r0.f41206b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.activity.ConsumptionOnlyActivity$a r0 = (com.apple.android.music.common.activity.ConsumptionOnlyActivity.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f41205a
                r2 = 1
                com.apple.android.music.common.activity.ConsumptionOnlyActivity r3 = r4.f41206b
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p020ai.r.b(r5)     // Catch: java.lang.Exception -> L36
                goto L29
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                Qb.a r5 = Qb.a.f15781a     // Catch: java.lang.Exception -> L36
                r4.f41205a = r2     // Catch: java.lang.Exception -> L36
                r5.getClass()     // Catch: java.lang.Exception -> L36
                r1 = 2
                java.lang.Object r4 = Qb.a.d(r5, r2, r4, r1)     // Catch: java.lang.Exception -> L36
                if (r4 != r0) goto L29
                return r0
            L29:
                Qb.a r4 = Qb.a.f15781a     // Catch: java.lang.Exception -> L36
                r4.getClass()     // Catch: java.lang.Exception -> L36
                boolean r4 = Qb.a.j()     // Catch: java.lang.Exception -> L36
                com.apple.android.music.common.activity.ConsumptionOnlyActivity.Z0(r3, r4)     // Catch: java.lang.Exception -> L36
                goto L3c
            L36:
                java.lang.String r4 = r3.f41203Y0
                r4 = 0
                r3.o0(r4)
            L3c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public ConsumptionOnlyActivity() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "ConsumptionOnlyActivity"
            r1.f41203Y0 = r0
            return
    }

    public static final void Z0(com.apple.android.music.common.activity.ConsumptionOnlyActivity r3, boolean r4) {
            boolean r0 = r3.isFinishing()
            if (r0 == 0) goto L7
            goto L31
        L7:
            r0 = 0
            r3.o0(r0)
            if (r4 == 0) goto L20
            android.content.Intent r4 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainActivity> r0 = com.apple.android.music.common.MainActivity.class
            r4.<init>(r3, r0)
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r4.addFlags(r0)
            r3.startActivity(r4)
            r3.finish()
            return
        L20:
            boolean r4 = r3.f41204Z0
            if (r4 != 0) goto L25
            goto L31
        L25:
            androidx.fragment.app.H r4 = r3.M()
            java.lang.String r1 = "b"
            androidx.fragment.app.o r4 = r4.E(r1)
            if (r4 == 0) goto L32
        L31:
            return
        L32:
            r3.f41204Z0 = r0
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 1
            r4.<init>(r0)
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            r1 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r1 = r3.getString(r1)
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.commerce.fragments.b$c r0 = I6.P.d(r4, r0)
            r1 = 2132018059(0x7f14038b, float:1.9674414E38)
            java.lang.String r1 = r3.getString(r1)
            r0.f40223a = r1
            r1 = 2132018058(0x7f14038a, float:1.9674412E38)
            java.lang.String r1 = r3.getString(r1)
            r0.f40224b = r1
            r0.f40225c = r4
            r3.l0(r0)
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final com.apple.android.music.common.views.Loader c0() {
            r1 = this;
            r0 = 2131361955(0x7f0a00a3, float:1.8343677E38)
            android.view.View r1 = r1.findViewById(r0)
            com.apple.android.music.common.views.Loader r1 = (com.apple.android.music.common.views.Loader) r1
            return r1
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void g0(com.apple.android.music.storeapi.model.Error r3) {
            r2 = this;
            super.g0(r3)
            r3 = 1
            r2.f41204Z0 = r3
            r2.o0(r3)
            androidx.lifecycle.x r3 = E.a.g(r2)
            com.apple.android.music.common.activity.ConsumptionOnlyActivity$a r0 = new com.apple.android.music.common.activity.ConsumptionOnlyActivity$a
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.y, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            r3 = 2131560374(0x7f0d07b6, float:1.8746118E38)
            r2.setContentView(r3)
            r3 = 2131364326(0x7f0a09e6, float:1.8348486E38)
            android.view.View r3 = r2.findViewById(r3)
            r0 = 8
            r3.setVisibility(r0)
            r3 = 2131362404(0x7f0a0264, float:1.8344588E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.activity.B r0 = new com.apple.android.music.common.activity.B
            r1 = 0
            r0.<init>(r2, r1)
            r3.setOnClickListener(r0)
            r3 = 2131363933(0x7f0a085d, float:1.8347689E38)
            android.view.View r0 = r2.findViewById(r3)
            com.apple.android.music.common.views.CustomTextButton r0 = (com.apple.android.music.common.views.CustomTextButton) r0
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CustomTextButton r3 = (com.apple.android.music.common.views.CustomTextButton) r3
            boolean r1 = A.b.g()
            if (r1 == 0) goto L3e
            r1 = 2132017488(0x7f140150, float:1.9673256E38)
            goto L41
        L3e:
            r1 = 2132019733(0x7f140a15, float:1.967781E38)
        L41:
            r3.setText(r1)
            com.apple.android.music.collection.mediaapi.fragment.a r3 = new com.apple.android.music.collection.mediaapi.fragment.a
            r1 = 1
            r3.<init>(r2, r1)
            r0.setOnClickListener(r3)
            r3 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            if (r3 == 0) goto L5e
            r0 = 2132018059(0x7f14038b, float:1.9674414E38)
            r3.setText(r0)
        L5e:
            r3 = 2131363702(0x7f0a0776, float:1.834722E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            if (r3 == 0) goto L6f
            r0 = 2132018057(0x7f140389, float:1.967441E38)
            r3.setText(r0)
        L6f:
            androidx.lifecycle.x r3 = E.a.g(r2)
            com.apple.android.music.common.activity.C r0 = new com.apple.android.music.common.activity.C
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
            r0 = this;
            super.onStart()
            r0.X()
            r0.S()
            return
    }

    @Override // com.apple.android.music.common.activity.y, com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStop() {
            r0 = this;
            r0.Y()
            super.onStop()
            return
    }
}
