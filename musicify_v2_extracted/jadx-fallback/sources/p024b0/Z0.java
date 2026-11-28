package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", l = {}, m = "invokeSuspend", v = 1)
public final class Z0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f34442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p173i1.E f34443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p024b0.InterfaceC3024m1 f34444c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1", f = "LongPressTextDragObserver.kt", l = {67}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34445a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f34446b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p024b0.InterfaceC3024m1 f34447c;

        public a(p173i1.E r1, p024b0.InterfaceC3024m1 r2, kotlin.coroutines.Continuation<? super b0.Z0.a> r3) {
                r0 = this;
                r0.f34446b = r1
                r0.f34447c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                b0.Z0$a r2 = new b0.Z0$a
                i1.E r0 = r1.f34446b
                b0.m1 r1 = r1.f34447c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                b0.Z0$a r0 = (b0.Z0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f34445a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L30
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f34445a = r2
                b0.a1 r4 = new b0.a1
                r1 = 0
                b0.m1 r2 = r3.f34447c
                r4.<init>(r2, r1)
                i1.E r1 = r3.f34446b
                java.lang.Object r3 = O.C1755i0.b(r1, r4, r3)
                if (r3 != r0) goto L2b
                goto L2d
            L2b:
                kotlin.Unit r3 = kotlin.Unit.f62964a
            L2d:
                if (r3 != r0) goto L30
                return r0
            L30:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$2", f = "LongPressTextDragObserver.kt", l = {68}, m = "invokeSuspend", v = 1)
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p173i1.E f34449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p024b0.InterfaceC3024m1 f34450c;

        public b(p173i1.E r1, p024b0.InterfaceC3024m1 r2, kotlin.coroutines.Continuation<? super b0.Z0.b> r3) {
                r0 = this;
                r0.f34449b = r1
                r0.f34450c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                b0.Z0$b r2 = new b0.Z0$b
                i1.E r0 = r1.f34449b
                b0.m1 r1 = r1.f34450c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                b0.Z0$b r0 = (b0.Z0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f34448a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L40
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                r7.f34448a = r2
                Sb.J4 r2 = new Sb.J4
                b0.m1 r8 = r7.f34450c
                r1 = 2
                r2.<init>(r8, r1)
                Ck.V r3 = new Ck.V
                r3.<init>(r8, r1)
                Sa.r r4 = new Sa.r
                r4.<init>(r8, r1)
                b0.Y0 r5 = new b0.Y0
                r5.<init>(r8)
                i1.E r1 = r7.f34449b
                r6 = r7
                java.lang.Object r7 = O.S.e(r1, r2, r3, r4, r5, r6)
                if (r7 != r0) goto L3b
                goto L3d
            L3b:
                kotlin.Unit r7 = kotlin.Unit.f62964a
            L3d:
                if (r7 != r0) goto L40
                return r0
            L40:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public Z0(p173i1.E r1, p024b0.InterfaceC3024m1 r2, kotlin.coroutines.Continuation<? super p024b0.Z0> r3) {
            r0 = this;
            r0.f34443b = r1
            r0.f34444c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            b0.Z0 r0 = new b0.Z0
            i1.E r1 = r2.f34443b
            b0.m1 r2 = r2.f34444c
            r0.<init>(r1, r2, r4)
            r0.f34442a = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b0.Z0 r0 = (p024b0.Z0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f34442a
            Nj.G r6 = (Nj.G) r6
            Nj.I r0 = Nj.I.UNDISPATCHED
            b0.Z0$a r1 = new b0.Z0$a
            i1.E r2 = r5.f34443b
            b0.m1 r5 = r5.f34444c
            r3 = 0
            r1.<init>(r2, r5, r3)
            r4 = 1
            Nj.C1699g.c(r6, r3, r0, r1, r4)
            b0.Z0$b r1 = new b0.Z0$b
            r1.<init>(r2, r5, r3)
            Nj.J0 r5 = Nj.C1699g.c(r6, r3, r0, r1, r4)
            return r5
    }
}
