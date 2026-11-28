package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player2.VideoSeek10SecondsButtonKt$VideoSeek10SecondsButton$animateRotation$1$1$1", f = "VideoSeek10SecondsButton.kt", l = {42}, m = "invokeSuspend")
public final class C0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f47197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f47198c;

    public C0(I.C1231c r1, kotlin.coroutines.Continuation r2, boolean r3) {
            r0 = this;
            r0.f47197b = r1
            r0.f47198c = r3
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.player2.C0 r2 = new com.apple.android.music.player2.C0
            I.c<java.lang.Float, I.o> r0 = r1.f47197b
            boolean r1 = r1.f47198c
            r2.<init>(r0, r3, r1)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player2.C0 r0 = (com.apple.android.music.player2.C0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f47196a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r8)
            goto L4d
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L15:
            p020ai.r.b(r8)
            I.c<java.lang.Float, I.o> r1 = r7.f47197b
            z0.C0 r8 = r1.f6719e
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            boolean r3 = r7.f47198c
            if (r3 == 0) goto L2d
            r3 = 360(0x168, float:5.04E-43)
            goto L2f
        L2d:
            r3 = -360(0xfffffffffffffe98, float:NaN)
        L2f:
            float r3 = (float) r3
            float r8 = r8 + r3
            r3 = r2
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r8)
            r8 = 500(0x1f4, float:7.0E-43)
            r4 = 0
            r5 = 0
            r6 = 6
            I.R0 r8 = I.C1251m.f(r8, r5, r4, r6)
            r7.f47196a = r3
            r6 = 12
            r5 = r7
            r3 = r8
            java.lang.Object r7 = I.C1231c.c(r1, r2, r3, r4, r5, r6)
            if (r7 != r0) goto L4d
            return r0
        L4d:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
