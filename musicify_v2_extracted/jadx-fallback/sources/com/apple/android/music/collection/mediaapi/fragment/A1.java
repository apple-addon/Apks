package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$getPlaylistEditMultiSelectActions$updateSelectModeAtPosition$1$1$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
public final class A1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Boolean, kotlin.Unit> f38595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f38596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38598d;

    public A1(int r1, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2, kotlin.coroutines.Continuation r3, p308oi.l r4, boolean r5) {
            r0 = this;
            r0.f38595a = r4
            r0.f38596b = r5
            r0.f38597c = r2
            r0.f38598d = r1
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.collection.mediaapi.fragment.A1 r0 = new com.apple.android.music.collection.mediaapi.fragment.A1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = r6.f38597c
            int r1 = r6.f38598d
            oi.l<java.lang.Boolean, kotlin.Unit> r4 = r6.f38595a
            boolean r5 = r6.f38596b
            r3 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.A1 r0 = (com.apple.android.music.collection.mediaapi.fragment.A1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r3)
            boolean r3 = r2.f38596b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            oi.l<java.lang.Boolean, kotlin.Unit> r1 = r2.f38595a
            r1.invoke(r0)
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r2.f38597c
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.A1()
            int r2 = r2.f38598d
            r0.selectTrackIndexForDeletion(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
