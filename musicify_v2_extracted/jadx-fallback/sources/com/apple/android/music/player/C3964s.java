package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3964s implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47066c;

    public /* synthetic */ C3964s(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f47064a = r2
            r0.f47065b = r1
            r0.f47066c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 0
            r1 = 0
            r2 = 3
            java.lang.Object r3 = r8.f47066c
            java.lang.Object r4 = r8.f47065b
            r5 = 1
            int r8 = r8.f47064a
            switch(r8) {
                case 0: goto Ldb;
                case 1: goto L43;
                default: goto Ld;
            }
        Ld:
            U.E r9 = (U.E) r9
            java.lang.String r8 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r9, r8)
            H0.h r8 = p263mc.C5497p.f65406a
            U.E.f(r9, r1, r8, r2)
            com.apple.android.music.library.fragments.M r8 = new com.apple.android.music.library.fragments.M
            r8.<init>(r5)
            java.util.List r4 = (java.util.List) r4
            int r0 = r4.size()
            mc.J$b r1 = new mc.J$b
            r1.<init>(r8, r4)
            mc.J$c r8 = new mc.J$c
            r8.<init>(r4)
            mc.J$d r2 = new mc.J$d
            mc.J r3 = (p263mc.J) r3
            r2.<init>(r4, r4, r3)
            H0.h r3 = new H0.h
            r4 = 2039820996(0x799532c4, float:9.683524E34)
            r3.<init>(r4, r2, r5)
            r9.b(r0, r1, r8, r3)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L43:
            kotlin.Pair r9 = (kotlin.Pair) r9
            int r8 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
            java.lang.Object r8 = r9.component1()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Object r9 = r9.component2()
            android.os.Bundle r9 = (android.os.Bundle) r9
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r4 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment) r4
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r6 = r4.f49280b
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r3 = (com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM) r3
            if (r3 != r6) goto Ld8
            r6 = 2
            if (r8 == r6) goto Ld2
            if (r8 == r2) goto Lad
            switch(r8) {
                case 103: goto La5;
                case 104: goto L9d;
                case 105: goto L69;
                default: goto L67;
            }
        L67:
            goto Ld5
        L69:
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r8 = r4.s1()
            r8.setLoading(r0)
            if (r9 != 0) goto L73
            goto Ld5
        L73:
            com.apple.android.music.ui.modal.a r8 = new com.apple.android.music.ui.modal.a
            java.lang.String r0 = "dialog_title"
            java.lang.String r0 = r9.getString(r0)
            if (r0 != 0) goto L89
            r0 = 2132018651(0x7f1405db, float:1.9675615E38)
            java.lang.String r0 = r4.getString(r0)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
        L89:
            java.lang.String r1 = "dialog_message"
            java.lang.String r9 = r9.getString(r1)
            F7.l r1 = new F7.l
            r2 = 8
            r1.<init>(r4, r2)
            r8.<init>(r0, r9, r1)
            r4.showAlertDialog(r8)
            goto Ld5
        L9d:
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r8 = r4.s1()
            r8.setLoading(r0)
            goto Ld5
        La5:
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r8 = r4.s1()
            r8.setLoading(r5)
            goto Ld5
        Lad:
            androidx.fragment.app.t r8 = r4.getActivity()
            boolean r9 = r8 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r9 == 0) goto Lb8
            r1 = r8
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
        Lb8:
            r2 = r1
            if (r2 != 0) goto Lbc
            goto Ld5
        Lbc:
            com.apple.android.music.utils.J0 r8 = new com.apple.android.music.utils.J0
            r8.<init>()
            r5 = 0
            r6 = 0
            java.lang.String r3 = "student"
            java.lang.String r4 = "offers"
            r7 = 0
            android.content.Intent r8 = com.apple.android.music.utils.J0.e(r2, r3, r4, r5, r6, r7)
            r9 = 1001(0x3e9, float:1.403E-42)
            r2.s0(r8, r9)
            goto Ld5
        Ld2:
            r3.loadSubscriptionData()
        Ld5:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            goto Lda
        Ld8:
            kotlin.Unit r8 = kotlin.Unit.f62964a
        Lda:
            return r8
        Ldb:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$e r9 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.e) r9
            if (r9 == 0) goto Lf4
            boolean r8 = r9.f47130h
            if (r8 != 0) goto Lf4
            com.apple.android.music.player.A$a r3 = (com.apple.android.music.player.A.a) r3
            int r8 = r3.c()
            com.apple.android.music.player.A r4 = (com.apple.android.music.player.A) r4
            int r8 = r4.F(r8, r5)
            int r9 = r9.f47123a
            if (r9 != r8) goto Lf4
            r0 = r5
        Lf4:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
            return r8
    }
}
