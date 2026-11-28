package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollExtensionsKt$animateScrollBy$2", f = "ScrollExtensions.kt", l = {41}, m = "invokeSuspend", v = 1)
public final class K0 extends p150gi.i implements p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f13781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I.E f13782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f13783e;

    public K0(float r1, I.E r2, kotlin.jvm.internal.C r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f13781c = r1
            r0.f13782d = r2
            r0.f13783e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            O.K0 r0 = new O.K0
            kotlin.jvm.internal.C r1 = r3.f13783e
            float r2 = r3.f13781c
            I.E r3 = r3.f13782d
            r0.<init>(r2, r3, r1, r5)
            r0.f13780b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.O0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.O0 r1 = (O.O0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.K0 r0 = (O.K0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f13779a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r10)
            goto L33
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L15:
            p020ai.r.b(r10)
            java.lang.Object r10 = r9.f13780b
            O.O0 r10 = (O.O0) r10
            O.J0 r6 = new O.J0
            kotlin.jvm.internal.C r1 = r9.f13783e
            r6.<init>(r1, r10)
            r9.f13779a = r2
            I.E r5 = r9.f13782d
            r8 = 4
            r3 = 0
            float r4 = r9.f13781c
            r7 = r9
            java.lang.Object r9 = I.C1269v0.c(r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L33
            return r0
        L33:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
