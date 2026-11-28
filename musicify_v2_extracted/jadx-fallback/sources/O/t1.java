package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2", f = "TapGestureDetector.kt", l = {386, 409}, m = "invokeSuspend", v = 1)
public final class t1 extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p173i1.EnumC5059p f14258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<O.AbstractC1761l0> f14259d;

    public t1(p173i1.EnumC5059p r1, kotlin.jvm.internal.F<O.AbstractC1761l0> r2, kotlin.coroutines.Continuation<? super O.t1> r3) {
            r0 = this;
            r0.f14258c = r1
            r0.f14259d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            O.t1 r0 = new O.t1
            i1.p r1 = r2.f14258c
            kotlin.jvm.internal.F<O.l0> r2 = r2.f14259d
            r0.<init>(r1, r2, r4)
            r0.f14257b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.t1 r0 = (O.t1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            r16 = this;
            r0 = r16
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f14256a
            kotlin.jvm.internal.F<O.l0> r3 = r0.f14259d
            r4 = 1
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L2e
            if (r2 == r4) goto L24
            if (r2 != r5) goto L1c
            java.lang.Object r2 = r0.f14257b
            i1.c r2 = (p173i1.InterfaceC5046c) r2
            p020ai.r.b(r17)
            r7 = r17
            goto La2
        L1c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L24:
            java.lang.Object r2 = r0.f14257b
            i1.c r2 = (p173i1.InterfaceC5046c) r2
            p020ai.r.b(r17)
            r7 = r17
            goto L42
        L2e:
            p020ai.r.b(r17)
            java.lang.Object r2 = r0.f14257b
            i1.c r2 = (p173i1.InterfaceC5046c) r2
        L35:
            r0.f14257b = r2
            r0.f14256a = r4
            i1.p r7 = r0.f14258c
            java.lang.Object r7 = r2.H1(r7, r0)
            if (r7 != r1) goto L42
            goto La1
        L42:
            i1.o r7 = (p173i1.C5058o) r7
            java.lang.Object r8 = r7.f59518a
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r10 = r6
        L4e:
            java.lang.Object r11 = r7.f59518a
            if (r10 >= r9) goto Lc7
            java.lang.Object r12 = r8.get(r10)
            i1.x r12 = (p173i1.x) r12
            boolean r12 = Oc.c.f(r12)
            if (r12 != 0) goto Lc4
            int r7 = r7.f59520c
            if (r7 != r5) goto L68
            O.l0$c r0 = O.AbstractC1761l0.c.f14080a
            r3.f62969a = r0
            goto Ld4
        L68:
            r7 = r11
            java.util.Collection r7 = (java.util.Collection) r7
            int r7 = r7.size()
            r8 = r6
        L70:
            if (r8 >= r7) goto L95
            java.lang.Object r9 = r11.get(r8)
            i1.x r9 = (p173i1.x) r9
            boolean r10 = r9.b()
            if (r10 != 0) goto L90
            long r12 = r2.a()
            long r14 = r2.s0()
            boolean r9 = Oc.c.k(r9, r12, r14)
            if (r9 == 0) goto L8d
            goto L90
        L8d:
            int r8 = r8 + 1
            goto L70
        L90:
            O.l0$a r0 = O.AbstractC1761l0.a.f14078a
            r3.f62969a = r0
            goto Ld4
        L95:
            i1.p r7 = p173i1.EnumC5059p.Final
            r0.f14257b = r2
            r0.f14256a = r5
            java.lang.Object r7 = r2.H1(r7, r0)
            if (r7 != r1) goto La2
        La1:
            return r1
        La2:
            i1.o r7 = (p173i1.C5058o) r7
            java.lang.Object r7 = r7.f59518a
            r8 = r7
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            r9 = r6
        Lae:
            if (r9 >= r8) goto L35
            java.lang.Object r10 = r7.get(r9)
            i1.x r10 = (p173i1.x) r10
            boolean r10 = r10.b()
            if (r10 == 0) goto Lc1
            O.l0$a r0 = O.AbstractC1761l0.a.f14078a
            r3.f62969a = r0
            goto Ld4
        Lc1:
            int r9 = r9 + 1
            goto Lae
        Lc4:
            int r10 = r10 + 1
            goto L4e
        Lc7:
            O.l0$b r0 = new O.l0$b
            java.lang.Object r1 = r11.get(r6)
            i1.x r1 = (p173i1.x) r1
            r0.<init>(r1)
            r3.f62969a = r0
        Ld4:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
