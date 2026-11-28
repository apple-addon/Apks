package p446w0;

/* JADX INFO: renamed from: w0.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6418h3 implements p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E1.L f79200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f79201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f79202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E1.Z f79203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q.k f79204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f79205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H0.h f79206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ H0.h f79207h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H0.h f79208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f79209k;
    public final /* synthetic */ V0.f0 l;

    public C6418h3(E1.L r1, boolean r2, boolean r3, E1.Z r4, Q.k r5, boolean r6, H0.h r7, H0.h r8, H0.h r9, p446w0.C6510u5 r10, V0.f0 r11) {
            r0 = this;
            r0.<init>()
            r0.f79200a = r1
            r0.f79201b = r2
            r0.f79202c = r3
            r0.f79203d = r4
            r0.f79204e = r5
            r0.f79205f = r6
            r0.f79206g = r7
            r0.f79207h = r8
            r0.f79208j = r9
            r0.f79209k = r10
            r0.l = r11
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit> r18, p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
            r17 = this;
            r0 = r17
            r2 = r18
            oi.p r2 = (p308oi.p) r2
            r14 = r19
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r1 = r20
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r3 = r1 & 6
            if (r3 != 0) goto L20
            boolean r3 = r14.C(r2)
            if (r3 == 0) goto L1e
            r3 = 4
            goto L1f
        L1e:
            r3 = 2
        L1f:
            r1 = r1 | r3
        L20:
            r3 = r1 & 19
            r4 = 18
            r5 = 1
            if (r3 == r4) goto L29
            r3 = r5
            goto L2a
        L29:
            r3 = 0
        L2a:
            r4 = r1 & 1
            boolean r3 = r14.s(r4, r3)
            if (r3 == 0) goto L6f
            w0.Y2 r3 = p446w0.Y2.f78795a
            E1.L r4 = r0.f79200a
            z1.c r4 = r4.f3071a
            java.lang.String r4 = r4.f86347b
            w0.g3 r6 = new w0.g3
            w0.u5 r10 = r0.f79209k
            V0.f0 r11 = r0.l
            boolean r7 = r0.f79201b
            boolean r8 = r0.f79205f
            Q.k r9 = r0.f79204e
            r6.<init>(r7, r8, r9, r10, r11)
            r11 = 1409265477(0x53ffaf45, float:2.1963144E12)
            H0.h r13 = H0.i.c(r11, r5, r6, r14)
            int r1 = r1 << 3
            r15 = r1 & 112(0x70, float:1.57E-43)
            E1.Z r5 = r0.f79203d
            r1 = r3
            r3 = r7
            r7 = r8
            H0.h r8 = r0.f79206g
            r6 = r9
            H0.h r9 = r0.f79207h
            r11 = r1
            r1 = r4
            boolean r4 = r0.f79202c
            H0.h r0 = r0.f79208j
            r12 = 0
            r16 = r10
            r10 = r0
            r0 = r11
            r11 = r16
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L72
        L6f:
            r14.I()
        L72:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
