package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Q1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38979c;

    public /* synthetic */ Q1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f38977a = r2
            r0.f38978b = r1
            r0.f38979c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.Object r0 = r2.f38979c
            java.lang.Object r1 = r2.f38978b
            int r2 = r2.f38977a
            switch(r2) {
                case 0: goto L11;
                default: goto L9;
            }
        L9:
            com.google.firebase.messaging.FirebaseMessaging r1 = (com.google.firebase.messaging.FirebaseMessaging) r1
            Ve.l r0 = (Ve.l) r0
            com.google.firebase.messaging.FirebaseMessaging.d(r1, r0)
            return
        L11:
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r0
            if (r1 == 0) goto L28
            boolean r2 = Gj.A.Q(r1)
            if (r2 == 0) goto L1e
            goto L28
        L1e:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r0.B1()
            r2.getPlaylistWithSearchTermData(r1)
            goto L34
        L28:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r0.B1()
            r2.resetPlaylistSearchMode()
            r0.J1()
        L34:
            return
    }
}
