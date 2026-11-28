package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$onClickNextButton$saveSessionJob$1", f = "PlaylistEditFragment.kt", l = {1071}, m = "invokeSuspend")
public final class C1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38686b;

    public C1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f38686b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.collection.mediaapi.fragment.C1 r1 = new com.apple.android.music.collection.mediaapi.fragment.C1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r0.f38686b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.C1 r0 = (com.apple.android.music.collection.mediaapi.fragment.C1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f38685a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L2e
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            java.util.HashMap<java.lang.String, java.lang.String> r10 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r10 = r9.f38686b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r10.A1()
            r9.f38685a = r2
            r7 = 1
            r8 = 0
            r4 = 0
            r5 = 1
            r6 = r9
            java.lang.Object r9 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.savePlaylist$default(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L2e
            return r0
        L2e:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
