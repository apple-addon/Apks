package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39616a;

    public /* synthetic */ d(int r1) {
            r0 = this;
            r0.f39616a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f39616a
            switch(r0) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            w0.A3 r0 = new w0.A3
            r0.<init>()
            return r0
        Lb:
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.d()
            return r0
    }
}
