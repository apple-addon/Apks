package p446w0;

/* JADX INFO: renamed from: w0.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6466o2 extends p312p1.AbstractC5643a implements S1.I {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.view.Window f79549k;
    public final p506z0.C0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f79550x;

    public C6466o2(android.content.Context r4, android.view.Window r5) {
            r3 = this;
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            r3.f79549k = r5
            H0.h r4 = p446w0.C6491s0.f79711a
            z0.C0 r4 = C4.f.h(r4)
            r3.l = r4
            return
    }

    @Override // p312p1.AbstractC5643a
    public final void a(p506z0.InterfaceC6988n r6, int r7) {
            r5 = this;
            r0 = 576708319(0x225fdedf, float:3.0340123E-18)
            z0.q r6 = r6.i(r0)
            boolean r0 = r6.C(r5)
            r1 = 2
            if (r0 == 0) goto L10
            r0 = 4
            goto L11
        L10:
            r0 = r1
        L11:
            r0 = r0 | r7
            r2 = r0 & 3
            r3 = 0
            r4 = 1
            if (r2 == r1) goto L1a
            r1 = r4
            goto L1b
        L1a:
            r1 = r3
        L1b:
            r0 = r0 & r4
            boolean r0 = r6.s(r0, r1)
            if (r0 == 0) goto L32
            z0.C0 r0 = r5.l
            java.lang.Object r0 = r0.getValue()
            oi.p r0 = (p308oi.p) r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0.invoke(r6, r1)
            goto L35
        L32:
            r6.I()
        L35:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L42
            w0.n2 r0 = new w0.n2
            r0.<init>(r5, r7)
            r6.f85921d = r0
        L42:
            return
    }

    @Override // p312p1.AbstractC5643a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
            r0 = this;
            boolean r0 = r0.f79550x
            return r0
    }

    @Override // S1.I
    public final android.view.Window getWindow() {
            r0 = this;
            android.view.Window r0 = r0.f79549k
            return r0
    }
}
