package p446w0;

/* JADX INFO: renamed from: w0.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6397e3 implements p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f79100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f79101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A.c f79102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q.k f79103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ H0.h f79104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f79105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f79106g;

    public C6397e3(java.lang.String r1, boolean r2, A.c r3, Q.k r4, H0.h r5, p446w0.C6510u5 r6, V0.f0 r7) {
            r0 = this;
            r0.<init>()
            r0.f79100a = r1
            r0.f79101b = r2
            r0.f79102c = r3
            r0.f79103d = r4
            r0.f79104e = r5
            r0.f79105f = r6
            r0.f79106g = r7
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit> r17, p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
            r16 = this;
            r0 = r16
            r2 = r17
            oi.p r2 = (p308oi.p) r2
            r14 = r18
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r1 = r19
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
            if (r3 == 0) goto L5e
            w0.Y2 r3 = p446w0.Y2.f78795a
            w0.d3 r4 = new w0.d3
            w0.u5 r11 = r0.f79105f
            V0.f0 r6 = r0.f79106g
            r7 = r3
            boolean r3 = r0.f79101b
            Q.k r8 = r0.f79103d
            r4.<init>(r3, r8, r11, r6)
            r6 = -656940872(0xffffffffd8d7e0b8, float:-1.8988813E15)
            H0.h r13 = H0.i.c(r6, r5, r4, r14)
            int r1 = r1 << 3
            r15 = r1 & 112(0x70, float:1.57E-43)
            r6 = r8
            r8 = 0
            H0.h r9 = r0.f79104e
            java.lang.String r1 = r0.f79100a
            r4 = 0
            A.c r5 = r0.f79102c
            r0 = r7
            r7 = 0
            r10 = 0
            r12 = 0
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L61
        L5e:
            r14.I()
        L61:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
