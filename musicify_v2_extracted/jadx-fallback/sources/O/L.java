package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2", f = "DragGestureDetector.kt", l = {1026, 1048}, m = "invokeSuspend", v = 1)
public final class L extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p173i1.C5058o f13784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f13788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p173i1.x> f13789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p173i1.x> f13790g;

    public L(kotlin.jvm.internal.B r1, kotlin.jvm.internal.F<p173i1.x> r2, kotlin.jvm.internal.F<p173i1.x> r3, kotlin.coroutines.Continuation<? super O.L> r4) {
            r0 = this;
            r0.f13788e = r1
            r0.f13789f = r2
            r0.f13790g = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            O.L r0 = new O.L
            kotlin.jvm.internal.F<i1.x> r1 = r3.f13789f
            kotlin.jvm.internal.F<i1.x> r2 = r3.f13790g
            kotlin.jvm.internal.B r3 = r3.f13788e
            r0.<init>(r3, r1, r2, r5)
            r0.f13787d = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.L r0 = (O.L) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            r16 = this;
            r0 = r16
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13786c
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L32
            if (r2 == r3) goto L26
            if (r2 != r5) goto L1e
            int r2 = r0.f13785b
            i1.o r7 = r0.f13784a
            java.lang.Object r8 = r0.f13787d
            i1.c r8 = (p173i1.InterfaceC5046c) r8
            p020ai.r.b(r17)
            r6 = r17
            goto Lc1
        L1e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L26:
            int r2 = r0.f13785b
            java.lang.Object r7 = r0.f13787d
            i1.c r7 = (p173i1.InterfaceC5046c) r7
            p020ai.r.b(r17)
            r8 = r17
            goto L4f
        L32:
            p020ai.r.b(r17)
            java.lang.Object r2 = r0.f13787d
            i1.c r2 = (p173i1.InterfaceC5046c) r2
            r7 = r2
            r2 = 0
        L3b:
            if (r2 != 0) goto L148
            i1.p r8 = p173i1.EnumC5059p.Main
            r0.f13787d = r7
            r0.f13784a = r4
            r0.f13785b = r2
            r0.f13786c = r3
            java.lang.Object r8 = r7.H1(r8, r0)
            if (r8 != r1) goto L4f
            goto Lbd
        L4f:
            i1.o r8 = (p173i1.C5058o) r8
            java.lang.Object r9 = r8.f59518a
            r10 = r9
            java.util.Collection r10 = (java.util.Collection) r10
            int r10 = r10.size()
            r11 = 0
        L5b:
            if (r11 >= r10) goto L6d
            java.lang.Object r12 = r9.get(r11)
            i1.x r12 = (p173i1.x) r12
            boolean r12 = Oc.c.g(r12)
            if (r12 != 0) goto L6a
            goto L6e
        L6a:
            int r11 = r11 + 1
            goto L5b
        L6d:
            r2 = r3
        L6e:
            java.lang.Object r9 = r8.f59518a
            r10 = r9
            java.util.Collection r10 = (java.util.Collection) r10
            int r10 = r10.size()
            r11 = 0
        L78:
            if (r11 >= r10) goto La0
            java.lang.Object r12 = r9.get(r11)
            i1.x r12 = (p173i1.x) r12
            boolean r13 = r12.b()
            if (r13 != 0) goto L9c
            long r13 = r7.a()
            r17 = r7
            long r6 = r17.s0()
            boolean r6 = Oc.c.k(r12, r13, r6)
            if (r6 == 0) goto L97
            goto L9e
        L97:
            int r11 = r11 + 1
            r7 = r17
            goto L78
        L9c:
            r17 = r7
        L9e:
            r2 = r3
            goto La2
        La0:
            r17 = r7
        La2:
            int r6 = r8.f59520c
            if (r6 != r5) goto Lab
            kotlin.jvm.internal.B r2 = r0.f13788e
            r2.f62965a = r3
            r2 = r3
        Lab:
            i1.p r6 = p173i1.EnumC5059p.Final
            r7 = r17
            r0.f13787d = r7
            r0.f13784a = r8
            r0.f13785b = r2
            r0.f13786c = r5
            java.lang.Object r6 = r7.H1(r6, r0)
            if (r6 != r1) goto Lbe
        Lbd:
            return r1
        Lbe:
            r15 = r8
            r8 = r7
            r7 = r15
        Lc1:
            i1.o r6 = (p173i1.C5058o) r6
            java.lang.Object r6 = r6.f59518a
            r9 = r6
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r10 = 0
        Lcd:
            if (r10 >= r9) goto Le0
            java.lang.Object r11 = r6.get(r10)
            i1.x r11 = (p173i1.x) r11
            boolean r11 = r11.b()
            if (r11 == 0) goto Ldd
            r2 = r3
            goto Le0
        Ldd:
            int r10 = r10 + 1
            goto Lcd
        Le0:
            kotlin.jvm.internal.F<i1.x> r6 = r0.f13789f
            T r9 = r6.f62969a
            i1.x r9 = (p173i1.x) r9
            long r9 = r9.f59531a
            boolean r9 = O.S.h(r7, r9)
            kotlin.jvm.internal.F<i1.x> r10 = r0.f13790g
            java.lang.Object r7 = r7.f59518a
            if (r9 == 0) goto L119
            r9 = r7
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r11 = 0
        Lfa:
            if (r11 >= r9) goto L10b
            java.lang.Object r12 = r7.get(r11)
            r13 = r12
            i1.x r13 = (p173i1.x) r13
            boolean r13 = r13.f59534d
            if (r13 == 0) goto L108
            goto L10c
        L108:
            int r11 = r11 + 1
            goto Lfa
        L10b:
            r12 = r4
        L10c:
            i1.x r12 = (p173i1.x) r12
            if (r12 == 0) goto L115
            r6.f62969a = r12
            r10.f62969a = r12
            goto L142
        L115:
            r2 = r3
            r7 = r8
            goto L3b
        L119:
            r9 = r7
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r11 = 0
        L121:
            if (r11 >= r9) goto L13f
            java.lang.Object r12 = r7.get(r11)
            r13 = r12
            i1.x r13 = (p173i1.x) r13
            long r13 = r13.f59531a
            T r3 = r6.f62969a
            i1.x r3 = (p173i1.x) r3
            long r4 = r3.f59531a
            boolean r3 = p173i1.w.a(r13, r4)
            if (r3 == 0) goto L139
            goto L140
        L139:
            int r11 = r11 + 1
            r3 = 1
            r4 = 0
            r5 = 2
            goto L121
        L13f:
            r12 = 0
        L140:
            r10.f62969a = r12
        L142:
            r7 = r8
            r3 = 1
            r4 = 0
            r5 = 2
            goto L3b
        L148:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
