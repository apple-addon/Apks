package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$PlaylistEditView$5$4$1$1$2$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
public final class C3278e1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f39130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f39131b;

    public C3278e1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, p506z0.InterfaceC6996r0 r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.C3278e1> r3) {
            r0 = this;
            r0.f39130a = r1
            r0.f39131b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.collection.mediaapi.fragment.e1 r2 = new com.apple.android.music.collection.mediaapi.fragment.e1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r1.f39130a
            z0.r0 r1 = r1.f39131b
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.e1 r0 = (com.apple.android.music.collection.mediaapi.fragment.C3278e1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = r1.f39130a
            com.apple.android.music.ui.modal.O0 r2 = r2.showModalSheet()
            if (r2 == 0) goto L13
            z0.r0 r1 = r1.f39131b
            r2 = -1
            r1.f(r2)
        L13:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
