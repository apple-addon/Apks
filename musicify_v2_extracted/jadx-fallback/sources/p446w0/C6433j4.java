package p446w0;

/* JADX INFO: renamed from: w0.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6433j4 implements p308oi.q<p446w0.e6, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f79287a;

    public C6433j4(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f79287a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p446w0.e6 r14, p506z0.InterfaceC6988n r15, java.lang.Integer r16) {
            r13 = this;
            r0 = r14
            w0.e6 r0 = (p446w0.e6) r0
            r11 = r15
            z0.n r11 = (p506z0.InterfaceC6988n) r11
            r14 = r16
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            r15 = r14 & 6
            if (r15 != 0) goto L25
            r15 = r14 & 8
            if (r15 != 0) goto L1b
            boolean r15 = r11.O(r0)
            goto L1f
        L1b:
            boolean r15 = r11.C(r0)
        L1f:
            if (r15 == 0) goto L23
            r15 = 4
            goto L24
        L23:
            r15 = 2
        L24:
            r14 = r14 | r15
        L25:
            r15 = r14 & 19
            r1 = 18
            r2 = 1
            if (r15 == r1) goto L2e
            r15 = r2
            goto L2f
        L2e:
            r15 = 0
        L2f:
            r1 = r14 & 1
            boolean r15 = r11.s(r1, r15)
            if (r15 == 0) goto L58
            w0.i4 r15 = new w0.i4
            java.lang.String r13 = r13.f79287a
            r15.<init>(r13)
            r13 = -999924215(0xffffffffc4665e09, float:-921.4693)
            H0.h r10 = H0.i.c(r13, r2, r15, r11)
            r13 = r14 & 14
            r14 = 805306368(0x30000000, float:4.656613E-10)
            r12 = r13 | r14
            r4 = 0
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r8 = 0
            r9 = 0
            p446w0.c6.a(r0, r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            goto L5b
        L58:
            r11.I()
        L5b:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
