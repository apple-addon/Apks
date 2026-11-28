package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t extends U.B {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ U.L f21698H;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f21699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ W.X f21700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f21701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f21702h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ O0.e.a f21703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O0.e.b f21704k;
    public final /* synthetic */ int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f21705x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ long f21706y;

    public t(long r1, boolean r3, U.InterfaceC2413m r4, W.X r5, int r6, int r7, O0.e.a r8, O0.e.b r9, int r10, int r11, long r12, U.L r14) {
            r0 = this;
            r0.f21699e = r3
            r0.f21700f = r5
            r0.f21701g = r6
            r0.f21702h = r7
            r0.f21703j = r8
            r0.f21704k = r9
            r0.l = r10
            r0.f21705x = r11
            r0.f21706y = r12
            r0.f21698H = r14
            r0.<init>(r1, r3, r4, r5)
            return
    }

    @Override // U.B
    public final U.A C(int r20, java.lang.Object r21, java.lang.Object r22, java.util.List<? extends p252m1.y0> r23, long r24) {
            r19 = this;
            r0 = r19
            int r1 = r0.f21701g
            int r1 = r1 + (-1)
            r3 = r20
            if (r3 != r1) goto Ld
            r1 = 0
        Lb:
            r11 = r1
            goto L10
        Ld:
            int r1 = r0.f21702h
            goto Lb
        L10:
            U.A r2 = new U.A
            W.X r1 = r0.f21700f
            m1.N0 r1 = r1.f24445b
            O1.n r8 = r1.getLayoutDirection()
            U.L r1 = r0.f21698H
            W.A<U.A> r1 = r1.f21615n
            int r10 = r0.f21705x
            long r12 = r0.f21706y
            boolean r5 = r0.f21699e
            O0.e$a r6 = r0.f21703j
            O0.e$b r7 = r0.f21704k
            int r9 = r0.l
            r14 = r21
            r15 = r22
            r4 = r23
            r17 = r24
            r16 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17)
            return r2
    }
}
