package p446w0;

/* JADX INFO: renamed from: w0.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6423i1 implements p308oi.q<p446w0.C6534y1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Long f79226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Long f79227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f79228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<java.lang.Long, java.lang.Long, kotlin.Unit> f79229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Long, kotlin.Unit> f79230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p466x0.M f79231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p425ui.f f79232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p446w0.H0 f79233h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p446w0.Z3 f79234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p446w0.F0 f79235k;
    public final /* synthetic */ T0.A l;

    public C6423i1(java.lang.Long r1, java.lang.Long r2, long r3, p308oi.p<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> r5, p308oi.l<? super java.lang.Long, kotlin.Unit> r6, p466x0.M r7, p425ui.f r8, p446w0.H0 r9, p446w0.Z3 r10, p446w0.F0 r11, T0.A r12) {
            r0 = this;
            r0.<init>()
            r0.f79226a = r1
            r0.f79227b = r2
            r0.f79228c = r3
            r0.f79229d = r5
            r0.f79230e = r6
            r0.f79231f = r7
            r0.f79232g = r8
            r0.f79233h = r9
            r0.f79234j = r10
            r0.f79235k = r11
            r0.l = r12
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p446w0.C6534y1 r15, p506z0.InterfaceC6988n r16, java.lang.Integer r17) {
            r14 = this;
            r0 = r15
            w0.y1 r0 = (p446w0.C6534y1) r0
            int r0 = r0.f79991a
            r12 = r16
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            r1 = r17
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 6
            if (r2 != 0) goto L1f
            boolean r2 = r12.e(r0)
            if (r2 == 0) goto L1d
            r2 = 4
            goto L1e
        L1d:
            r2 = 2
        L1e:
            r1 = r1 | r2
        L1f:
            r2 = r1 & 19
            r3 = 18
            r4 = 1
            if (r2 == r3) goto L28
            r2 = r4
            goto L29
        L28:
            r2 = 0
        L29:
            r1 = r1 & r4
            boolean r1 = r12.s(r1, r2)
            if (r1 == 0) goto L82
            w0.F0 r8 = r14.f79235k
            if (r0 != 0) goto L55
            r0 = -619517270(0xffffffffdb12eaaa, float:-4.1353362E16)
            r12.P(r0)
            w0.H0 r9 = r14.f79233h
            w0.Z3 r10 = r14.f79234j
            java.lang.Long r1 = r14.f79226a
            java.lang.Long r2 = r14.f79227b
            long r3 = r14.f79228c
            oi.p<java.lang.Long, java.lang.Long, kotlin.Unit> r5 = r14.f79229d
            oi.l<java.lang.Long, kotlin.Unit> r6 = r14.f79230e
            x0.M r7 = r14.f79231f
            r11 = r8
            ui.f r8 = r14.f79232g
            r13 = 0
            p446w0.C6416h1.b(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r12.J()
            goto L85
        L55:
            r11 = r8
            if (r0 != r4) goto L78
            r0 = -619495944(0xffffffffdb133df8, float:-4.1444957E16)
            r12.P(r0)
            T0.A r9 = r14.l
            r8 = r11
            r11 = 0
            java.lang.Long r1 = r14.f79226a
            java.lang.Long r2 = r14.f79227b
            oi.p<java.lang.Long, java.lang.Long, kotlin.Unit> r3 = r14.f79229d
            x0.M r4 = r14.f79231f
            ui.f r5 = r14.f79232g
            w0.H0 r6 = r14.f79233h
            w0.Z3 r7 = r14.f79234j
            r10 = r12
            p446w0.Z0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.J()
            goto L85
        L78:
            r14 = -2023979101(0xffffffff875c87a3, float:-1.659082E-34)
            r12.P(r14)
            r12.J()
            goto L85
        L82:
            r12.I()
        L85:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
