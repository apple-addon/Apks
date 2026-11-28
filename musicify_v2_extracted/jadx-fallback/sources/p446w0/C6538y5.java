package p446w0;

/* JADX INFO: renamed from: w0.y5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6538y5 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f80008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f80009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.k f80010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f80011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f80012e;

    public C6538y5(boolean r1, boolean r2, Q.k r3, p446w0.C6510u5 r4, V0.f0 r5) {
            r0 = this;
            r0.<init>()
            r0.f80008a = r1
            r0.f80009b = r2
            r0.f80010c = r3
            r0.f80011d = r4
            r0.f80012e = r5
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r12 = this;
            r9 = r13
            z0.n r9 = (p506z0.InterfaceC6988n) r9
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
            boolean r13 = r9.s(r13, r14)
            if (r13 == 0) goto L33
            w0.B5 r0 = p446w0.B5.f78004a
            O0.i$a r4 = O0.i.a.f14365a
            float r7 = p446w0.B5.f78008e
            float r8 = p446w0.B5.f78007d
            r10 = 114822144(0x6d80c00, float:8.12678E-35)
            r11 = 0
            boolean r1 = r12.f80008a
            boolean r2 = r12.f80009b
            Q.k r3 = r12.f80010c
            w0.u5 r5 = r12.f80011d
            V0.f0 r6 = r12.f80012e
            r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L36
        L33:
            r9.I()
        L36:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
