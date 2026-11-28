package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$ToolBar$8$1$1$1$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
public final class C3328v1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Boolean, kotlin.Unit> f39309b;

    public C3328v1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.C3328v1> r3) {
            r0 = this;
            r0.f39308a = r1
            r0.f39309b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.collection.mediaapi.fragment.v1 r2 = new com.apple.android.music.collection.mediaapi.fragment.v1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r1.f39308a
            oi.l<java.lang.Boolean, kotlin.Unit> r1 = r1.f39309b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.v1 r0 = (com.apple.android.music.collection.mediaapi.fragment.C3328v1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            java.util.HashMap<java.lang.String, java.lang.String> r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = r1.f39308a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r2.A1()
            r0.removeSelectedTracks()
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r2 = r2.y1()
            r2.resetPreviewState()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            oi.l<java.lang.Boolean, kotlin.Unit> r1 = r1.f39309b
            r1.invoke(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
