package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39651a;

    public /* synthetic */ x(int r1) {
            r0 = this;
            r0.f39651a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f39651a
            switch(r0) {
                case 0: goto L1a;
                case 1: goto L15;
                case 2: goto L10;
                case 3: goto Ld;
                default: goto L5;
            }
        L5:
            r0 = 2131232652(0x7f08078c, float:1.808142E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        Ld:
            java.lang.String r0 = "Error loading social room"
            return r0
        L10:
            java.lang.String r0 = com.apple.android.music.profiles.AppleCuratorViewModel.g()
            return r0
        L15:
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.listennow.ListenNowViewModel.f()
            return r0
        L1a:
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }
}
