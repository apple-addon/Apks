package com.apple.android.music.common.coil;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.coil.ImageDownloader$downloadImage$result$1", f = "ImageDownloader.kt", l = {52}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p178i6.h>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f41374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f41375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f41377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.coil.a f41378f;

    public d(android.content.Context r1, java.lang.String r2, int r3, int r4, com.apple.android.music.common.coil.a r5, kotlin.coroutines.Continuation r6) {
            r0 = this;
            r0.f41374b = r1
            r0.f41375c = r2
            r0.f41376d = r3
            r0.f41377e = r4
            r0.f41378f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.common.coil.d r0 = new com.apple.android.music.common.coil.d
            int r3 = r7.f41376d
            int r4 = r7.f41377e
            android.content.Context r1 = r7.f41374b
            java.lang.String r2 = r7.f41375c
            com.apple.android.music.common.coil.a r5 = r7.f41378f
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p178i6.h> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.coil.d r0 = (com.apple.android.music.common.coil.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f41373a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            return r5
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            i6.g$a r5 = new i6.g$a
            android.content.Context r1 = r4.f41374b
            r5.<init>(r1)
            java.lang.String r1 = r4.f41375c
            r5.f59616c = r1
            int r1 = r4.f41376d
            int r3 = r4.f41377e
            r5.e(r1, r3)
            r1 = 0
            r5.b(r1)
            r3 = 0
            r5.f59630r = r3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.f59629q = r1
            java.lang.String r1 = "coil_crop_code"
            i6.g.a.d(r5, r1, r3)
            com.apple.android.music.common.coil.a r1 = r4.f41378f
            java.lang.String r1 = r1.a()
            java.lang.String r3 = "coil_file_format"
            i6.g.a.d(r5, r3, r1)
            i6.g r5 = r5.a()
            X5.g r1 = com.apple.android.music.common.coil.f.a()
            r4.f41373a = r2
            java.lang.Object r4 = r1.b(r5, r4)
            if (r4 != r0) goto L58
            return r0
        L58:
            return r4
    }
}
