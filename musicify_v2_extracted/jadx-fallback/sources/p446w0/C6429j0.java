package p446w0;

/* JADX INFO: renamed from: w0.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6429j0 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.V3 f79269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f79270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f79271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f79272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f79273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H0.h f79274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f79275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ S.T0 f79276h;

    public C6429j0(p446w0.V3 r1, boolean r2, boolean r3, H0.h r4, p507z1.X r5, H0.h r6, float r7, S.T0 r8) {
            r0 = this;
            r0.<init>()
            r0.f79269a = r1
            r0.f79270b = r2
            r0.f79271c = r3
            r0.f79272d = r4
            r0.f79273e = r5
            r0.f79274f = r6
            r0.f79275g = r7
            r0.f79276h = r8
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r13 = this;
            r11 = r14
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r15 = r14 & 3
            r0 = 2
            r1 = 1
            if (r15 == r0) goto L11
            r15 = r1
            goto L12
        L11:
            r15 = 0
        L12:
            r14 = r14 & r1
            boolean r14 = r11.s(r14, r15)
            if (r14 == 0) goto L58
            w0.V3 r14 = r13.f79269a
            boolean r15 = r13.f79270b
            boolean r0 = r13.f79271c
            if (r15 != 0) goto L25
            long r1 = r14.f78694f
        L23:
            r2 = r1
            goto L2d
        L25:
            if (r0 != 0) goto L2a
            long r1 = r14.f78690b
            goto L23
        L2a:
            long r1 = r14.f78699k
            goto L23
        L2d:
            if (r15 != 0) goto L33
            long r4 = r14.f78695g
        L31:
            r5 = r4
            goto L3b
        L33:
            if (r0 != 0) goto L38
            long r4 = r14.f78691c
            goto L31
        L38:
            long r4 = r14.l
            goto L31
        L3b:
            if (r15 != 0) goto L41
            long r14 = r14.f78696h
        L3f:
            r7 = r14
            goto L49
        L41:
            if (r0 != 0) goto L46
            long r14 = r14.f78692d
            goto L3f
        L46:
            long r14 = r14.f78700m
            goto L3f
        L49:
            H0.h r0 = r13.f79272d
            H0.h r4 = r13.f79274f
            float r9 = r13.f79275g
            z1.X r1 = r13.f79273e
            S.T0 r10 = r13.f79276h
            r12 = 0
            p446w0.C6443l0.a(r0, r1, r2, r4, r5, r7, r9, r10, r11, r12)
            goto L5b
        L58:
            r11.I()
        L5b:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
