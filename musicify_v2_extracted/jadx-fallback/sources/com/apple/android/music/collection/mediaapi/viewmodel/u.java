package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39647b;

    public /* synthetic */ u(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39646a = r2
            r0.f39647b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = r10.f39647b
            int r10 = r10.f39646a
            switch(r10) {
                case 0: goto L7a;
                case 1: goto L70;
                default: goto L7;
            }
        L7:
            com.apple.android.mediaservices.utils.b r11 = (com.apple.android.mediaservices.utils.b) r11
            java.lang.String r10 = com.apple.android.music.common.actionsheet.S.f40853j
            com.apple.android.music.common.actionsheet.S r0 = (com.apple.android.music.common.actionsheet.S) r0
            if (r11 == 0) goto L6c
            boolean r10 = r11.b()
            if (r10 != 0) goto L6c
            java.lang.String[] r10 = r0.f40860e
            if (r10 != 0) goto L1d
            java.lang.String r10 = "story"
        L1b:
            r9 = r10
            goto L20
        L1d:
            java.lang.String r10 = "lyric"
            goto L1b
        L20:
            android.content.Context r1 = r0.requireContext()
            androidx.lifecycle.d0 r10 = r0.f40857b
            java.lang.Object r2 = r10.getValue()
            com.apple.android.music.common.actionsheet.ShareSheetViewModel r2 = (com.apple.android.music.common.actionsheet.ShareSheetViewModel) r2
            com.apple.android.music.model.CollectionItemView r2 = r2.getItemToShare()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.common.actionsheet.ShareSheetViewModel r10 = (com.apple.android.music.common.actionsheet.ShareSheetViewModel) r10
            com.apple.android.music.model.CollectionItemView r10 = r10.getShareOptionItem()
            com.apple.android.music.metrics.b r3 = com.apple.android.music.metrics.b.INSTANCE
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            if (r2 == 0) goto L4c
            java.lang.String r2 = com.apple.android.music.metrics.b.q(r2)
            java.lang.String r3 = "kind"
            r7.put(r3, r2)
        L4c:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.app
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHARE
            java.lang.String r4 = r10.getId()
            r8 = 0
            r5 = 0
            r6 = 0
            com.apple.android.music.metrics.b.u(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r10 = r11.a()     // Catch: android.content.ActivityNotFoundException -> L6c
            android.content.Intent r10 = (android.content.Intent) r10     // Catch: android.content.ActivityNotFoundException -> L6c
            r1 = 3434(0xd6a, float:4.812E-42)
            r0.startActivityForResult(r10, r1)     // Catch: android.content.ActivityNotFoundException -> L6c
            java.lang.Object r10 = r11.a()     // Catch: android.content.ActivityNotFoundException -> L6c
            java.util.Objects.toString(r10)     // Catch: android.content.ActivityNotFoundException -> L6c
        L6c:
            com.apple.android.music.utils.ExtensionsKt.w(r0)
            return
        L70:
            I7.b r11 = (I7.b) r11
            int r10 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            com.apple.android.music.commerce.activities.StoreBaseActivity r0 = (com.apple.android.music.commerce.activities.StoreBaseActivity) r0
            r0.h0(r11)
            return
        L7a:
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel) r0
            com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse r11 = (com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse) r11
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.d(r0, r11)
            return
    }
}
