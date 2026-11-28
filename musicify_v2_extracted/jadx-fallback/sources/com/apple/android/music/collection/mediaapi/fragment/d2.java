package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d2 implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f39121b;

    public /* synthetic */ d2(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f39120a = r2
            r0.f39121b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r4) {
            r3 = this;
            com.apple.android.music.common.BaseActivityFragment r0 = r3.f39121b
            int r3 = r3.f39120a
            switch(r3) {
                case 0: goto L3e;
                default: goto L7;
            }
        L7:
            com.apple.android.music.common.T0 r4 = (com.apple.android.music.common.T0) r4
            int r3 = com.apple.android.music.room.BaseMediaApiRoomFragment.f48552f
            com.apple.android.music.common.U0 r3 = r4.f40702a
            if (r3 != 0) goto L11
            r3 = -1
            goto L19
        L11:
            int[] r1 = com.apple.android.music.room.BaseMediaApiRoomFragment.a.f48558a
            int r3 = r3.ordinal()
            r3 = r1[r3]
        L19:
            r1 = 1
            if (r3 != r1) goto L38
            com.apple.android.music.room.BaseMediaApiRoomFragment r0 = (com.apple.android.music.room.BaseMediaApiRoomFragment) r0
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel r3 = r0.u1()
            androidx.lifecycle.H r3 = r3.getLiveResult()
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.common.T0 r3 = (com.apple.android.music.common.T0) r3
            if (r3 == 0) goto L3d
            T r4 = r4.f40704c
            java.util.Map r4 = (java.util.Map) r4
            T r3 = r3.f40704c
            r0.z1(r3, r4)
            goto L3d
        L38:
            com.apple.android.music.common.U0 r3 = r4.f40702a
            java.util.Objects.toString(r3)
        L3d:
            return
        L3e:
            java.util.Set r4 = (java.util.Set) r4
            java.util.HashMap<java.lang.String, java.lang.String> r3 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.f38999x
            java.lang.String r3 = "playlistWithItemToAdd"
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment) r0
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r3 = r0.s1()
            androidx.lifecycle.MutableLiveData r3 = r3.getSuggestedPlaylistResultLiveData()
            java.lang.Object r3 = r3.getValue()
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L6f
            com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel r1 = r0.s1()
            androidx.lifecycle.MutableLiveData r1 = r1.getLibraryUserPlaylistResultLiveData()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.collection.mediaapi.controller.SelectPlaylistPageController r0 = r0.f39001b
            if (r0 == 0) goto L6f
            r2 = 0
            r0.setData(r3, r1, r2, r4)
        L6f:
            return
    }
}
