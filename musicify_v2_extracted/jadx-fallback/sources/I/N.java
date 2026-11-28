package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6635b;

    public /* synthetic */ N(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f6634a = r2
            r0.f6635b = r3
            r0.<init>()
            return
    }

    public /* synthetic */ N(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6634a = r2
            r0.f6635b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            int r0 = r4.f6634a
            switch(r0) {
                case 0: goto Lf3;
                case 1: goto L8e;
                case 2: goto L78;
                default: goto L5;
            }
        L5:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r0 = r5.intValue()
            ei.e$a r6 = (ei.e.a) r6
            ei.e$b r5 = r6.getKey()
            java.lang.Object r4 = r4.f6635b
            Rj.w r4 = (Rj.w) r4
            ei.e r4 = r4.f18537b
            ei.e$a r4 = r4.get(r5)
            Nj.r0$a r1 = Nj.InterfaceC1721r0.a.f13653a
            if (r5 == r1) goto L27
            if (r6 == r4) goto L24
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L3c
        L24:
            int r0 = r0 + 1
            goto L3c
        L27:
            r1 = r4
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            Nj.r0 r6 = (Nj.InterfaceC1721r0) r6
        L2c:
            r4 = 0
            if (r6 != 0) goto L31
            r6 = r4
            goto L38
        L31:
            if (r6 != r1) goto L34
            goto L38
        L34:
            boolean r5 = r6 instanceof Uj.u
            if (r5 != 0) goto L66
        L38:
            if (r6 != r1) goto L41
            if (r1 != 0) goto L24
        L3c:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            return r4
        L41:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "
            r5.<init>(r0)
            r5.append(r6)
            java.lang.String r6 = ", expected child of "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r6 = ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L66:
            Uj.u r6 = (Uj.u) r6
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = Nj.C1733x0.f13667b
            java.lang.Object r5 = r5.get(r6)
            Nj.p r5 = (Nj.InterfaceC1717p) r5
            if (r5 == 0) goto L76
            Nj.r0 r4 = r5.getParent()
        L76:
            r6 = r4
            goto L2c
        L78:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r6 = 7
            int r6 = com.apple.android.music.library3.librarypin.o.m(r6)
            java.lang.Object r4 = r4.f6635b
            O0.i r4 = (O0.i) r4
            Q9.a.a(r4, r5, r6)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L8e:
            java.util.Set r5 = (java.util.Set) r5
            M0.g r6 = (M0.g) r6
        L92:
            java.lang.Object r6 = r4.f6635b
            M0.t r6 = (M0.t) r6
            java.util.concurrent.atomic.AtomicReference<java.lang.Object> r0 = r6.f11925b
            java.lang.Object r1 = r0.get()
            if (r1 != 0) goto La2
            r2 = r5
            java.util.Collection r2 = (java.util.Collection) r2
            goto Lc7
        La2:
            boolean r2 = r1 instanceof java.util.Set
            if (r2 == 0) goto Lb6
            r2 = 2
            java.util.Set[] r2 = new java.util.Set[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r5
            java.util.List r2 = p042bi.o.t(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            goto Lc7
        Lb6:
            boolean r2 = r1 instanceof java.util.List
            if (r2 == 0) goto Le8
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.List r3 = Bd.c.l(r5)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r2 = p042bi.v.u0(r3, r2)
        Lc7:
            boolean r3 = r0.compareAndSet(r1, r2)
            if (r3 == 0) goto Le1
            boolean r4 = r6.b()
            if (r4 == 0) goto Lde
            I.Q r4 = new I.Q
            r5 = 1
            r4.<init>(r6, r5)
            oi.l<oi.a<kotlin.Unit>, kotlin.Unit> r5 = r6.f11924a
            r5.invoke(r4)
        Lde:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Le1:
            java.lang.Object r3 = r0.get()
            if (r3 == r1) goto Lc7
            goto L92
        Le8:
            java.lang.String r4 = "Unexpected notification"
            p506z0.C7003v.b(r4)
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
        Lf3:
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            r6 = 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r6)
            java.lang.Object r4 = r4.f6635b
            I.O r4 = (I.O) r4
            r4.a(r5, r6)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
