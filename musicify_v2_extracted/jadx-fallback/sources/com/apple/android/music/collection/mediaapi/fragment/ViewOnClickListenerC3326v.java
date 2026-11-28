package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3326v implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39306b;

    public /* synthetic */ ViewOnClickListenerC3326v(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39305a = r2
            r0.f39306b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r0 = r1.f39305a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            r2 = 54
            java.lang.Object r1 = r1.f39306b
            com.apple.android.music.common.MainContentActivity r1 = (com.apple.android.music.common.MainContentActivity) r1
            r1.A0(r2)
            return
        Lf:
            java.lang.Object r1 = r1.f39306b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController.g(r1, r2)
            return
    }
}
