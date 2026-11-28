package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$initPreferencesUI$1", f = "AccountSettingsSubscriptionFragment.kt", l = {145}, m = "invokeSuspend")
public final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment f49173b;

    public b(com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings.fragment.b> r2) {
            r0 = this;
            r0.f49173b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.settings.fragment.b r1 = new com.apple.android.music.settings.fragment.b
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r0 = r0.f49173b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.settings.fragment.b r0 = (com.apple.android.music.settings.fragment.b) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f49172a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r12)
            goto L21
        Ld:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L15:
            p020ai.r.b(r12)
            r11.f49172a = r2
            java.io.Serializable r12 = com.apple.android.music.utils.I0.l(r11)
            if (r12 != r0) goto L21
            return r0
        L21:
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r11 = r11.f49173b
            java.lang.String r12 = r11.f49126b
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r12 = r11.f49131g
            if (r12 == 0) goto L2c
            r12.showDetailsForSubscription()
        L2c:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r12 = r11.f49131g
            r0 = 0
            if (r12 == 0) goto L36
            java.lang.String r12 = r12.showDetailsForSubscription()
            goto L37
        L36:
            r12 = r0
        L37:
            r1 = 0
            r3 = 2131364454(0x7f0a0a66, float:1.8348746E38)
            r4 = 8
            if (r12 != 0) goto L99
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r12 = r11.f49131g
            if (r12 == 0) goto L48
            java.util.List r12 = r12.subscriptionsList()
            goto L49
        L48:
            r12 = r0
        L49:
            java.util.Collection r12 = (java.util.Collection) r12
            if (r12 == 0) goto L99
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L54
            goto L99
        L54:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r12 = r11.f49131g
            if (r12 == 0) goto L5c
            java.util.List r0 = r12.subscriptionsList()
        L5c:
            kotlin.jvm.internal.l.d(r0)
            androidx.recyclerview.widget.RecyclerView r12 = r11.f49132h
            if (r12 == 0) goto L66
            r12.setVisibility(r1)
        L66:
            android.view.View r12 = r11.getView()
            if (r12 == 0) goto L75
            android.view.View r12 = r12.findViewById(r3)
            if (r12 == 0) goto L75
            r12.setVisibility(r4)
        L75:
            com.apple.android.music.common.views.NonScrollableListView r12 = r11.f49129e
            if (r12 == 0) goto L7c
            r12.setVisibility(r4)
        L7c:
            androidx.recyclerview.widget.RecyclerView r12 = r11.f49132h
            if (r12 == 0) goto L8b
            androidx.recyclerview.widget.LinearLayoutManager r3 = new androidx.recyclerview.widget.LinearLayoutManager
            r11.requireContext()
            r3.<init>(r2)
            r12.setLayoutManager(r3)
        L8b:
            androidx.recyclerview.widget.RecyclerView r12 = r11.f49132h
            if (r12 == 0) goto L29a
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$b r2 = new com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$b
            r2.<init>(r11, r0)
            r12.setAdapter(r2)
            goto L29a
        L99:
            androidx.recyclerview.widget.RecyclerView r12 = r11.f49132h
            if (r12 == 0) goto La0
            r12.setVisibility(r4)
        La0:
            android.view.View r12 = r11.getView()
            if (r12 == 0) goto Laf
            android.view.View r12 = r12.findViewById(r3)
            if (r12 == 0) goto Laf
            r12.setVisibility(r1)
        Laf:
            android.view.View r12 = r11.getView()
            if (r12 == 0) goto Lc1
            r3 = 2131362483(0x7f0a02b3, float:1.8344748E38)
            android.view.View r12 = r12.findViewById(r3)
            if (r12 == 0) goto Lc1
            r12.setVisibility(r1)
        Lc1:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r12 = r11.f49131g
            if (r12 == 0) goto Lca
            K7.a r12 = r12.getCurrentSubscriptionUIDetails()
            goto Lcb
        Lca:
            r12 = r0
        Lcb:
            if (r12 == 0) goto L189
            r12.toString()
            com.apple.android.music.common.views.CustomTextView r3 = r11.f49127c
            if (r3 == 0) goto Ld7
            r3.setVisibility(r1)
        Ld7:
            android.view.View r3 = r11.f49130f
            if (r3 == 0) goto Lde
            r3.setVisibility(r1)
        Lde:
            android.view.View r3 = r11.f49130f
            if (r3 == 0) goto Lea
            r5 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            android.view.View r3 = r3.findViewById(r5)
            goto Leb
        Lea:
            r3 = r0
        Leb:
            java.lang.String r5 = "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView"
            kotlin.jvm.internal.l.e(r3, r5)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            java.lang.String r6 = r12.f10696b
            r3.setText(r6)
            java.lang.String r3 = r12.f10697c
            r6 = 2131362537(0x7f0a02e9, float:1.8344857E38)
            if (r3 != 0) goto L10c
            android.view.View r3 = r11.f49130f
            if (r3 == 0) goto L120
            android.view.View r3 = r3.findViewById(r6)
            if (r3 == 0) goto L120
            r3.setVisibility(r4)
            goto L120
        L10c:
            android.view.View r3 = r11.f49130f
            if (r3 == 0) goto L115
            android.view.View r3 = r3.findViewById(r6)
            goto L116
        L115:
            r3 = r0
        L116:
            kotlin.jvm.internal.l.e(r3, r5)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            java.lang.String r7 = r12.f10697c
            r3.setText(r7)
        L120:
            android.view.View r3 = r11.getView()
            if (r3 == 0) goto L12e
            r7 = 2131364452(0x7f0a0a64, float:1.8348741E38)
            android.view.View r3 = r3.findViewById(r7)
            goto L12f
        L12e:
            r3 = r0
        L12f:
            java.lang.String r7 = r12.f10699e
            if (r7 == 0) goto L14a
            if (r3 == 0) goto L138
            r3.setVisibility(r1)
        L138:
            if (r3 == 0) goto L13f
            android.view.View r3 = r3.findViewById(r6)
            goto L140
        L13f:
            r3 = r0
        L140:
            kotlin.jvm.internal.l.e(r3, r5)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            java.lang.String r5 = r12.f10699e
            r3.setText(r5)
        L14a:
            android.view.View r3 = r11.f49130f
            if (r3 == 0) goto L158
            r5 = 2131364057(0x7f0a08d9, float:1.834794E38)
            android.view.View r3 = r3.findViewById(r5)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            goto L159
        L158:
            r3 = r0
        L159:
            java.lang.String r5 = r12.f10698d
            if (r5 == 0) goto L169
            if (r3 == 0) goto L162
            r3.setVisibility(r1)
        L162:
            if (r3 == 0) goto L169
            java.lang.String r5 = r12.f10698d
            r3.setText(r5)
        L169:
            android.view.View r3 = r11.f49130f
            if (r3 == 0) goto L177
            r5 = 2131364528(0x7f0a0ab0, float:1.8348896E38)
            android.view.View r3 = r3.findViewById(r5)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            goto L178
        L177:
            r3 = r0
        L178:
            java.lang.String r5 = r12.f10700f
            if (r5 == 0) goto L1b1
            if (r3 == 0) goto L181
            r3.setVisibility(r1)
        L181:
            if (r3 == 0) goto L1b1
            java.lang.String r12 = r12.f10700f
            r3.setText(r12)
            goto L1b1
        L189:
            androidx.fragment.app.t r5 = r11.requireActivity()
            java.lang.String r6 = "subscriptionoffers"
            java.lang.String r7 = "offers"
            r8 = 0
            java.lang.String r9 = "settings"
            r10 = 0
            android.content.Intent r12 = com.apple.android.music.utils.J0.e(r5, r6, r7, r8, r9, r10)
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r3 = r11.f49131g
            if (r3 == 0) goto L1b1
            com.apple.android.music.viewmodel.SingleLiveEventObservable r3 = r3.getStartIntentLiveData()
            if (r3 == 0) goto L1b1
            kotlin.Pair r5 = new kotlin.Pair
            r6 = 2332(0x91c, float:3.268E-42)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.<init>(r12, r6)
            r3.postValue(r5)
        L1b1:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r12 = r11.f49131g
            if (r12 == 0) goto L1ba
            kotlin.Pair r12 = r12.getOffersUIDetails()
            goto L1bb
        L1ba:
            r12 = r0
        L1bb:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r3 = r11.f49131g
            if (r3 == 0) goto L214
            boolean r3 = r3.showRenewalOptions()
            if (r3 != r2) goto L214
            if (r12 == 0) goto L214
            com.apple.android.music.common.views.CustomTextView r3 = r11.f49128d
            if (r3 == 0) goto L1ce
            r3.setVisibility(r1)
        L1ce:
            com.apple.android.music.common.views.CustomTextView r3 = r11.f49128d
            if (r3 == 0) goto L1e0
            java.lang.Object r5 = r12.component1()
            kotlin.jvm.internal.l.d(r5)
            K7.a r5 = (K7.a) r5
            java.lang.String r5 = r5.f10695a
            r3.setText(r5)
        L1e0:
            java.lang.Object r3 = r12.component1()
            if (r3 == 0) goto L214
            java.lang.Object r3 = r12.component2()
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L214
            Ja.b r3 = new Ja.b
            android.content.Context r5 = r11.requireContext()
            java.lang.Object r6 = r12.component2()
            java.util.List r6 = (java.util.List) r6
            r3.<init>(r5, r1, r6)
            com.apple.android.music.common.views.NonScrollableListView r5 = r11.f49129e
            if (r5 == 0) goto L208
            r5.setAdapter(r3)
        L208:
            com.apple.android.music.common.views.NonScrollableListView r3 = r11.f49129e
            if (r3 == 0) goto L214
            com.apple.android.music.settings.fragment.a r5 = new com.apple.android.music.settings.fragment.a
            r5.<init>(r12, r11)
            r3.setOnItemClickListener(r5)
        L214:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r12 = r11.f49131g
            if (r12 == 0) goto L21b
            r12.getCancelSubUIDetails()
        L21b:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r12 = r11.f49131g
            if (r12 == 0) goto L224
            K7.a r12 = r12.getCancelSubUIDetails()
            goto L225
        L224:
            r12 = r0
        L225:
            android.view.View r3 = r11.getView()
            if (r3 == 0) goto L235
            r5 = 2131364453(0x7f0a0a65, float:1.8348743E38)
            android.view.View r3 = r3.findViewById(r5)
            com.apple.android.music.common.views.CustomTextButton r3 = (com.apple.android.music.common.views.CustomTextButton) r3
            goto L236
        L235:
            r3 = r0
        L236:
            android.view.View r5 = r11.getView()
            if (r5 == 0) goto L246
            r6 = 2131364473(0x7f0a0a79, float:1.8348784E38)
            android.view.View r5 = r5.findViewById(r6)
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            goto L247
        L246:
            r5 = r0
        L247:
            if (r12 == 0) goto L24b
            java.lang.String r0 = r12.f10695a
        L24b:
            if (r0 != 0) goto L27e
            if (r3 == 0) goto L252
            r3.setVisibility(r4)
        L252:
            if (r5 == 0) goto L257
            r5.setVisibility(r1)
        L257:
            if (r5 == 0) goto L25c
            r5.setLinksClickable(r2)
        L25c:
            if (r12 == 0) goto L274
            java.lang.String r12 = r12.f10696b
            if (r12 == 0) goto L274
            if (r5 == 0) goto L274
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            android.text.Spanned r12 = android.text.Html.fromHtml(r12, r1)
            java.lang.String r0 = "null cannot be cast to non-null type android.text.Spannable"
            kotlin.jvm.internal.l.e(r12, r0)
            android.text.Spannable r12 = (android.text.Spannable) r12
            r5.setText(r12)
        L274:
            if (r5 == 0) goto L29a
            android.text.method.MovementMethod r12 = android.text.method.LinkMovementMethod.getInstance()
            r5.setMovementMethod(r12)
            goto L29a
        L27e:
            if (r5 == 0) goto L283
            r5.setVisibility(r4)
        L283:
            if (r3 == 0) goto L288
            r3.setVisibility(r1)
        L288:
            if (r3 == 0) goto L28f
            java.lang.String r12 = r12.f10695a
            r3.setText(r12)
        L28f:
            if (r3 == 0) goto L29a
            com.apple.android.music.collection.mediaapi.fragment.u r12 = new com.apple.android.music.collection.mediaapi.fragment.u
            r0 = 2
            r12.<init>(r11, r0)
            r3.setOnClickListener(r12)
        L29a:
            r11.showLoader(r1)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
