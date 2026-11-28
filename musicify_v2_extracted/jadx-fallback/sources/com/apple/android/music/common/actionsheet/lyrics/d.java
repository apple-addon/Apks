package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.DialogFragment f41067b;

    public /* synthetic */ d(androidx.fragment.app.DialogFragment r1, int r2) {
            r0 = this;
            r0.f41066a = r2
            r0.f41067b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f41066a
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            switch(r0) {
                case 0: goto L16;
                default: goto L7;
            }
        L7:
            kotlin.jvm.internal.l.d(r2)
            boolean r2 = r2.booleanValue()
            androidx.fragment.app.DialogFragment r1 = r1.f41067b
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r1 = (com.apple.android.music.settings.fragment.GiftCardRedeemDialog) r1
            r1.e1(r2)
            return
        L16:
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L23
            androidx.fragment.app.DialogFragment r1 = r1.f41067b
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment) r1
            com.apple.android.music.utils.ExtensionsKt.w(r1)
        L23:
            return
    }
}
