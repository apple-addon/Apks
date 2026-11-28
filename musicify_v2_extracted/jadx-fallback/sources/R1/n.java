package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p291o1.AbstractC5575m implements p291o1.InterfaceC5572k0, p291o1.InterfaceC5565h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final T0.J f16417Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p252m1.InterfaceC5477w0.a f16418T;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.p<T0.G, T0.G, kotlin.Unit> {
        @Override // p308oi.p
        public final kotlin.Unit invoke(T0.G r2, T0.G r3) {
                r1 = this;
                T0.G r2 = (T0.G) r2
                T0.G r3 = (T0.G) r3
                java.lang.Object r1 = r1.receiver
                R1.n r1 = (R1.n) r1
                boolean r0 = r1.f14366H
                if (r0 != 0) goto Ld
                goto L3e
            Ld:
                boolean r3 = r3.a()
                boolean r2 = r2.a()
                if (r3 != r2) goto L18
                goto L3e
            L18:
                r2 = 0
                if (r3 == 0) goto L35
                kotlin.jvm.internal.F r3 = new kotlin.jvm.internal.F
                r3.<init>()
                R1.o r0 = new R1.o
                r0.<init>(r3, r1)
                p291o1.C5574l0.a(r1, r0)
                T r3 = r3.f62969a
                m1.w0 r3 = (p252m1.InterfaceC5477w0) r3
                if (r3 == 0) goto L32
                W.b0 r2 = r3.a()
            L32:
                r1.f16418T = r2
                goto L3e
            L35:
                m1.w0$a r3 = r1.f16418T
                if (r3 == 0) goto L3c
                r3.release()
            L3c:
                r1.f16418T = r2
            L3e:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public n() {
            r8 = this;
            r8.<init>()
            T0.J r0 = new T0.J
            R1.n$a r1 = new R1.n$a
            java.lang.String r6 = "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V"
            r7 = 0
            r2 = 2
            java.lang.Class<R1.n> r4 = R1.n.class
            java.lang.String r5 = "onFocusStateChange"
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8 = 9
            r2 = 0
            r0.<init>(r2, r1, r8)
            r3.r2(r0)
            r3.f16417Q = r0
            return
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
            r2 = this;
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            R1.o r1 = new R1.o
            r1.<init>(r0, r2)
            p291o1.C5574l0.a(r2, r1)
            T r0 = r0.f62969a
            m1.w0 r0 = (p252m1.InterfaceC5477w0) r0
            T0.J r1 = r2.f16417Q
            T0.H r1 = r1.w2()
            boolean r1 = r1.a()
            if (r1 == 0) goto L2e
            m1.w0$a r1 = r2.f16418T
            if (r1 == 0) goto L24
            r1.release()
        L24:
            if (r0 == 0) goto L2b
            W.b0 r0 = r0.a()
            goto L2c
        L2b:
            r0 = 0
        L2c:
            r2.f16418T = r0
        L2e:
            return
    }
}
