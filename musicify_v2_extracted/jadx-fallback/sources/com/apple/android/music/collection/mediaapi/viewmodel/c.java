package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39615a;

    public /* synthetic */ c(int r1) {
            r0 = this;
            r0.f39615a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r3 = r3.f39615a
            switch(r3) {
                case 0: goto L24;
                case 1: goto La;
                default: goto L5;
            }
        L5:
            java.util.List r3 = com.apple.android.music.replayinapp.ReplayRoomFragment.H1()
            return r3
        La:
            ja.c r3 = p202ja.C5107c.f60731a
            r3.getClass()
            ja.E0 r3 = p202ja.C5107c.f()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5107c.w
            Qj.g r3 = r3.c(r1, r0)
            Uj.d r1 = p202ja.C5107c.f60733b
            E5.c r2 = Qj.u0.a.f16218a
            Qj.l0 r3 = com.apple.android.music.library3.Q0.E(r3, r1, r2, r0)
            return r3
        L24:
            androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.k()
            return r3
    }
}
