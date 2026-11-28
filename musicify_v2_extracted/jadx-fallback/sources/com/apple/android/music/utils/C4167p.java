package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.utils.AppUtil$zipAndSendFile$2", f = "AppUtil.kt", l = {1149, 1150}, m = "invokeSuspend")
public final class C4167p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f51370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f51371c;

    public C4167p(android.content.Context r1, java.lang.String r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f51370b = r2
            r0.f51371c = r1
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.utils.p r2 = new com.apple.android.music.utils.p
            java.lang.String r0 = r1.f51370b
            android.content.Context r1 = r1.f51371c
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.utils.p r0 = (com.apple.android.music.utils.C4167p) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f51369a
            android.content.Context r2 = r6.f51371c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L1f
            if (r1 == r5) goto L1b
            if (r1 != r4) goto L13
            p020ai.r.b(r7)
            goto L5b
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1b:
            p020ai.r.b(r7)
            goto L3d
        L1f:
            p020ai.r.b(r7)
            com.apple.android.music.utils.i r7 = com.apple.android.music.utils.C4153i.f51285a
            r6.f51369a = r5
            r7.getClass()
            java.io.File r7 = r2.getExternalFilesDir(r3)
            kotlin.jvm.internal.l.d(r7)
            java.lang.String r7 = r7.getAbsolutePath()
            java.lang.String r1 = r6.f51370b
            java.lang.Object r7 = com.apple.android.music.utils.C4153i.F(r1, r7, r6)
            if (r7 != r0) goto L3d
            goto L5a
        L3d:
            java.lang.String r7 = (java.lang.String) r7
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a
            r6.f51369a = r4
            r1.getClass()
            Xj.c r1 = Nj.Y.f13596a
            Oj.e r1 = Uj.q.f22955a
            com.apple.android.music.utils.k r4 = new com.apple.android.music.utils.k
            r4.<init>(r2, r7, r3)
            java.lang.Object r6 = Nj.C1699g.f(r1, r4, r6)
            if (r6 != r0) goto L56
            goto L58
        L56:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L58:
            if (r6 != r0) goto L5b
        L5a:
            return r0
        L5b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
