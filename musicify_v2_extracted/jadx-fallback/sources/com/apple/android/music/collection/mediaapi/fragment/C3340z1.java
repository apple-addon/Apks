package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$getPlaylistEditMultiSelectActions$onPositionSelectedForDeletion$1$1$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
public final class C3340z1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p337q7.l, kotlin.Unit> f39338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f39340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f39341d;

    public C3340z1(int r1, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2, kotlin.coroutines.Continuation r3, p308oi.l r4, boolean r5) {
            r0 = this;
            r0.f39338a = r4
            r0.f39339b = r2
            r0.f39340c = r5
            r0.f39341d = r1
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.collection.mediaapi.fragment.z1 r0 = new com.apple.android.music.collection.mediaapi.fragment.z1
            boolean r5 = r6.f39340c
            int r1 = r6.f39341d
            oi.l<q7.l, kotlin.Unit> r4 = r6.f39338a
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = r6.f39339b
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
            com.apple.android.music.collection.mediaapi.fragment.z1 r0 = (com.apple.android.music.collection.mediaapi.fragment.C3340z1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            oi.l<q7.l, kotlin.Unit> r2 = r1.f39338a
            q7.l r0 = p337q7.l.NONE
            r2.invoke(r0)
            java.util.HashMap<java.lang.String, java.lang.String> r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = r1.f39339b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r2.A1()
            boolean r0 = r1.f39340c
            int r1 = r1.f39341d
            r2.selectTrackIndexForDeletion(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
