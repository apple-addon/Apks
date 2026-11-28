package p446w0;

/* JADX INFO: renamed from: w0.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6390d3 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f79057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q.k f79058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f79059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f79060d;

    public C6390d3(boolean r1, Q.k r2, p446w0.C6510u5 r3, V0.f0 r4) {
            r0 = this;
            r0.<init>()
            r0.f79057a = r1
            r0.f79058b = r2
            r0.f79059c = r3
            r0.f79060d = r4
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
            if (r13 == 0) goto L2f
            w0.Y2 r0 = p446w0.Y2.f78795a
            w0.u5 r5 = r12.f79059c
            r10 = 100663296(0x6000000, float:2.4074124E-35)
            r11 = 200(0xc8, float:2.8E-43)
            boolean r1 = r12.f79057a
            r2 = 0
            Q.k r3 = r12.f79058b
            r4 = 0
            V0.f0 r6 = r12.f79060d
            r7 = 0
            r8 = 0
            r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L32
        L2f:
            r9.I()
        L32:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
