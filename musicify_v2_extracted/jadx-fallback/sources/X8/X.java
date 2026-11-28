package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class X implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25966d;

    public /* synthetic */ X(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f25963a = r2
            r0.f25965c = r3
            r0.f25966d = r4
            r0.f25964b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r5) {
            r4 = this;
            int r0 = r4.f25964b
            java.lang.Object r1 = r4.f25966d
            java.lang.Object r2 = r4.f25965c
            int r4 = r4.f25963a
            switch(r4) {
                case 0: goto L59;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r2 = (com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment) r2
            java.lang.String r4 = r2.f49126b
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment$b r1 = (com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment.b) r1
            java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> r4 = r1.f49135d
            java.lang.Object r4 = r4.get(r0)
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r4 = (com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail) r4
            r4.getSubscriptionId()
            android.content.Intent r4 = new android.content.Intent
            android.content.Context r5 = r2.requireContext()
            java.lang.Class<com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment> r3 = com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment.class
            r4.<init>(r5, r3)
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.util.List<com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail> r1 = r1.f49135d
            java.lang.Object r0 = r1.get(r0)
            com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail r0 = (com.apple.android.music.storeapi.model.responses.subscription.SubscriptionDetail) r0
            java.lang.String r0 = r0.getSubscriptionId()
            java.lang.String r1 = "show_subscription_detail"
            r5.putString(r1, r0)
            r4.putExtras(r5)
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r5 = r2.f49131g
            if (r5 == 0) goto L58
            com.apple.android.music.viewmodel.SingleLiveEventObservable r5 = r5.getStartIntentLiveData()
            if (r5 == 0) goto L58
            kotlin.Pair r0 = new kotlin.Pair
            r1 = 32
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r4, r1)
            r5.postValue(r0)
        L58:
            return
        L59:
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r2.getTitle()
            r2.getId()
            kotlin.jvm.internal.l.d(r5)
            com.apple.android.music.common.t0 r1 = (com.apple.android.music.common.C3492t0) r1
            r4 = 0
            r1.j(r2, r5, r0, r4)
            return
    }
}
