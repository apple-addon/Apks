package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.PinDialogKt$PinDialog$3$1", f = "PinDialog.kt", l = {122, 123, 125}, m = "invokeSuspend")
public final class S0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f50770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I.C1231c f50771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f50772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f50773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f50774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Float, I.C1255o> f50775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f50776h;

    public S0(boolean r1, I.C1231c<java.lang.Float, I.C1255o> r2, float r3, kotlin.coroutines.Continuation<? super com.apple.android.music.ui.modal.S0> r4) {
            r0 = this;
            r0.f50774f = r1
            r0.f50775g = r2
            r0.f50776h = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.ui.modal.S0 r3 = new com.apple.android.music.ui.modal.S0
            float r0 = r2.f50776h
            boolean r1 = r2.f50774f
            I.c<java.lang.Float, I.o> r2 = r2.f50775g
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.ui.modal.S0 r0 = (com.apple.android.music.ui.modal.S0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            r16 = this;
            r4 = r16
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r4.f50773e
            r7 = 3
            r8 = 50
            r9 = 1
            r10 = 0
            r11 = 2
            if (r0 == 0) goto L40
            if (r0 == r9) goto L30
            if (r0 == r11) goto L21
            if (r0 != r7) goto L19
            p020ai.r.b(r17)
            goto Lb7
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L21:
            int r0 = r4.f50770b
            float r1 = r4.f50772d
            int r2 = r4.f50769a
            I.c r3 = r4.f50771c
            p020ai.r.b(r17)
            r13 = r1
            r12 = r2
            goto L96
        L30:
            int r0 = r4.f50770b
            float r1 = r4.f50772d
            int r2 = r4.f50769a
            I.c r3 = r4.f50771c
            p020ai.r.b(r17)
            r14 = r0
            r13 = r1
            r12 = r2
            r0 = r3
            goto L71
        L40:
            p020ai.r.b(r17)
            boolean r0 = r4.f50774f
            if (r0 == 0) goto Lb7
            r0 = 4
            I.c<java.lang.Float, I.o> r1 = r4.f50775g
            float r2 = r4.f50776h
            r12 = r0
            r0 = r1
            r13 = r2
            r14 = r10
        L50:
            if (r14 >= r12) goto L9a
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r13)
            I.C r2 = I.D.f6597d
            I.R0 r2 = I.C1251m.f(r8, r10, r2, r11)
            r4.f50771c = r0
            r4.f50769a = r12
            r4.f50772d = r13
            r4.f50770b = r14
            r4.f50773e = r9
            r3 = 0
            r5 = 12
            java.lang.Object r1 = I.C1231c.c(r0, r1, r2, r3, r4, r5)
            if (r1 != r6) goto L71
            goto Lb6
        L71:
            float r1 = -r13
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            I.C r1 = I.D.f6597d
            I.R0 r1 = I.C1251m.f(r8, r10, r1, r11)
            r4.f50771c = r0
            r4.f50769a = r12
            r4.f50772d = r13
            r4.f50770b = r14
            r4.f50773e = r11
            r3 = 0
            r5 = 12
            r15 = r2
            r2 = r1
            r1 = r15
            java.lang.Object r1 = I.C1231c.c(r0, r1, r2, r3, r4, r5)
            if (r1 != r6) goto L94
            goto Lb6
        L94:
            r3 = r0
            r0 = r14
        L96:
            int r14 = r0 + 1
            r0 = r3
            goto L50
        L9a:
            java.lang.Float r1 = new java.lang.Float
            r0 = 0
            r1.<init>(r0)
            I.C r0 = I.D.f6597d
            I.R0 r2 = I.C1251m.f(r8, r10, r0, r11)
            r0 = 0
            r4.f50771c = r0
            r4.f50773e = r7
            r3 = 0
            r5 = 12
            I.c<java.lang.Float, I.o> r0 = r4.f50775g
            java.lang.Object r0 = I.C1231c.c(r0, r1, r2, r3, r4, r5)
            if (r0 != r6) goto Lb7
        Lb6:
            return r6
        Lb7:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
