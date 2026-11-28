package p446w0;

/* JADX INFO: renamed from: w0.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6409g1 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6472p1 f79155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p466x0.M f79156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p446w0.H0 f79157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p446w0.F0 f79158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T0.A f79159e;

    public C6409g1(p446w0.C6472p1 r1, p466x0.M r2, p446w0.H0 r3, p446w0.F0 r4, T0.A r5) {
            r0 = this;
            r0.<init>()
            r0.f79155a = r1
            r0.f79156b = r2
            r0.f79157c = r3
            r0.f79158d = r4
            r0.f79159e = r5
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r17, java.lang.Integer r18) {
            r16 = this;
            r0 = r16
            r13 = r17
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            r1 = r18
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
            boolean r1 = r13.s(r1, r2)
            if (r1 == 0) goto L85
            w0.p1 r1 = r0.f79155a
            java.lang.Long r2 = r1.d()
            java.lang.Long r3 = r1.c()
            r4 = r2
            r5 = r3
            long r2 = r1.b()
            r6 = r4
            int r4 = r1.a()
            boolean r7 = r13.O(r1)
            java.lang.Object r8 = r13.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != 0) goto L41
            if (r8 != r9) goto L4a
        L41:
            q0.b0 r8 = new q0.b0
            r7 = 2
            r8.<init>(r1, r7)
            r13.t(r8)
        L4a:
            oi.p r8 = (p308oi.p) r8
            boolean r7 = r13.O(r1)
            java.lang.Object r10 = r13.A()
            if (r7 != 0) goto L58
            if (r10 != r9) goto L62
        L58:
            I.t0 r10 = new I.t0
            r7 = 9
            r10.<init>(r1, r7)
            r13.t(r10)
        L62:
            oi.l r10 = (p308oi.l) r10
            z0.C0 r7 = r1.f79584d
            java.lang.Object r7 = r7.getValue()
            w0.Z3 r7 = (p446w0.Z3) r7
            w0.F0 r11 = r0.f79158d
            T0.A r12 = r0.f79159e
            r9 = r6
            r6 = r10
            r10 = r7
            x0.M r7 = r0.f79156b
            ui.f r1 = r1.f79581a
            w0.H0 r0 = r0.f79157c
            r14 = 0
            r15 = r9
            r9 = r0
            r0 = r15
            r15 = r8
            r8 = r1
            r1 = r5
            r5 = r15
            p446w0.C6416h1.c(r0, r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            goto L88
        L85:
            r13.I()
        L88:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
