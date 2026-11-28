package Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2", f = "BringIntoViewResponder.kt", l = {}, m = "invokeSuspend", v = 1)
public final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f26513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y.i f26514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p291o1.AbstractC5558d0 f26515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p391t1.b f26516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Y.g f26517e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1", f = "BringIntoViewResponder.kt", l = {183}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y.i f26519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p291o1.AbstractC5558d0 f26520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p391t1.b f26521d;

        /* JADX INFO: renamed from: Y.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C0285a extends kotlin.jvm.internal.C5267k implements p308oi.a<U0.d> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Y.i f26522a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p291o1.AbstractC5558d0 f26523b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p391t1.b f26524c;

            public C0285a(Y.i r7, p291o1.AbstractC5558d0 r8, p391t1.b r9) {
                    r6 = this;
                    r6.f26522a = r7
                    r6.f26523b = r8
                    r6.f26524c = r9
                    java.lang.Class<kotlin.jvm.internal.l$a> r2 = kotlin.jvm.internal.l.a.class
                    java.lang.String r3 = "localRect"
                    r1 = 0
                    java.lang.String r4 = "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;"
                    r5 = 0
                    r0 = r6
                    r0.<init>(r1, r2, r3, r4, r5)
                    return
            }

            @Override // p308oi.a
            public final U0.d invoke() {
                    r2 = this;
                    o1.d0 r0 = r2.f26523b
                    t1.b r1 = r2.f26524c
                    Y.i r2 = r2.f26522a
                    U0.d r2 = Y.i.r2(r2, r0, r1)
                    return r2
            }
        }

        public a(Y.i r1, p291o1.AbstractC5558d0 r2, p391t1.b r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f26519b = r1
                r0.f26520c = r2
                r0.f26521d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Y.h$a r3 = new Y.h$a
                o1.d0 r0 = r2.f26520c
                t1.b r1 = r2.f26521d
                Y.i r2 = r2.f26519b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y.h$a r0 = (Y.h.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f26518a
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Le
                p020ai.r.b(r12)
                goto Ldf
            Le:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L16:
                p020ai.r.b(r12)
                Y.i r12 = r11.f26519b
                O.w r3 = r12.f26528L
                Y.h$a$a r1 = new Y.h$a$a
                o1.d0 r4 = r11.f26520c
                t1.b r5 = r11.f26521d
                r1.<init>(r12, r4, r5)
                r11.f26518a = r2
                r3.getClass()
                java.lang.Object r12 = r1.invoke()
                r4 = r12
                U0.d r4 = (U0.d) r4
                if (r4 == 0) goto Lda
                r7 = 0
                r9 = 3
                r5 = 0
                boolean r12 = O.C1781w.s2(r3, r4, r5, r7, r9)
                if (r12 != 0) goto Lda
                Nj.l r12 = new Nj.l
                kotlin.coroutines.Continuation r11 = com.apple.android.music.library3.W.c(r11)
                r12.<init>(r2, r11)
                r12.s()
                O.w$a r11 = new O.w$a
                r11.<init>(r1, r12)
                O.s r4 = r3.f14281V
                r4.getClass()
                java.lang.Object r1 = r1.invoke()
                U0.d r1 = (U0.d) r1
                if (r1 != 0) goto L63
                kotlin.Unit r11 = kotlin.Unit.f62964a
                r12.resumeWith(r11)
                goto Lce
            L63:
                O.r r5 = new O.r
                r6 = 0
                r5.<init>(r4, r6, r11)
                r12.u(r5)
                B0.c<O.w$a> r4 = r4.f14231a
                int r5 = r4.f757c
                r6 = 0
                ui.f r5 = p425ui.j.n(r6, r5)
                int r7 = r5.f76976a
                int r5 = r5.f76977b
                if (r7 > r5) goto Lc2
            L7b:
                T[] r8 = r4.f755a
                r8 = r8[r5]
                O.w$a r8 = (O.C1781w.a) r8
                Y.h$a$a r8 = r8.f14285a
                java.lang.Object r8 = r8.invoke()
                U0.d r8 = (U0.d) r8
                if (r8 != 0) goto L8c
                goto Lbd
            L8c:
                U0.d r9 = r1.g(r8)
                boolean r10 = r9.equals(r1)
                if (r10 == 0) goto L9b
                int r5 = r5 + r2
                r4.d(r5, r11)
                goto Lc5
            L9b:
                boolean r8 = r9.equals(r8)
                if (r8 != 0) goto Lbd
                java.util.concurrent.CancellationException r8 = new java.util.concurrent.CancellationException
                java.lang.String r9 = "bringIntoView call interrupted by a newer, non-overlapping call"
                r8.<init>(r9)
                int r9 = r4.f757c
                int r9 = r9 - r2
                if (r9 > r5) goto Lbd
            Lad:
                T[] r10 = r4.f755a
                r10 = r10[r5]
                O.w$a r10 = (O.C1781w.a) r10
                Nj.l r10 = r10.f14286b
                r10.q(r8)
                if (r9 == r5) goto Lbd
                int r9 = r9 + 1
                goto Lad
            Lbd:
                if (r5 == r7) goto Lc2
                int r5 = r5 + (-1)
                goto L7b
            Lc2:
                r4.d(r6, r11)
            Lc5:
                boolean r11 = r3.f14284Y
                if (r11 != 0) goto Lce
                r1 = 0
                r3.t2(r1)
            Lce:
                java.lang.Object r11 = r12.r()
                fi.a r12 = p129fi.a.COROUTINE_SUSPENDED
                if (r11 != r12) goto Ld7
                goto Ldc
            Ld7:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                goto Ldc
            Lda:
                kotlin.Unit r11 = kotlin.Unit.f62964a
            Ldc:
                if (r11 != r0) goto Ldf
                return r0
            Ldf:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$2", f = "BringIntoViewResponder.kt", l = {191}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y.i f26526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Y.g f26527c;

        public b(Y.i r1, Y.g r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f26526b = r1
                r0.f26527c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Y.h$b r2 = new Y.h$b
                Y.g r0 = r1.f26527c
                Y.i r1 = r1.f26526b
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Y.h$b r0 = (Y.h.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f26525a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f26525a = r2
                Y.g r4 = r3.f26527c
                Y.i r1 = r3.f26526b
                java.lang.Object r3 = p391t1.c.a(r1, r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public h(Y.i r1, p291o1.AbstractC5558d0 r2, p391t1.b r3, Y.g r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f26514b = r1
            r0.f26515c = r2
            r0.f26516d = r3
            r0.f26517e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            Y.h r0 = new Y.h
            t1.b r3 = r6.f26516d
            Y.g r4 = r6.f26517e
            o1.d0 r2 = r6.f26515c
            Y.i r1 = r6.f26514b
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f26513a = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Y.h r0 = (Y.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f26513a
            Nj.G r6 = (Nj.G) r6
            Y.h$a r0 = new Y.h$a
            o1.d0 r1 = r5.f26515c
            t1.b r2 = r5.f26516d
            Y.i r3 = r5.f26514b
            r4 = 0
            r0.<init>(r3, r1, r2, r4)
            r1 = 3
            Nj.C1699g.c(r6, r4, r4, r0, r1)
            Y.h$b r0 = new Y.h$b
            Y.g r5 = r5.f26517e
            r0.<init>(r3, r5, r4)
            Nj.J0 r5 = Nj.C1699g.c(r6, r4, r4, r0, r1)
            return r5
    }
}
