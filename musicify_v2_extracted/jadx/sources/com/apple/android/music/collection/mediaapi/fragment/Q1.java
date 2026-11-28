package com.apple.android.music.collection.mediaapi.fragment;

import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Q1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f38978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38979c;

    public /* synthetic */ Q1(Object obj, int i10, Object obj2) {
        this.f38977a = i10;
        this.f38978b = obj;
        this.f38979c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f38979c;
        Object obj2 = this.f38978b;
        switch (this.f38977a) {
            case 0:
                String str = (String) obj2;
                PlaylistFragment playlistFragment = (PlaylistFragment) obj;
                if (str == null || Gj.A.Q(str)) {
                    PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                    playlistFragment.B1().resetPlaylistSearchMode();
                    playlistFragment.J1();
                } else {
                    PlaylistFragment.a aVar2 = PlaylistFragment.f38916g0;
                    playlistFragment.B1().getPlaylistWithSearchTermData(str);
                }
                break;
            default:
                ((FirebaseMessaging) obj2).lambda$getToken$7((Ve.l) obj);
                break;
        }
    }
}
