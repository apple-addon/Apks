package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", f = "TapGestureDetector.kt", l = {227}, m = "invokeSuspend", v = 1)
public final class o1 extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super p173i1.x>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p173i1.x f14159d;

    public o1(p173i1.x r1, kotlin.coroutines.Continuation<? super O.o1> r2) {
            r0 = this;
            r0.f14159d = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            O.o1 r0 = new O.o1
            i1.x r1 = r1.f14159d
            r0.<init>(r1, r3)
            r0.f14158c = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super p173i1.x> r2) {
            r0 = this;
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.o1 r0 = (O.o1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f14157b
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.f14156a
            java.lang.Object r1 = r7.f14158c
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            p020ai.r.b(r8)
            goto L40
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f14158c
            i1.c r8 = (p173i1.InterfaceC5046c) r8
            i1.x r1 = r7.f14159d
            p1.p1 r3 = r8.getViewConfiguration()
            r3.getClass()
            r3 = 40
            long r5 = r1.f59532b
            long r3 = r3 + r5
            r1 = r8
        L31:
            r7.f14158c = r1
            r7.f14156a = r3
            r7.f14157b = r2
            r8 = 0
            r5 = 3
            java.lang.Object r8 = O.n1.c(r1, r8, r7, r5)
            if (r8 != r0) goto L40
            return r0
        L40:
            i1.x r8 = (p173i1.x) r8
            long r5 = r8.f59532b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L31
            return r8
    }
}
