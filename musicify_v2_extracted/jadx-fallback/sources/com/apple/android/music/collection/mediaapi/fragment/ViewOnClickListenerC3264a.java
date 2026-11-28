package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3264a implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39077b;

    public /* synthetic */ ViewOnClickListenerC3264a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39076a = r2
            r0.f39077b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            int r0 = r2.f39076a
            switch(r0) {
                case 0: goto L3a;
                case 1: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f39077b
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r2 = (com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment) r2
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment.v1(r2, r3)
            return
        Ld:
            java.lang.Object r2 = r2.f39077b
            com.apple.android.music.common.activity.ConsumptionOnlyActivity r2 = (com.apple.android.music.common.activity.ConsumptionOnlyActivity) r2
            boolean r3 = A.b.g()
            r0 = 0
            if (r3 == 0) goto L31
            com.apple.android.music.common.views.Loader r3 = r2.c0()
            if (r3 == 0) goto L22
            r1 = 1
            r3.e(r1)
        L22:
            androidx.lifecycle.x r2 = E.a.g(r2)
            com.apple.android.music.common.activity.E r3 = new com.apple.android.music.common.activity.E
            r1 = 2
            r3.<init>(r1, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            goto L39
        L31:
            com.apple.android.music.utils.StoreListener$c r2 = new com.apple.android.music.utils.StoreListener$c
            r2.<init>(r0)
            com.apple.android.music.utils.StoreListener.c(r2)
        L39:
            return
        L3a:
            java.lang.Object r2 = r2.f39077b
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment) r2
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.x1(r2, r3)
            return
    }
}
