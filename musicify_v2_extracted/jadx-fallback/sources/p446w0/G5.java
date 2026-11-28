package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G5 implements p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f78215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f78216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f78217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A.c f78218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q.k f78219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f78220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f78221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f78222h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f78223j;

    public G5(java.lang.String r1, boolean r2, boolean r3, A.c r4, Q.k r5, boolean r6, p308oi.p r7, V0.f0 r8, p446w0.C6510u5 r9) {
            r0 = this;
            r0.<init>()
            r0.f78215a = r1
            r0.f78216b = r2
            r0.f78217c = r3
            r0.f78218d = r4
            r0.f78219e = r5
            r0.f78220f = r6
            r0.f78221g = r7
            r0.f78222h = r8
            r0.f78223j = r9
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit> r23, p506z0.InterfaceC6988n r24, java.lang.Integer r25) {
            r22 = this;
            r0 = r22
            r2 = r23
            oi.p r2 = (p308oi.p) r2
            r1 = r24
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r3 = r25
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r4 = r3 & 6
            if (r4 != 0) goto L20
            boolean r4 = r1.C(r2)
            if (r4 == 0) goto L1e
            r4 = 4
            goto L1f
        L1e:
            r4 = 2
        L1f:
            r3 = r3 | r4
        L20:
            r4 = r3 & 19
            r5 = 18
            if (r4 == r5) goto L28
            r4 = 1
            goto L29
        L28:
            r4 = 0
        L29:
            r5 = r3 & 1
            boolean r4 = r1.s(r5, r4)
            if (r4 == 0) goto L68
            w0.B5 r4 = p446w0.B5.f78004a
            int r3 = r3 << 3
            r18 = r3 & 112(0x70, float:1.57E-43)
            w0.u5 r14 = r0.f78223j
            r19 = 100663296(0x6000000, float:2.4074124E-35)
            r20 = 196608(0x30000, float:2.75506E-40)
            r17 = r1
            java.lang.String r1 = r0.f78215a
            boolean r3 = r0.f78216b
            r5 = r4
            boolean r4 = r0.f78217c
            r6 = r5
            A.c r5 = r0.f78218d
            r7 = r6
            Q.k r6 = r0.f78219e
            r8 = r7
            boolean r7 = r0.f78220f
            r9 = r8
            r8 = 0
            r10 = r9
            oi.p<z0.n, java.lang.Integer, kotlin.Unit> r9 = r0.f78221g
            r11 = r10
            r10 = 0
            r12 = r11
            r11 = 0
            r13 = r12
            r12 = 0
            V0.f0 r0 = r0.f78222h
            r15 = 0
            r16 = 0
            r21 = r13
            r13 = r0
            r0 = r21
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            goto L6d
        L68:
            r17 = r1
            r17.I()
        L6d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
