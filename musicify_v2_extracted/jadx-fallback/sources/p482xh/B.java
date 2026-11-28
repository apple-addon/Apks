package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f83912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f83913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f83914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f83915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ O1.c f83916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f83917f;

    public B(O0.i r1, long r2, long r4, H0.h r6, O1.c r7, int r8) {
            r0 = this;
            r0.f83912a = r1
            r0.f83913b = r2
            r0.f83914c = r4
            r0.f83915d = r6
            r0.f83916e = r7
            r0.f83917f = r8
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r13 = this;
            r10 = r14
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r14 = r14 & 11
            r15 = 2
            if (r14 != r15) goto L19
            boolean r14 = r10.j()
            if (r14 != 0) goto L15
            goto L19
        L15:
            r10.I()
            goto L3c
        L19:
            xh.A r14 = new xh.A
            H0.h r15 = r13.f83915d
            O1.c r0 = r13.f83916e
            int r1 = r13.f83917f
            r14.<init>(r15, r0, r1)
            r15 = 82878254(0x4f09f2e, float:5.6569912E-36)
            H0.h r9 = H0.i.b(r10, r15, r14)
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = 114(0x72, float:1.6E-43)
            O0.i r0 = r13.f83912a
            r1 = 0
            long r2 = r13.f83913b
            long r4 = r13.f83914c
            r6 = 0
            r7 = 0
            r8 = 0
            p446w0.C6455m5.a(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12)
        L3c:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
