package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.SeparatorsKt$insertEventSeparators$separatorState$1", f = "Separators.kt", l = {604}, m = "invokeSuspend")
public final class m0 extends p150gi.i implements p308oi.q<java.lang.Object, java.lang.Object, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f21021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E7.o f21022d;

    public m0(E7.o r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f21022d = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3, kotlin.coroutines.Continuation<java.lang.Object> r4) {
            r1 = this;
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            T4.m0 r0 = new T4.m0
            E7.o r1 = r1.f21022d
            r0.<init>(r1, r4)
            r0.f21020b = r2
            r0.f21021c = r3
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r1 = r0.invokeSuspend(r1)
            return r1
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f21019a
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
            java.lang.Object r5 = r4.f21020b
            java.lang.Object r1 = r4.f21021c
            r3 = 0
            r4.f21020b = r3
            r4.f21019a = r2
            E7.o r2 = r4.f21022d
            java.lang.Object r4 = r2.invoke(r5, r1, r4)
            if (r4 != r0) goto L2a
            return r0
        L2a:
            return r4
    }
}
