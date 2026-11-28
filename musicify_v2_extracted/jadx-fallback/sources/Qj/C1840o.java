package Qj;

/* JADX INFO: renamed from: Qj.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1840o implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f16142b;

    public /* synthetic */ C1840o(long r1, int r3) {
            r0 = this;
            r0.f16141a = r3
            switch(r3) {
                case 1: goto Lb;
                default: goto L5;
            }
        L5:
            r0.<init>()
            r0.f16142b = r1
            return
        Lb:
            float r3 = com.apple.android.music.profiles.f0.f47728a
            r0.<init>()
            r0.f16142b = r1
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f16141a
            switch(r0) {
                case 0: goto L65;
                default: goto L5;
            }
        L5:
            r1 = r13
            X0.c r1 = (X0.c) r1
            java.lang.String r13 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r1, r13)
            r1.Z1()
            V0.y r13 = new V0.y
            long r2 = r12.f16142b
            r13.<init>(r2)
            long r2 = V0.C2558y.f23310h
            V0.y r12 = new V0.y
            r12.<init>(r2)
            V0.y[] r12 = new V0.C2558y[]{r13, r12}
            java.util.List r12 = p042bi.o.t(r12)
            float r13 = com.apple.android.music.profiles.f0.f47733f
            float r0 = r1.A1(r13)
            r2 = 10
            r3 = 0
            V0.S r2 = V0.AbstractC2555v.a.g(r12, r3, r0, r2)
            long r3 = r1.c()
            float r12 = r1.A1(r13)
            r13 = 32
            long r3 = r3 >> r13
            int r0 = (int) r3
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r3 = (long) r0
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r5 = (long) r12
            long r12 = r3 << r13
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            long r5 = r12 | r3
            r9 = 0
            r10 = 0
            r3 = 0
            r7 = 0
            r8 = 0
            r11 = 122(0x7a, float:1.71E-43)
            X0.e.J1(r1, r2, r3, r5, r7, r8, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L65:
            long r12 = r12.f16142b
            java.lang.Long r12 = java.lang.Long.valueOf(r12)
            return r12
    }
}
