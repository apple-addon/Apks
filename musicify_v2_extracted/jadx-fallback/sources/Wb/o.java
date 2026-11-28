package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$3$1", f = "SwipeActionsContainer.kt", l = {88, 88}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Throwable f24932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Wb.A f24934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Wb.C2667a> f24935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Wb.C2667a> f24936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f24937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Wb.s f24938g;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsContainerKt$SwipeActionsContainer$3$1$1$1", f = "SwipeActionsContainer.kt", l = {90}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Wb.A f24940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Wb.s f24941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f24942d;

        public a(int r1, Wb.s r2, Wb.A r3, kotlin.coroutines.Continuation r4) {
                r0 = this;
                r0.f24940b = r3
                r0.f24941c = r2
                r0.f24942d = r1
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Wb.o$a r3 = new Wb.o$a
                Wb.s r0 = r2.f24941c
                int r1 = r2.f24942d
                Wb.A r2 = r2.f24940b
                r3.<init>(r1, r0, r2, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Wb.o$a r0 = (Wb.o.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f24939a
                Wb.A r2 = r8.f24940b
                int r3 = r8.f24942d
                Wb.s r4 = r8.f24941c
                r5 = 0
                r6 = 1
                z0.C0 r7 = r2.f24854k
                if (r1 == 0) goto L20
                if (r1 != r6) goto L18
                p020ai.r.b(r9)     // Catch: java.lang.Throwable -> L16
                goto L2c
            L16:
                r8 = move-exception
                goto L35
            L18:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L20:
                p020ai.r.b(r9)
                r8.f24939a = r6     // Catch: java.lang.Throwable -> L16
                java.lang.Object r8 = r2.h(r8)     // Catch: java.lang.Throwable -> L16
                if (r8 != r0) goto L2c
                return r0
            L2c:
                r7.setValue(r5)
                r4.a(r3)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L35:
                r7.setValue(r5)
                r4.a(r3)
                throw r8
        }
    }

    public o(Wb.A r1, java.util.List<Wb.C2667a> r2, java.util.List<Wb.C2667a> r3, int r4, Wb.s r5, kotlin.coroutines.Continuation<? super Wb.o> r6) {
            r0 = this;
            r0.f24934c = r1
            r0.f24935d = r2
            r0.f24936e = r3
            r0.f24937f = r4
            r0.f24938g = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            Wb.o r0 = new Wb.o
            int r4 = r7.f24937f
            Wb.s r5 = r7.f24938g
            Wb.A r1 = r7.f24934c
            java.util.List<Wb.a> r2 = r7.f24935d
            java.util.List<Wb.a> r3 = r7.f24936e
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Wb.o r0 = (Wb.o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f24933b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1b
            if (r1 == r2) goto L14
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L14:
            java.lang.Throwable r9 = r9.f24932a
            p020ai.r.b(r10)
            goto L88
        L1b:
            p020ai.r.b(r10)
            goto L89
        L20:
            p020ai.r.b(r10)
            Wb.A r10 = r9.f24934c
            z0.C0 r1 = r10.f24854k
            java.lang.Object r1 = r1.getValue()
            Wb.C r1 = (Wb.C) r1
            if (r1 == 0) goto L89
            java.lang.String r4 = "startActions"
            java.util.List<Wb.a> r5 = r9.f24935d
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "endActions"
            java.util.List<Wb.a> r6 = r9.f24936e
            kotlin.jvm.internal.l.g(r6, r4)
            Wb.C r4 = Wb.C.Start
            if (r1 != r4) goto L42
            goto L43
        L42:
            r5 = r6
        L43:
            r1.toString()
            int r6 = r9.f24937f
            Wb.s r7 = r9.f24938g
            r8 = 0
            if (r1 != r4) goto L54
            java.lang.Object r1 = p042bi.v.d0(r5)     // Catch: java.lang.Throwable -> L63
        L51:
            Wb.a r1 = (Wb.C2667a) r1     // Catch: java.lang.Throwable -> L63
            goto L59
        L54:
            java.lang.Object r1 = p042bi.v.m0(r5)     // Catch: java.lang.Throwable -> L63
            goto L51
        L59:
            if (r1 == 0) goto L65
            com.apple.android.music.player.j r1 = r1.f24861c     // Catch: java.lang.Throwable -> L63
            if (r1 == 0) goto L65
            r1.invoke()     // Catch: java.lang.Throwable -> L63
            goto L65
        L63:
            r1 = move-exception
            goto L75
        L65:
            Nj.C0 r1 = Nj.C0.f13560a
            Wb.o$a r2 = new Wb.o$a
            r2.<init>(r6, r7, r10, r8)
            r9.f24933b = r3
            java.lang.Object r9 = Nj.C1699g.f(r1, r2, r9)
            if (r9 != r0) goto L89
            goto L86
        L75:
            Nj.C0 r3 = Nj.C0.f13560a
            Wb.o$a r4 = new Wb.o$a
            r4.<init>(r6, r7, r10, r8)
            r9.f24932a = r1
            r9.f24933b = r2
            java.lang.Object r9 = Nj.C1699g.f(r3, r4, r9)
            if (r9 != r0) goto L87
        L86:
            return r0
        L87:
            r9 = r1
        L88:
            throw r9
        L89:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
