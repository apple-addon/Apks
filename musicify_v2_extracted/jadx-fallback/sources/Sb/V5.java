package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V5 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f19902a;

    public V5(long r1) {
            r0 = this;
            r0.<init>()
            r0.f19902a = r1
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r9, java.util.List<? extends p252m1.Z> r10, long r11) {
            r8 = this;
            java.lang.String r0 = "$this$Layout"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "measurables"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = 0
            java.lang.Object r1 = r10.get(r0)
            m1.Z r1 = (p252m1.Z) r1
            m1.y0 r1 = r1.z(r11)
            r2 = 1
            java.lang.Object r10 = r10.get(r2)
            m1.Z r10 = (p252m1.Z) r10
            m1.y0 r10 = r10.z(r11)
            m1.o r11 = p252m1.C5435b.f64952b
            int r11 = r1.h(r11)
            m1.o r12 = p252m1.C5435b.f64951a
            int r12 = r10.h(r12)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r11 == r3) goto L34
            if (r12 == r3) goto L34
            r4 = r2
            goto L35
        L34:
            r4 = r0
        L35:
            long r5 = r8.f19902a
            boolean r8 = O1.p.d(r5)
            if (r8 == 0) goto L47
            float r8 = O1.p.c(r5)
            r7 = 0
            int r8 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r8 <= 0) goto L47
            goto L48
        L47:
            r2 = r0
        L48:
            if (r4 == 0) goto L5b
            if (r2 == 0) goto L5b
            float r8 = r9.H0(r5)
            int r8 = p347qi.a.b(r8)
            int r8 = r8 + r11
            int r8 = r8 - r12
            if (r8 >= 0) goto L59
            goto L5d
        L59:
            r0 = r8
            goto L5d
        L5b:
            int r0 = r1.f65020b
        L5d:
            int r8 = r1.f65019a
            int r11 = r10.f65019a
            int r8 = java.lang.Math.max(r8, r11)
            int r11 = r1.f65020b
            int r12 = r10.f65020b
            int r12 = r12 + r0
            int r11 = java.lang.Math.max(r11, r12)
            m1.o r12 = com.apple.android.music.utils.ExtensionsKt.f51081a
            int r2 = r1.h(r12)
            if (r2 != r3) goto L79
            bi.y r12 = p042bi.y.f36259a
            goto L86
        L79:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r12, r2)
            java.util.Map r12 = p042bi.G.o(r3)
        L86:
            Sb.U5 r2 = new Sb.U5
            r2.<init>(r1, r10, r0)
            m1.b0 r8 = r9.G0(r8, r11, r12, r2)
            return r8
    }
}
