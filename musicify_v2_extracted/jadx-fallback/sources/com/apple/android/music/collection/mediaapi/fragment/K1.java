package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K1 implements android.view.View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38769c;

    public /* synthetic */ K1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f38767a = r2
            r0.f38768b = r1
            r0.f38769c = r3
            r0.<init>()
            return
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(android.view.View r2, boolean r3) {
            r1 = this;
            java.lang.Object r2 = r1.f38769c
            java.lang.Object r0 = r1.f38768b
            int r1 = r1.f38767a
            switch(r1) {
                case 0: goto L18;
                default: goto L9;
            }
        L9:
            if (r3 == 0) goto L17
            com.apple.android.music.common.views.EmojiKeyboard r0 = (com.apple.android.music.common.views.EmojiKeyboard) r0
            q8.u3 r2 = (p338q8.AbstractC6140u3) r2
            r0.e1(r2)
            com.apple.android.music.common.views.CustomSearchView r1 = r2.f73605Y
            r1.clearFocus()
        L17:
            return
        L18:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            q8.R1 r0 = (p338q8.R1) r0
            com.apple.android.music.common.views.CustomSearchView r1 = r0.f70981b0
            java.lang.CharSequence r1 = r1.getQuery()
            java.util.Objects.toString(r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r1 = r2.B1()
            com.apple.android.music.common.views.CustomSearchView r0 = r0.f70981b0
            java.lang.CharSequence r0 = r0.getQuery()
            java.lang.String r0 = r0.toString()
            r1.setPlaylistSearchTerm(r0)
            if (r3 != 0) goto L3d
            r2.dismissKeyboard()
        L3d:
            return
    }
}
