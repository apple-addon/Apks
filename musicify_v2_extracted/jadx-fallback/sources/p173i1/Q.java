package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1", f = "SuspendingPointerInputFilter.kt", l = {882, 883}, m = "invokeSuspend", v = 1)
public final class Q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f59451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i1.T.a<java.lang.Object> f59452c;

    public Q(long r1, i1.T.a<java.lang.Object> r3, kotlin.coroutines.Continuation<? super p173i1.Q> r4) {
            r0 = this;
            r0.f59451b = r1
            r0.f59452c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            i1.Q r3 = new i1.Q
            long r0 = r2.f59451b
            i1.T$a<java.lang.Object> r2 = r2.f59452c
            r3.<init>(r0, r2, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            i1.Q r0 = (p173i1.Q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f59450a
            r2 = 8
            long r4 = r10.f59451b
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L20
            if (r1 == r7) goto L1c
            if (r1 != r6) goto L14
            p020ai.r.b(r11)
            goto L37
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1c:
            p020ai.r.b(r11)
            goto L2e
        L20:
            p020ai.r.b(r11)
            long r8 = r4 - r2
            r10.f59450a = r7
            java.lang.Object r11 = Nj.S.b(r8, r10)
            if (r11 != r0) goto L2e
            goto L36
        L2e:
            r10.f59450a = r6
            java.lang.Object r11 = Nj.S.b(r2, r10)
            if (r11 != r0) goto L37
        L36:
            return r0
        L37:
            i1.T$a<java.lang.Object> r10 = r10.f59452c
            Nj.l r10 = r10.f59469c
            if (r10 == 0) goto L49
            i1.q r11 = new i1.q
            r11.<init>(r4)
            ai.q$a r11 = p020ai.r.a(r11)
            r10.resumeWith(r11)
        L49:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
