package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MetadataEnrichmentApplicator$debounceWithEnrichmentRequest$1", f = "MetadataEnrichmentApplicator.kt", l = {163}, m = "invokeSuspend")
public final class C3975x0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f47161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.C3886c f47162c;

    public C3975x0(com.apple.android.music.player.C3886c r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f47162c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player.x0 r0 = new com.apple.android.music.player.x0
            com.apple.android.music.player.c r1 = r1.f47162c
            r0.<init>(r1, r3)
            r0.f47161b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.x0 r0 = (com.apple.android.music.player.C3975x0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f47160a
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r0 = r5.f47161b
            Nj.G r0 = (Nj.G) r0
            p020ai.r.b(r6)
            goto L2e
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L19:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f47161b
            Nj.G r6 = (Nj.G) r6
            long r3 = com.apple.android.music.player.C3973w0.f47154b
            r5.f47161b = r6
            r5.f47160a = r2
            java.lang.Object r1 = Nj.S.c(r3, r5)
            if (r1 != r0) goto L2d
            return r0
        L2d:
            r0 = r6
        L2e:
            boolean r6 = Nj.H.g(r0)
            if (r6 == 0) goto L39
            com.apple.android.music.player.c r5 = r5.f47162c
            r5.invoke()
        L39:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
