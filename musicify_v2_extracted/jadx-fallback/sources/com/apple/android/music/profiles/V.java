package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class V implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f47676b;

    public /* synthetic */ V(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f47675a = r2
            r0.f47676b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r3) {
            r2 = this;
            java.lang.Object r0 = r2.f47676b
            int r2 = r2.f47675a
            switch(r2) {
                case 0: goto Ld;
                default: goto L7;
            }
        L7:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r0 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r0
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.a(r0, r3)
            return
        Ld:
            int r2 = com.apple.android.music.profiles.GenericProfileFragment.f47608y
            com.apple.android.music.profiles.GenericProfileFragment r0 = (com.apple.android.music.profiles.GenericProfileFragment) r0
            com.apple.android.music.profiles.GenericProfileViewModel r2 = r0.getVm()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getData()
            r3 = 0
            if (r2 == 0) goto L27
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L27
            java.lang.String r2 = r2.getClassicalUrl()
            goto L28
        L27:
            r2 = r3
        L28:
            if (r2 == 0) goto L43
            k7.e r1 = r0.f47618k
            if (r1 == 0) goto L3d
            android.content.Context r3 = r0.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            k7.c r0 = p220k7.c.BUTTON
            r1.e(r3, r2, r0)
            goto L43
        L3d:
            java.lang.String r2 = "classicalHelper"
            kotlin.jvm.internal.l.m(r2)
            throw r3
        L43:
            return
    }
}
