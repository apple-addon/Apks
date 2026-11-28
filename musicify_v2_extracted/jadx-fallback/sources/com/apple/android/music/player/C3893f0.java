package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onGetSearchResult$1", f = "MediaSessionCallbacks.kt", l = {189}, m = "invokeSuspend")
public final class C3893f0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super J4.C1468u<Uf.E<p509z3.C7059w>>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f46422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J4.A1.a f46423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J4.A1.b f46424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f46425e;

    public C3893f0(java.lang.String r1, J4.A1.a r2, J4.A1.b r3, int r4, kotlin.coroutines.Continuation<? super com.apple.android.music.player.C3893f0> r5) {
            r0 = this;
            r0.f46422b = r1
            r0.f46423c = r2
            r0.f46424d = r3
            r0.f46425e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.player.f0 r0 = new com.apple.android.music.player.f0
            J4.A1$b r3 = r6.f46424d
            int r4 = r6.f46425e
            java.lang.String r1 = r6.f46422b
            J4.A1$a r2 = r6.f46423c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super J4.C1468u<Uf.E<p509z3.C7059w>>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.f0 r0 = (com.apple.android.music.player.C3893f0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r6.f46421a
            J4.A1$a r3 = r6.f46423c
            if (r2 == 0) goto L17
            if (r2 != r0) goto Lf
            p020ai.r.b(r7)
            goto L4b
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L17:
            p020ai.r.b(r7)
            r7 = 0
            if (r3 == 0) goto L20
            android.os.Bundle r2 = r3.f7985a
            goto L21
        L20:
            r2 = r7
        L21:
            r6.f46421a = r0
            Ea.b r4 = Ea.b.f3295a
            r4.getClass()
            if (r2 == 0) goto L3e
            Ea.b.l(r2)
            Ea.b$c$a r7 = Ea.b.c.Companion
            java.lang.String r5 = Ea.b.j(r2)
            if (r5 != 0) goto L37
            java.lang.String r5 = ""
        L37:
            r7.getClass()
            java.lang.String r7 = Ea.b.c.a.a(r5)
        L3e:
            java.lang.String r5 = r6.f46422b
            java.lang.String r2 = Ea.b.g(r5, r7, r2)
            java.lang.Object r7 = r4.m(r2, r7, r0, r6)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            r1 = 0
            if (r7 == 0) goto L58
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r7.getData()
            if (r2 == 0) goto L58
            int r2 = r2.length
            goto L59
        L58:
            r2 = r1
        L59:
            J4.A1$b r4 = r6.f46424d
            J4.G2 r4 = r4.f8937a
            java.lang.String r4 = r4.f8085i
            int r6 = r6.f46425e
            if (r2 <= r6) goto L64
            r2 = r6
        L64:
            if (r7 == 0) goto La4
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r7.getData()
            if (r6 == 0) goto La4
            ui.f r7 = p425ui.j.n(r1, r2)
            java.lang.String r2 = "indices"
            kotlin.jvm.internal.l.g(r7, r2)
            boolean r2 = r7.isEmpty()
            if (r2 == 0) goto L80
            java.lang.Object[] r6 = p242la.C5335f0.n(r6, r1, r1)
            goto L89
        L80:
            int r2 = r7.f76977b
            int r2 = r2 + r0
            int r7 = r7.f76976a
            java.lang.Object[] r6 = p242la.C5335f0.n(r6, r7, r2)
        L89:
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            int r2 = r6.length
            r7.<init>(r2)
            int r2 = r6.length
        L92:
            if (r1 >= r2) goto La6
            r4 = r6[r1]
            com.apple.android.music.player.P r5 = com.apple.android.music.player.P.f46089a
            r5.getClass()
            z3.w r4 = com.apple.android.music.player.P.d(r4)
            r7.add(r4)
            int r1 = r1 + r0
            goto L92
        La4:
            bi.x r7 = p042bi.x.f36258a
        La6:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.List r6 = p042bi.v.M0(r7)
            J4.u r6 = J4.C1468u.d(r6, r3)
            return r6
    }
}
