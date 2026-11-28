package p251m0;

/* JADX INFO: renamed from: m0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2", f = "PressDownGesture.kt", l = {31, 37}, m = "invokeSuspend", v = 1)
public final class C5423c extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p173i1.x f64679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f64680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f64681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0.A.b.a f64682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F7.v f64683e;

    public C5423c(m0.A.b.a r1, F7.v r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f64682d = r1
            r0.f64683e = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            m0.c r0 = new m0.c
            m0.A$b$a r1 = r2.f64682d
            F7.v r2 = r2.f64683e
            r0.<init>(r1, r2, r4)
            r0.f64681c = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            m0.c r0 = (p251m0.C5423c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f64680b
            F7.v r2 = r12.f64683e
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L29
            if (r1 == r3) goto L21
            if (r1 != r4) goto L19
            i1.x r1 = r12.f64679a
            java.lang.Object r3 = r12.f64681c
            i1.c r3 = (p173i1.InterfaceC5046c) r3
            p020ai.r.b(r13)
            goto L86
        L19:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L21:
            java.lang.Object r1 = r12.f64681c
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            p020ai.r.b(r13)
            goto L3d
        L29:
            p020ai.r.b(r13)
            java.lang.Object r13 = r12.f64681c
            r1 = r13
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            r12.f64681c = r1
            r12.f64680b = r3
            r13 = 0
            java.lang.Object r13 = O.n1.c(r1, r13, r12, r4)
            if (r13 != r0) goto L3d
            goto L85
        L3d:
            i1.x r13 = (p173i1.x) r13
            long r5 = r13.f59533c
            m0.A$b$a r3 = r12.f64682d
            m0.q r5 = r3.f64629a
            m1.A r6 = r5.q()
            if (r6 == 0) goto L52
            r7 = 0
            long r6 = r6.p(r7)
            goto L57
        L52:
            r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
        L57:
            U0.c r8 = new U0.c
            r8.<init>(r6)
            z0.C0 r6 = r5.f64753o
            r6.setValue(r8)
            boolean r3 = r3.f64630b
            if (r3 == 0) goto L68
            b0.F0 r6 = p024b0.F0.SelectionStart
            goto L6a
        L68:
            b0.F0 r6 = p024b0.F0.SelectionEnd
        L6a:
            long r7 = r5.o(r3)
            long r7 = p311p0.S.a(r7)
            r5.z(r6, r7)
            r3 = r1
            r1 = r13
        L77:
            r12.f64681c = r3
            r12.f64679a = r1
            r12.f64680b = r4
            i1.p r13 = p173i1.EnumC5059p.Main
            java.lang.Object r13 = r3.H1(r13, r12)
            if (r13 != r0) goto L86
        L85:
            return r0
        L86:
            i1.o r13 = (p173i1.C5058o) r13
            java.lang.Object r13 = r13.f59518a
            r5 = r13
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r6 = 0
        L92:
            if (r6 >= r5) goto Lac
            java.lang.Object r7 = r13.get(r6)
            i1.x r7 = (p173i1.x) r7
            long r8 = r7.f59531a
            long r10 = r1.f59531a
            boolean r8 = p173i1.w.a(r8, r10)
            if (r8 == 0) goto La9
            boolean r7 = r7.f59534d
            if (r7 == 0) goto La9
            goto L77
        La9:
            int r6 = r6 + 1
            goto L92
        Lac:
            r2.invoke()
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
