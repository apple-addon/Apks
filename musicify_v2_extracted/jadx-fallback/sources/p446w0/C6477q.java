package p446w0;

/* JADX INFO: renamed from: w0.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6477q implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f79628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1230b0<java.lang.Boolean> f79629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<V0.l0> f79630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K.p1 f79631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f79632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f79633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f79634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f79635h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ H0.h f79636j;

    public C6477q(O0.i r1, I.C1230b0 r2, p506z0.InterfaceC7000t0 r3, K.p1 r4, V0.f0 r5, long r6, float r8, float r9, H0.h r10) {
            r0 = this;
            r0.<init>()
            r0.f79628a = r1
            r0.f79629b = r2
            r0.f79630c = r3
            r0.f79631d = r4
            r0.f79632e = r5
            r0.f79633f = r6
            r0.f79634g = r8
            r0.f79635h = r9
            r0.f79636j = r10
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            r10 = r13
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            r14 = r13 & 3
            r0 = 2
            r1 = 1
            if (r14 == r0) goto L11
            r14 = r1
            goto L12
        L11:
            r14 = 0
        L12:
            r13 = r13 & r1
            boolean r13 = r10.s(r13, r14)
            if (r13 == 0) goto L31
            I.b0<java.lang.Boolean> r1 = r12.f79629b
            H0.h r9 = r12.f79636j
            r11 = 384(0x180, float:5.38E-43)
            O0.i r0 = r12.f79628a
            z0.t0<V0.l0> r2 = r12.f79630c
            K.p1 r3 = r12.f79631d
            V0.f0 r4 = r12.f79632e
            long r5 = r12.f79633f
            float r7 = r12.f79634g
            float r8 = r12.f79635h
            p446w0.C6431j2.a(r0, r1, r2, r3, r4, r5, r7, r8, r9, r10, r11)
            goto L34
        L31:
            r10.I()
        L34:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
