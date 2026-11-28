package com.apple.android.music.common.coil;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpArtworkFromML$2$1", f = "ImageUtil.kt", l = {68}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p506z0.InterfaceC7000t0 f41384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<android.graphics.Bitmap> f41386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f41387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.util.List<java.lang.String>> f41388e;

    public h(android.content.Context r1, kotlin.coroutines.Continuation r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.f41386c = r3
            r0.f41387d = r1
            r0.f41388e = r4
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.common.coil.h r3 = new com.apple.android.music.common.coil.h
            z0.t0<java.util.List<java.lang.String>> r0 = r2.f41388e
            z0.t0<android.graphics.Bitmap> r1 = r2.f41386c
            android.content.Context r2 = r2.f41387d
            r3.<init>(r2, r4, r1, r0)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.coil.h r0 = (com.apple.android.music.common.coil.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f41385b
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            z0.t0 r4 = r4.f41384a
            p020ai.r.b(r5)
            goto L34
        Lf:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L17:
            p020ai.r.b(r5)
            z0.t0<java.util.List<java.lang.String>> r5 = r4.f41388e
            java.lang.Object r5 = r5.getValue()
            java.util.List r5 = (java.util.List) r5
            z0.t0<android.graphics.Bitmap> r1 = r4.f41386c
            r4.f41384a = r1
            r4.f41385b = r2
            android.content.Context r2 = r4.f41387d
            r3 = 500(0x1f4, float:7.0E-43)
            java.lang.Object r5 = com.apple.android.music.common.coil.ImageUtilKt.a(r2, r3, r3, r5, r4)
            if (r5 != r0) goto L33
            return r0
        L33:
            r4 = r1
        L34:
            r4.setValue(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
