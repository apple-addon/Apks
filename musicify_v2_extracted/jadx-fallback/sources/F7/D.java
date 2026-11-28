package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$1", f = "CollectionLibraryStateMachine.kt", l = {204}, m = "invokeSuspend")
public final class D extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F7.C1128g f3968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.x f3969c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F7.x f3970a;

        public a(F7.x r1) {
                r0 = this;
                r0.<init>()
                r0.f3970a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
                r12 = this;
                java.util.List r13 = (java.util.List) r13
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                F7.x r14 = r12.f3970a
                r0 = 10
                int r0 = p042bi.p.A(r13, r0)
                int r0 = p042bi.G.n(r0)
                r1 = 16
                if (r0 >= r1) goto L15
                r0 = r1
            L15:
                java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                r1.<init>(r0)
                java.util.Iterator r13 = r13.iterator()
            L1e:
                boolean r0 = r13.hasNext()
                if (r0 == 0) goto La5
                java.lang.Object r0 = r13.next()
                D7.h r0 = (D7.h) r0
                D7.n r0 = r0.f2693c
                java.lang.String r0 = r0.f2711a
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r2 = r14.f4027b
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.getItemById(r0)
                if (r2 == 0) goto L44
                E7.g r3 = r14.f4028c
                r3.getClass()
                D7.o r3 = E7.g.b(r2)
                if (r3 != 0) goto L42
                goto L44
            L42:
                r5 = r3
                goto L47
            L44:
                D7.o$c r3 = D7.o.c.f2730b
                goto L42
            L47:
                com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r3 = r14.f4027b
                boolean r3 = r3.hasNetworkConnection()
                r4 = 1
                if (r3 != 0) goto L5f
                D7.o$b r3 = D7.o.f2721a
                r3.getClass()
                D7.o$a r3 = D7.o.b.f2728f
                boolean r3 = kotlin.jvm.internal.l.c(r5, r3)
                if (r3 != 0) goto L5f
                r10 = r4
                goto L61
            L5f:
                r3 = 0
                r10 = r3
            L61:
                boolean r8 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r2)
                if (r2 == 0) goto L6b
                boolean r4 = r2.isAvailable()
            L6b:
                r9 = r4
                F7.K r2 = r14.f4030e
                r2.getClass()
                Qj.y0 r2 = r2.f3987a
                java.lang.Object r2 = r2.getValue()
                Jj.a r2 = (Jj.a) r2
                java.lang.Object r2 = r2.get(r0)
                r4 = r2
                D7.u$a r4 = (D7.u.a) r4
                if (r4 == 0) goto L8a
                r7 = 0
                r11 = 6
                r6 = 0
                D7.u$a r2 = D7.u.a.a(r4, r5, r6, r7, r8, r9, r10, r11)
                goto L93
            L8a:
                boolean r7 = r14.f4032g
                D7.u$a r4 = new D7.u$a
                r6 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10)
                r2 = r4
            L93:
                kotlin.Pair r3 = new kotlin.Pair
                r3.<init>(r0, r2)
                java.lang.Object r0 = r3.getFirst()
                java.lang.Object r2 = r3.getSecond()
                r1.put(r0, r2)
                goto L1e
            La5:
                F7.x r12 = r12.f3970a
                F7.K r12 = r12.f4030e
                r12.getClass()
                Qj.y0 r12 = r12.f3987a
            Lae:
                java.lang.Object r13 = r12.getValue()
                r14 = r13
                Jj.a r14 = (Jj.a) r14
                Jj.a$a r14 = r14.r()
                r0 = r14
                bi.h r0 = (p042bi.AbstractC3144h) r0
                java.util.Set r0 = r0.b()
                java.util.Set r2 = r1.keySet()
                java.util.Collection r2 = (java.util.Collection) r2
                r0.retainAll(r2)
                java.util.Set r0 = r1.entrySet()
                java.util.Iterator r0 = r0.iterator()
            Ld1:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto Lf7
                java.lang.Object r2 = r0.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r3 = r2.getKey()
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object r2 = r2.getValue()
                D7.u$a r2 = (D7.u.a) r2
                java.lang.Object r4 = r14.get(r3)
                boolean r4 = kotlin.jvm.internal.l.c(r4, r2)
                if (r4 != 0) goto Ld1
                r14.put(r3, r2)
                goto Ld1
            Lf7:
                Jj.a r14 = r14.build()
                boolean r13 = r12.compareAndSet(r13, r14)
                if (r13 == 0) goto Lae
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    public D(F7.C1128g r1, F7.x r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f3968b = r1
            r0.f3969c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            F7.D r2 = new F7.D
            F7.g r0 = r1.f3968b
            F7.x r1 = r1.f3969c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            F7.D r0 = (F7.D) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f3967a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r5)
            goto L32
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L15:
            p020ai.r.b(r5)
            F7.g r5 = r4.f3968b
            java.lang.Object r5 = r5.f3999b
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r5 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r5
            Qj.g r5 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.k(r5)
            F7.D$a r1 = new F7.D$a
            F7.x r3 = r4.f3969c
            r1.<init>(r3)
            r4.f3967a = r2
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L32
            return r0
        L32:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
