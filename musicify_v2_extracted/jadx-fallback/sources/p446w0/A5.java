package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A5 implements p213k0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p213k0.e f77959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p213k0.d f77960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w0.J5.b f77961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f77962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f77963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q.k f77964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S.T0 f77965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f77966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H0.h f77967i;

    public A5(p213k0.e r1, p213k0.d r2, w0.J5.b r3, H0.h r4, boolean r5, Q.k r6, S.T0 r7, p446w0.C6510u5 r8, H0.h r9) {
            r0 = this;
            r0.<init>()
            r0.f77959a = r1
            r0.f77960b = r2
            r0.f77961c = r3
            r0.f77962d = r4
            r0.f77963e = r5
            r0.f77964f = r6
            r0.f77965g = r7
            r0.f77966h = r8
            r0.f77967i = r9
            return
    }

    @Override // p213k0.c
    public final void a(H0.h r24, p506z0.InterfaceC6988n r25, int r26) {
            r23 = this;
            r0 = r23
            r1 = r26
            r2 = -94654579(0xfffffffffa5baf8d, float:-2.851684E35)
            r3 = r25
            z0.q r2 = r3.i(r2)
            boolean r3 = r2.O(r0)
            if (r3 == 0) goto L16
            r3 = 32
            goto L18
        L16:
            r3 = 16
        L18:
            r3 = r3 | r1
            r4 = r3 & 19
            r5 = 18
            r6 = 1
            if (r4 == r5) goto L22
            r4 = r6
            goto L23
        L22:
            r4 = 0
        L23:
            r3 = r3 & r6
            boolean r3 = r2.s(r3, r4)
            if (r3 == 0) goto L64
            k0.e r3 = r0.f77959a
            k0.b r3 = r3.b()
            java.lang.CharSequence r4 = r3.f61738c
            x0.H0 r3 = p466x0.H0.Filled
            k0.d$c r5 = k0.d.c.f61747b
            k0.d r6 = r0.f77960b
            boolean r13 = kotlin.jvm.internal.l.c(r6, r5)
            w0.u5 r5 = r0.f77966h
            H0.h r6 = r0.f77967i
            r19 = r6
            w0.J5$b r6 = r0.f77961c
            H0.h r8 = r0.f77962d
            r10 = 0
            r11 = 0
            r12 = 0
            boolean r14 = r0.f77963e
            r15 = 0
            Q.k r7 = r0.f77964f
            S.T0 r9 = r0.f77965g
            r21 = 390(0x186, float:5.47E-43)
            r22 = 0
            r20 = r2
            r18 = r5
            r16 = r7
            r17 = r9
            r7 = 0
            r9 = 0
            r5 = r24
            p466x0.G0.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            goto L69
        L64:
            r20 = r2
            r20.I()
        L69:
            z0.S0 r2 = r20.a0()
            if (r2 == 0) goto L79
            X2.u r3 = new X2.u
            r4 = 1
            r5 = r24
            r3.<init>(r1, r4, r0, r5)
            r2.f85921d = r3
        L79:
            return
    }
}
