package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3434z implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.R0.a f41140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41141c;

    public /* synthetic */ ViewOnClickListenerC3434z(com.apple.android.music.common.R0.a r1, java.lang.Object r2, int r3) {
            r0 = this;
            r0.f41139a = r3
            r0.f41140b = r1
            r0.f41141c = r2
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r0 = r1.f41139a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            kotlin.jvm.internal.l.d(r2)
            com.apple.android.music.common.R0$a r0 = r1.f41140b
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            java.lang.Object r1 = r1.f41141c
            com.apple.android.music.mediaapi.models.Recommendation r1 = (com.apple.android.music.mediaapi.models.Recommendation) r1
            r0.A(r1, r2)
            return
        L14:
            java.lang.Object r0 = r1.f41141c
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r0 = (com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel) r0
            com.apple.android.music.common.R0$a r1 = r1.f41140b
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.a(r1, r0, r2)
            return
    }
}
