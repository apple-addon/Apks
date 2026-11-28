package com.apple.android.music.common.coil;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.coil.ImageUtilKt$createFourUpImage$drawable$1", f = "ImageUtil.kt", l = {91}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super android.graphics.drawable.Drawable>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f41395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.String> f41396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f41398e;

    public j(int r1, int r2, android.content.Context r3, java.util.List r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f41395b = r3
            r0.f41396c = r4
            r0.f41397d = r1
            r0.f41398e = r2
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            com.apple.android.music.common.coil.j r0 = new com.apple.android.music.common.coil.j
            android.content.Context r3 = r6.f41395b
            java.util.List<java.lang.String> r4 = r6.f41396c
            int r1 = r6.f41397d
            int r2 = r6.f41398e
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super android.graphics.drawable.Drawable> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.coil.j r0 = (com.apple.android.music.common.coil.j) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f41394a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L43
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            i6.g$a r6 = new i6.g$a
            android.content.Context r1 = r5.f41395b
            r6.<init>(r1)
            java.util.List<java.lang.String> r3 = r5.f41396c
            java.lang.Object r3 = p042bi.v.d0(r3)
            r6.f59616c = r3
            int r3 = r5.f41397d
            int r4 = r5.f41398e
            r6.e(r3, r4)
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r6.l = r3
            i6.g r6 = r6.a()
            X5.g r1 = X5.a.a(r1)
            r5.f41394a = r2
            java.lang.Object r6 = r1.b(r6, r5)
            if (r6 != r0) goto L43
            return r0
        L43:
            i6.h r6 = (p178i6.h) r6
            android.graphics.drawable.Drawable r5 = r6.a()
            return r5
    }
}
