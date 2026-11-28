package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F4 implements p308oi.q<p446w0.M4, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f78170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6488r4 f78171b;

    public F4(p446w0.C6488r4 r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f78170a = r2
            r0.f78171b = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p446w0.M4 r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r12 = this;
            r1 = r13
            w0.M4 r1 = (p446w0.M4) r1
            r9 = r14
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Number r15 = (java.lang.Number) r15
            int r13 = r15.intValue()
            w0.y4 r0 = p446w0.C6537y4.f79999a
            r13 = r13 & 14
            r14 = 100663296(0x6000000, float:2.4074124E-35)
            r10 = r13 | r14
            r6 = 0
            r11 = 242(0xf2, float:3.39E-43)
            r2 = 0
            boolean r3 = r12.f78170a
            w0.r4 r4 = r12.f78171b
            r5 = 0
            r7 = 0
            r8 = 0
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
