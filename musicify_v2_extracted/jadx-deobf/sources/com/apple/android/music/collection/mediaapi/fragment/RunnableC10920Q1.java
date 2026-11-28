package com.apple.android.music.collection.mediaapi.fragment;

import com.google.firebase.messaging.FirebaseMessaging;
import p149Gj.C1708A;
import p452Ve.C7202l;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.Q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC10920Q1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40151a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40152b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f40153c;

    public /* synthetic */ RunnableC10920Q1(Object obj, int i10, Object obj2) {
        this.f40151a = i10;
        this.f40152b = obj;
        this.f40153c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f40153c;
        Object obj2 = this.f40152b;
        switch (this.f40151a) {
            case 0:
                String str = (String) obj2;
                PlaylistFragment playlistFragment = (PlaylistFragment) obj;
                if (str == null || C1708A.m2860Q(str)) {
                    PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                    playlistFragment.m15531B1().resetPlaylistSearchMode();
                    playlistFragment.m15539J1();
                } else {
                    PlaylistFragment.C10894a c10894a2 = PlaylistFragment.f40088g0;
                    playlistFragment.m15531B1().getPlaylistWithSearchTermData(str);
                }
                break;
            default:
                ((FirebaseMessaging) obj2).lambda$getToken$7((C7202l) obj);
                break;
        }
    }
}
