package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3543h0 implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f42593c;

    public /* synthetic */ ViewOnClickListenerC3543h0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f42591a = r2
            r0.f42592b = r1
            r0.f42593c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r9) {
            r8 = this;
            r0 = 1
            java.lang.Object r1 = r8.f42593c
            java.lang.Object r2 = r8.f42592b
            int r8 = r8.f42591a
            switch(r8) {
                case 0: goto L12;
                default: goto La;
            }
        La:
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2 = (com.apple.android.music.collection.mediaapi.controller.PlaylistPageController) r2
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.d(r2, r1, r9)
            return
        L12:
            int r8 = com.apple.android.music.common.views.MultiTextRadioButtonV2.f42395x
            kotlin.jvm.internal.l.d(r9)
            com.apple.android.music.common.views.MultiTextRadioButtonV2 r2 = (com.apple.android.music.common.views.MultiTextRadioButtonV2) r2
            boolean r8 = r2.l
            if (r8 != 0) goto L1e
            goto L4c
        L1e:
            boolean r8 = r2.f42403h
            if (r8 != 0) goto L4c
            android.view.ViewParent r8 = r2.getParent()
            java.lang.String r3 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.l.e(r8, r3)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            int r3 = r8.getChildCount()
            r4 = 0
            r5 = r4
        L33:
            if (r5 >= r3) goto L4c
            android.view.View r6 = r8.getChildAt(r5)
            if (r6 == 0) goto L4a
            boolean r7 = r6 instanceof com.apple.android.music.common.views.MultiTextRadioButtonV2
            if (r7 == 0) goto L4a
            if (r9 != r6) goto L45
            r2.setChecked(r0)
            goto L4a
        L45:
            com.apple.android.music.common.views.MultiTextRadioButtonV2 r6 = (com.apple.android.music.common.views.MultiTextRadioButtonV2) r6
            r6.setChecked(r4)
        L4a:
            int r5 = r5 + r0
            goto L33
        L4c:
            android.view.View$OnClickListener r1 = (android.view.View.OnClickListener) r1
            kotlin.jvm.internal.l.d(r1)
            r1.onClick(r9)
            return
    }
}
