package Sb;

/* JADX INFO: renamed from: Sb.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2170c3 implements p308oi.q<p446w0.M4, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q.k f20084a;

    public C2170c3(Q.k r1) {
            r0 = this;
            r0.<init>()
            r0.f20084a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p446w0.M4 r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
            r10 = this;
            w0.M4 r11 = (p446w0.M4) r11
            r7 = r12
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r13 = (java.lang.Number) r13
            int r12 = r13.intValue()
            java.lang.String r13 = "it"
            kotlin.jvm.internal.l.g(r11, r13)
            r11 = r12 & 17
            r12 = 16
            if (r11 != r12) goto L21
            boolean r11 = r7.j()
            if (r11 != 0) goto L1d
            goto L21
        L1d:
            r7.I()
            goto L3f
        L21:
            w0.y4 r0 = p446w0.C6537y4.f79999a
            O0.i$a r11 = O0.i.a.f14365a
            r12 = 1
            float r13 = (float) r12
            r1 = 0
            O0.i r2 = S.D0.c(r11, r1, r13, r12)
            r11 = 14
            float r11 = (float) r11
            long r5 = Ei.k0.b(r11, r11)
            r8 = 221238(0x36036, float:3.1002E-40)
            r9 = 12
            Q.k r1 = r10.f20084a
            r3 = 0
            r4 = 0
            r0.a(r1, r2, r3, r4, r5, r7, r8, r9)
        L3f:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
