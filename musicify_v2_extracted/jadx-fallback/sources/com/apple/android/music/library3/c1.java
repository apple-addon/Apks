package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library3.LibraryMainTabKt$offlineArtworkUrl$2", f = "LibraryMainTab.kt", l = {}, m = "invokeSuspend")
public final class c1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f44579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f44580c;

    public c1(com.apple.android.music.mediaapi.models.MediaEntity r1, android.content.Context r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.library3.c1> r4) {
            r0 = this;
            r0.f44578a = r1
            r0.f44579b = r2
            r0.f44580c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.library3.c1 r3 = new com.apple.android.music.library3.c1
            android.content.Context r0 = r2.f44579b
            java.lang.String r1 = r2.f44580c
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f44578a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.library3.c1 r0 = (com.apple.android.music.library3.c1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f44578a
            java.lang.Long r5 = r5.getPersistentId()
            r0 = 0
            if (r5 == 0) goto L14
            long r2 = r5.longValue()
            goto L15
        L14:
            r2 = r0
        L15:
            gc.d r5 = p144gc.d.d()
            r5.getClass()
            android.content.Context r5 = r4.f44579b
            boolean r5 = p144gc.d.f(r5)
            if (r5 != 0) goto L3b
            int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r5 == 0) goto L3b
            java.lang.String r4 = r4.f44580c
            boolean r4 = p179i7.a.k(r4)
            if (r4 != 0) goto L3b
            boolean r4 = p179i7.a.i(r2)
            if (r4 == 0) goto L3b
            java.lang.String r4 = p179i7.a.f(r2)
            return r4
        L3b:
            r4 = 0
            return r4
    }
}
