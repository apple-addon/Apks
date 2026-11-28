package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T3 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i.a f78612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f78613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p213k0.e f78614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q.k f78616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w0.J5.b f78617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H0.h f78618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S.T0 f78619h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f78620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p024b0.T0 f78621k;
    public final /* synthetic */ int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ char f78622x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f78623y;

    public T3(O0.i.a r1, p446w0.C6510u5 r2, p213k0.e r3, boolean r4, Q.k r5, w0.J5.b r6, H0.h r7, S.T0 r8, p507z1.X r9, p024b0.T0 r10, int r11, char r12, V0.f0 r13) {
            r0 = this;
            r0.<init>()
            r0.f78612a = r1
            r0.f78613b = r2
            r0.f78614c = r3
            r0.f78615d = r4
            r0.f78616e = r5
            r0.f78617f = r6
            r0.f78618g = r7
            r0.f78619h = r8
            r0.f78620j = r9
            r0.f78621k = r10
            r0.l = r11
            r0.f78622x = r12
            r0.f78623y = r13
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r22, java.lang.Integer r23) {
            r21 = this;
            r0 = r21
            r10 = r22
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            r1 = r23
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r3 = 2
            r4 = 1
            if (r2 == r3) goto L16
            r2 = r4
            goto L17
        L16:
            r2 = 0
        L17:
            r1 = r1 & r4
            boolean r1 = r10.s(r1, r2)
            if (r1 == 0) goto L7a
            r1 = 2132018184(0x7f140408, float:1.9674667E38)
            B3.h.l(r10, r1)
            float r1 = p466x0.G0.f82511a
            w0.B5 r1 = p446w0.B5.f78004a
            float r1 = p446w0.B5.f78006c
            float r2 = p446w0.B5.f78005b
            O0.i$a r3 = r0.f78612a
            O0.i r1 = S.C2062f1.a(r3, r1, r2)
            V0.i0 r6 = new V0.i0
            w0.u5 r14 = r0.f78613b
            long r2 = r14.f79844i
            r6.<init>(r2)
            k0.d$c r2 = k0.d.c.f61747b
            w0.S3 r11 = new w0.S3
            V0.f0 r15 = r0.f78623y
            boolean r12 = r0.f78615d
            Q.k r13 = r0.f78616e
            r16 = 0
            r11.<init>(r12, r13, r14, r15, r16)
            r16 = r12
            r3 = -43781811(0xfffffffffd63f14d, float:-1.8936729E37)
            H0.h r20 = H0.i.c(r3, r4, r11, r10)
            w0.A5 r7 = new w0.A5
            k0.e r12 = r0.f78614c
            r19 = r14
            w0.J5$b r14 = r0.f78617f
            H0.h r15 = r0.f78618g
            S.T0 r3 = r0.f78619h
            r18 = r3
            r11 = r7
            r17 = r13
            r13 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            z1.X r3 = r0.f78620j
            Q.k r5 = r0.f78616e
            int r8 = r0.l
            boolean r2 = r0.f78615d
            b0.T0 r4 = r0.f78621k
            char r9 = r0.f78622x
            r11 = 0
            r0 = r12
            p024b0.r.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L7d
        L7a:
            r10.I()
        L7d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
