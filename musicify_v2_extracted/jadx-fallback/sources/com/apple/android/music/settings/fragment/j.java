package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.fragment.e f49202a;

    public j(com.apple.android.music.settings.fragment.e r1) {
            r0 = this;
            r0.<init>()
            r0.f49202a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r1) {
            r0 = this;
            com.apple.android.music.settings.fragment.e r0 = r0.f49202a
            androidx.fragment.app.t r0 = r0.getActivity()
            boolean r1 = r0 instanceof com.apple.android.music.settings.activity.ManageDownloadedContentActivity
            if (r1 == 0) goto L1a
            androidx.fragment.app.H r1 = r0.M()
            boolean r1 = r1.Q()
            if (r1 == 0) goto L17
            int r0 = com.apple.android.music.settings.fragment.e.f49175Q
            return
        L17:
            r0.onBackPressed()
        L1a:
            return
    }
}
