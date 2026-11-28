package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1", f = "TextFieldCoreModifier.kt", l = {209, 210}, m = "invokeSuspend", v = 1)
public final class Q0 extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p233l0.P0 f63101b;

    public Q0(p233l0.P0 r1, kotlin.coroutines.Continuation<? super p233l0.Q0> r2) {
            r0 = this;
            r0.f63101b = r1
            r1 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r2) {
            r1 = this;
            l0.Q0 r0 = new l0.Q0
            l0.P0 r1 = r1.f63101b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            kotlin.coroutines.Continuation r0 = r0.create(r1)
            l0.Q0 r0 = (p233l0.Q0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f63100a
            r2 = 2
            r3 = 1
            l0.P0 r4 = r7.f63101b
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r8)
            goto L4d
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            p020ai.r.b(r8)
            goto L2c
        L1e:
            p020ai.r.b(r8)
            m0.q r8 = r4.f63080W
            r7.f63100a = r3
            kotlin.Unit r8 = r8.y()
            if (r8 != r0) goto L2c
            goto L4c
        L2c:
            p0.s r8 = r4.f63086c0
            if (r8 == 0) goto L4d
            m0.q r1 = r4.f63080W
            l0.m1 r1 = r1.f64740a
            k0.b r1 = r1.d()
            java.lang.CharSequence r1 = r1.f61738c
            m0.q r3 = r4.f63080W
            l0.m1 r3 = r3.f64740a
            k0.b r3 = r3.d()
            long r5 = r3.f61739d
            r7.f63100a = r2
            java.lang.Object r7 = r8.c(r1, r5, r7)
            if (r7 != r0) goto L4d
        L4c:
            return r0
        L4d:
            m0.q r7 = r4.f63080W
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            z0.C0 r7 = r7.f64759u
            r7.setValue(r8)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
