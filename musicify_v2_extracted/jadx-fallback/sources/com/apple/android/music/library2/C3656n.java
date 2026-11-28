package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library2.LibraryMediaEntityViewController$playRepresentativeAlbumContent$1", f = "LibraryMediaEntityViewController.kt", l = {113}, m = "invokeSuspend")
public final class C3656n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f44278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.C3655m f44279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.Album f44280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.C3654l f44281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f44282e;

    public C3656n(com.apple.android.music.library2.C3655m r1, com.apple.android.music.mediaapi.models.Album r2, com.apple.android.music.library2.C3654l r3, com.apple.android.music.common.activity.BaseActivity r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f44279b = r1
            r0.f44280c = r2
            r0.f44281d = r3
            r0.f44282e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.library2.n r0 = new com.apple.android.music.library2.n
            com.apple.android.music.library2.l r3 = r6.f44281d
            com.apple.android.music.common.activity.BaseActivity r4 = r6.f44282e
            com.apple.android.music.library2.m r1 = r6.f44279b
            com.apple.android.music.mediaapi.models.Album r2 = r6.f44280c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.library2.n r0 = (com.apple.android.music.library2.C3656n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f44278a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L27
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            com.apple.android.music.library2.m r5 = r4.f44279b
            com.apple.android.music.library2.LibraryViewModel r5 = r5.f44271a0
            r4.f44278a = r2
            com.apple.android.music.mediaapi.models.Album r1 = r4.f44280c
            java.lang.Object r5 = r5.queryRepresentativeAlbumContent$app_fuseRelease(r1, r4)
            if (r5 != r0) goto L27
            return r0
        L27:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            com.apple.android.music.library2.l r0 = r4.f44281d
            if (r5 != 0) goto L33
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r0.invoke(r4)
            goto L44
        L33:
            com.apple.android.music.common.r.h0(r5)
            r1 = 0
            android.util.Pair[] r2 = new android.util.Pair[r1]
            com.apple.android.music.common.activity.BaseActivity r4 = r4.f44282e
            r3 = 0
            com.apple.android.music.player.L0.t(r5, r4, r1, r3, r2)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r0.invoke(r4)
        L44:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
