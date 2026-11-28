package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$triggerGenerationCancelAnimationOnBackPressed$1", f = "PlaylistEditFragment.kt", l = {1383}, m = "invokeSuspend")
public final class D1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38717b;

    public D1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.D1> r2) {
            r0 = this;
            r0.f38717b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.collection.mediaapi.fragment.D1 r1 = new com.apple.android.music.collection.mediaapi.fragment.D1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r0.f38717b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.D1 r0 = (com.apple.android.music.collection.mediaapi.fragment.D1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f38716a
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = r5.f38717b
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r6)
            goto L2b
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            p020ai.r.b(r6)
            Ta.s r6 = Ta.C2393s.f21386a
            Ck.h0 r1 = new Ck.h0
            r4 = 4
            r1.<init>(r2, r4)
            r5.f38716a = r3
            java.lang.Object r5 = r6.d(r1, r5)
            if (r5 != r0) goto L2b
            return r0
        L2b:
            r2.finish()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
