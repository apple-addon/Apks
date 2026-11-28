package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$1", f = "TextFieldSelectionManager.kt", l = {228, 230}, m = "invokeSuspend", v = 1)
public final class h0 extends p150gi.i implements p308oi.p<U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f67618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f67619c;

    public h0(p311p0.p0 r1, kotlin.coroutines.Continuation<? super p311p0.h0> r2) {
            r0 = this;
            r0.f67619c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            p0.h0 r0 = new p0.h0
            p0.p0 r1 = r1.f67619c
            r0.<init>(r1, r3)
            U0.c r2 = (U0.c) r2
            long r1 = r2.f21743a
            r0.f67618b = r1
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(U0.c r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            U0.c r3 = (U0.c) r3
            long r0 = r3.f21743a
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            p0.h0 r3 = new p0.h0
            p0.p0 r2 = r2.f67619c
            r3.<init>(r2, r4)
            r3.f67618b = r0
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r2 = r3.invokeSuspend(r2)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f67617a
            p0.p0 r2 = r7.f67619c
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r8)
            goto L4f
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            p020ai.r.b(r8)
            goto L2e
        L1e:
            p020ai.r.b(r8)
            long r5 = r7.f67618b
            r7.f67618b = r5
            r7.f67617a = r4
            java.lang.Object r8 = r2.s(r7)
            if (r8 != r0) goto L2e
            goto L4e
        L2e:
            kotlin.Pair r8 = p311p0.p0.a(r2)
            if (r8 == 0) goto L4f
            java.lang.Object r1 = r8.component1()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r8 = r8.component2()
            z1.W r8 = (p507z1.W) r8
            long r4 = r8.f86329a
            p0.s r8 = r2.f67667j
            if (r8 == 0) goto L4f
            r7.f67617a = r3
            java.lang.Object r7 = r8.a(r1, r4, r7)
            if (r7 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
