package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PagingDataPresenter$collectFrom$2$1$2", f = "PagingDataPresenter.kt", l = {141, 158, 170, 173, 225, 228}, m = "invokeSuspend")
public final class Z extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.C<java.lang.Object> f32671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.Y<java.lang.Object> f32672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.W<java.lang.Object> f32673d;

    public Z(androidx.paging.C<java.lang.Object> r1, androidx.paging.Y<java.lang.Object> r2, androidx.paging.W<java.lang.Object> r3, kotlin.coroutines.Continuation<? super androidx.paging.Z> r4) {
            r0 = this;
            r0.f32671b = r1
            r0.f32672c = r2
            r0.f32673d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.paging.Z r3 = new androidx.paging.Z
            androidx.paging.Y<java.lang.Object> r0 = r2.f32672c
            androidx.paging.W<java.lang.Object> r1 = r2.f32673d
            androidx.paging.C<java.lang.Object> r2 = r2.f32671b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.paging.Z r0 = (androidx.paging.Z) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f32670a
            r2 = 1
            r7 = 0
            switch(r1) {
                case 0: goto L2f;
                case 1: goto L29;
                case 2: goto L29;
                case 3: goto L23;
                case 4: goto L1d;
                case 5: goto L17;
                case 6: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L11:
            p020ai.r.b(r13)
            r9 = r12
            goto L1b3
        L17:
            p020ai.r.b(r13)
            r9 = r12
            goto L1a0
        L1d:
            p020ai.r.b(r13)
            r9 = r12
            goto Lca
        L23:
            p020ai.r.b(r13)
            r9 = r12
            goto Lb6
        L29:
            p020ai.r.b(r13)
            r9 = r12
            goto L1e4
        L2f:
            p020ai.r.b(r13)
            androidx.paging.C<java.lang.Object> r13 = r12.f32671b
            boolean r1 = r13 instanceof androidx.paging.C.d
            if (r1 == 0) goto L6d
            androidx.paging.Y<java.lang.Object> r3 = r12.f32672c
            androidx.paging.n0 r13 = new androidx.paging.n0
            androidx.paging.C<java.lang.Object> r1 = r12.f32671b
            androidx.paging.C$d r1 = (androidx.paging.C.d) r1
            java.util.List<T> r1 = r1.f32467a
            r13.<init>(r7, r1)
            java.util.List r4 = Bd.c.l(r13)
            androidx.paging.C<java.lang.Object> r13 = r12.f32671b
            androidx.paging.C$d r13 = (androidx.paging.C.d) r13
            r13.getClass()
            r13.getClass()
            r13.getClass()
            r13.getClass()
            androidx.paging.W<java.lang.Object> r13 = r12.f32673d
            androidx.paging.F$b r10 = r13.f32640c
            r12.f32670a = r2
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r11 = r12
            java.lang.Object r12 = androidx.paging.Y.a(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r9 = r11
            if (r12 != r0) goto L1e4
            goto L1b2
        L6d:
            r9 = r12
            boolean r12 = r13 instanceof androidx.paging.C.b
            if (r12 == 0) goto L99
            r1 = r13
            androidx.paging.C$b r1 = (androidx.paging.C.b) r1
            T4.D r3 = r1.f32459a
            T4.D r4 = T4.D.REFRESH
            if (r3 != r4) goto L99
            r3 = r1
            androidx.paging.Y<java.lang.Object> r1 = r9.f32672c
            java.util.List<androidx.paging.n0<T>> r2 = r3.f32460b
            r13 = r3
            int r3 = r13.f32461c
            int r4 = r13.f32462d
            androidx.paging.y r6 = r13.f32463e
            androidx.paging.y r7 = r13.f32464f
            androidx.paging.W<java.lang.Object> r12 = r9.f32673d
            androidx.paging.F$b r8 = r12.f32640c
            r12 = 2
            r9.f32670a = r12
            r5 = 1
            java.lang.Object r12 = androidx.paging.Y.a(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r12 != r0) goto L1e4
            goto L1b2
        L99:
            if (r12 == 0) goto L182
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            Qj.y0 r12 = r12.f32667j
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lb6
            r12 = 3
            r9.f32670a = r12
            java.lang.Object r12 = p221k8.V.f(r9)
            if (r12 != r0) goto Lb6
            goto L1b2
        Lb6:
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            androidx.paging.S<T> r13 = r12.f32661d
            androidx.paging.C<java.lang.Object> r1 = r9.f32671b
            r13.e(r1)
            r13 = 4
            r9.f32670a = r13
            kotlin.Unit r12 = r12.b()
            if (r12 != r0) goto Lca
            goto L1b2
        Lca:
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            androidx.paging.A r12 = r12.f32662e
            androidx.paging.C<java.lang.Object> r13 = r9.f32671b
            androidx.paging.C$b r13 = (androidx.paging.C.b) r13
            androidx.paging.y r0 = r13.f32463e
            androidx.paging.y r13 = r13.f32464f
            r12.d(r0, r13)
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            androidx.paging.A r12 = r12.f32662e
            Qj.l0 r12 = r12.f32445c
            Qj.j0 r12 = r12.f16135a
            java.lang.Object r12 = r12.getValue()
            T4.n r12 = (T4.C2364n) r12
            if (r12 == 0) goto Lec
            androidx.paging.y r12 = r12.f21026d
            goto Led
        Lec:
            r12 = 0
        Led:
            if (r12 == 0) goto L17a
            androidx.paging.x r13 = r12.f32880b
            boolean r13 = r13.f32874a
            androidx.paging.x r12 = r12.f32881c
            boolean r12 = r12.f32874a
            androidx.paging.C<java.lang.Object> r0 = r9.f32671b
            androidx.paging.C$b r0 = (androidx.paging.C.b) r0
            T4.D r1 = r0.f32459a
            T4.D r3 = T4.D.PREPEND
            if (r1 != r3) goto L103
            if (r13 != 0) goto L10a
        L103:
            T4.D r13 = T4.D.APPEND
            if (r1 != r13) goto L10c
            if (r12 != 0) goto L10a
            goto L10c
        L10a:
            r12 = r7
            goto L10d
        L10c:
            r12 = r2
        L10d:
            java.util.List<androidx.paging.n0<T>> r13 = r0.f32460b
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            boolean r0 = r13 instanceof java.util.Collection
            if (r0 == 0) goto L11f
            r0 = r13
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11f
            goto L138
        L11f:
            java.util.Iterator r13 = r13.iterator()
        L123:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L138
            java.lang.Object r0 = r13.next()
            androidx.paging.n0 r0 = (androidx.paging.n0) r0
            java.util.List<T> r0 = r0.f32827b
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L123
            r2 = r7
        L138:
            if (r12 != 0) goto L140
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            r12.f32665h = r7
            goto L1e4
        L140:
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            boolean r12 = r12.f32665h
            if (r12 != 0) goto L148
            if (r2 == 0) goto L1e4
        L148:
            if (r2 != 0) goto L168
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            int r12 = r12.f32666i
            androidx.paging.Y<java.lang.Object> r13 = r9.f32672c
            androidx.paging.S<T> r0 = r13.f32661d
            int r0 = r0.f32601c
            if (r12 < r0) goto L168
            int r12 = r13.f32666i
            androidx.paging.Y<java.lang.Object> r13 = r9.f32672c
            androidx.paging.S<T> r0 = r13.f32661d
            int r1 = r0.f32601c
            int r0 = r0.f32600b
            int r1 = r1 + r0
            if (r12 <= r1) goto L164
            goto L168
        L164:
            r13.f32665h = r7
            goto L1e4
        L168:
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            androidx.paging.F$b r13 = r12.f32659b
            if (r13 == 0) goto L1e4
            androidx.paging.S<T> r0 = r12.f32661d
            int r12 = r12.f32666i
            androidx.paging.o0$a r12 = r0.a(r12)
            r13.a(r12)
            goto L1e4
        L17a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "PagingDataPresenter.combinedLoadStatesCollection.stateFlow should not hold null CombinedLoadStates after Insert event."
            r12.<init>(r13)
            throw r12
        L182:
            boolean r12 = r13 instanceof androidx.paging.C.a
            if (r12 == 0) goto L1d3
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            Qj.y0 r12 = r12.f32667j
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L1a0
            r12 = 5
            r9.f32670a = r12
            java.lang.Object r12 = p221k8.V.f(r9)
            if (r12 != r0) goto L1a0
            goto L1b2
        L1a0:
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            androidx.paging.S<T> r13 = r12.f32661d
            androidx.paging.C<java.lang.Object> r1 = r9.f32671b
            r13.e(r1)
            r13 = 6
            r9.f32670a = r13
            kotlin.Unit r12 = r12.b()
            if (r12 != r0) goto L1b3
        L1b2:
            return r0
        L1b3:
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            androidx.paging.A r12 = r12.f32662e
            androidx.paging.C<java.lang.Object> r13 = r9.f32671b
            androidx.paging.C$a r13 = (androidx.paging.C.a) r13
            T4.D r13 = r13.f32453a
            r12.getClass()
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r13, r0)
            H.x r0 = new H.x
            r1 = 1
            r0.<init>(r13, r1, r12)
            r12.c(r0)
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            r12.f32665h = r7
            goto L1e4
        L1d3:
            boolean r12 = r13 instanceof androidx.paging.C.c
            if (r12 == 0) goto L1e4
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            androidx.paging.A r12 = r12.f32662e
            androidx.paging.C$c r13 = (androidx.paging.C.c) r13
            androidx.paging.y r0 = r13.f32465a
            androidx.paging.y r13 = r13.f32466b
            r12.d(r0, r13)
        L1e4:
            androidx.paging.C<java.lang.Object> r12 = r9.f32671b
            boolean r13 = r12 instanceof androidx.paging.C.b
            if (r13 != 0) goto L1f2
            boolean r13 = r12 instanceof androidx.paging.C.a
            if (r13 != 0) goto L1f2
            boolean r12 = r12 instanceof androidx.paging.C.d
            if (r12 == 0) goto L20a
        L1f2:
            androidx.paging.Y<java.lang.Object> r12 = r9.f32672c
            java.util.concurrent.CopyOnWriteArrayList<oi.a<kotlin.Unit>> r12 = r12.f32663f
            java.util.Iterator r12 = r12.iterator()
        L1fa:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L20a
            java.lang.Object r13 = r12.next()
            oi.a r13 = (p308oi.a) r13
            r13.invoke()
            goto L1fa
        L20a:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
