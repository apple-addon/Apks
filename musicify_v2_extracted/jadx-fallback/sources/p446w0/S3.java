package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S3 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f78573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.k f78574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f78575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f78576e;

    public /* synthetic */ S3(boolean r1, Q.k r2, p446w0.C6510u5 r3, V0.f0 r4, int r5) {
            r0 = this;
            r0.f78572a = r5
            r0.f78573b = r1
            r0.f78574c = r2
            r0.f78575d = r3
            r0.f78576e = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r14, java.lang.Object r15) {
            r13 = this;
            int r0 = r13.f78572a
            switch(r0) {
                case 0: goto L3a;
                default: goto L5;
            }
        L5:
            r10 = r14
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r15 = r14 & 3
            r0 = 2
            r1 = 1
            if (r15 == r0) goto L16
            r15 = r1
            goto L17
        L16:
            r15 = 0
        L17:
            r14 = r14 & r1
            boolean r14 = r10.s(r14, r15)
            if (r14 == 0) goto L34
            w0.B5 r1 = p446w0.B5.f78004a
            w0.u5 r6 = r13.f78575d
            r11 = 100663296(0x6000000, float:2.4074124E-35)
            r12 = 200(0xc8, float:2.8E-43)
            boolean r2 = r13.f78573b
            r3 = 0
            Q.k r4 = r13.f78574c
            r5 = 0
            V0.f0 r7 = r13.f78576e
            r8 = 0
            r9 = 0
            r1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            goto L37
        L34:
            r10.I()
        L37:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L3a:
            r9 = r14
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r15 = r14 & 3
            r0 = 2
            r1 = 1
            if (r15 == r0) goto L4b
            r15 = r1
            goto L4c
        L4b:
            r15 = 0
        L4c:
            r14 = r14 & r1
            boolean r14 = r9.s(r14, r15)
            if (r14 == 0) goto L69
            w0.B5 r0 = p446w0.B5.f78004a
            w0.u5 r5 = r13.f78575d
            r10 = 100663296(0x6000000, float:2.4074124E-35)
            r11 = 200(0xc8, float:2.8E-43)
            boolean r1 = r13.f78573b
            r2 = 0
            Q.k r3 = r13.f78574c
            r4 = 0
            V0.f0 r6 = r13.f78576e
            r7 = 0
            r8 = 0
            r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L6c
        L69:
            r9.I()
        L6c:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
