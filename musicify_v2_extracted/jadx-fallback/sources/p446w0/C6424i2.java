package p446w0;

/* JADX INFO: renamed from: w0.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6424i2 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.h f79236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6375b2 f79237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f79238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f79239d;

    public C6424i2(H0.h r1, p446w0.C6375b2 r2, boolean r3, H0.h r4) {
            r0 = this;
            r0.<init>()
            r0.f79236a = r1
            r0.f79237b = r2
            r0.f79238c = r3
            r0.f79239d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r0 = r10 & 3
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = 0
        L11:
            r10 = r10 & r2
            boolean r10 = r9.s(r10, r0)
            if (r10 == 0) goto L83
            r10 = 56
            boolean r0 = r8.f79238c
            w0.b2 r1 = r8.f79237b
            H0.h r3 = r8.f79236a
            if (r3 == 0) goto L4d
            r4 = -864613220(0xffffffffcc770c9c, float:-6.476248E7)
            r9.P(r4)
            z0.T r4 = p446w0.C6519w0.f79895a
            if (r0 == 0) goto L2f
            long r5 = r1.f78945b
            goto L31
        L2f:
            long r5 = r1.f78948e
        L31:
            V0.y r7 = new V0.y
            r7.<init>(r5)
            z0.P0 r4 = r4.b(r7)
            w0.g2 r5 = new w0.g2
            r5.<init>(r3)
            r6 = 1241781204(0x4a0413d4, float:2163957.0)
            H0.h r5 = H0.i.c(r6, r2, r5, r9)
            p506z0.F.a(r4, r5, r9, r10)
            r9.J()
            goto L56
        L4d:
            r4 = -864293207(0xffffffffcc7beea9, float:-6.6042532E7)
            r9.P(r4)
            r9.J()
        L56:
            z0.T r4 = p446w0.C6519w0.f79895a
            if (r0 == 0) goto L5d
            long r0 = r1.f78944a
            goto L5f
        L5d:
            long r0 = r1.f78947d
        L5f:
            V0.y r5 = new V0.y
            r5.<init>(r0)
            z0.P0 r0 = r4.b(r5)
            w0.h2 r1 = new w0.h2
            H0.h r8 = r8.f79239d
            r1.<init>(r3, r8)
            r8 = -893579015(0xffffffffcabd10f9, float:-6195324.5)
            H0.h r8 = H0.i.c(r8, r2, r1, r9)
            p506z0.F.a(r0, r8, r9, r10)
            r8 = -863072055(0xffffffffcc8e90c9, float:-7.4745416E7)
            r9.P(r8)
            r9.J()
            goto L86
        L83:
            r9.I()
        L86:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
