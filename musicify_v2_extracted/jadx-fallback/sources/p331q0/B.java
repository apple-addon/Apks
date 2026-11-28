package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B implements p331q0.P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p331q0.B f68929a = null;

    static {
            q0.B r0 = new q0.B
            r0.<init>()
            p331q0.B.f68929a = r0
            return
    }

    @Override // p331q0.P
    public final long a(long r3, float r5, p506z0.InterfaceC6988n r6, int r7) {
            r2 = this;
            r2 = -1687113661(0xffffffff9b70b043, float:-1.9909288E-22)
            r6.P(r2)
            z0.E1 r2 = p331q0.C5777p.f69253a
            java.lang.Object r2 = r6.y(r2)
            q0.o r2 = (p331q0.C5775o) r2
            r7 = 0
            float r7 = (float) r7
            int r7 = O1.f.a(r5, r7)
            if (r7 <= 0) goto L46
            boolean r2 = r2.d()
            if (r2 != 0) goto L46
            r2 = -1095627978(0xffffffffbeb20b36, float:-0.34774178)
            r6.P(r2)
            z0.E1 r2 = p331q0.Q.f68998a
            r2 = 1
            float r2 = (float) r2
            float r5 = r5 + r2
            double r0 = (double) r5
            double r0 = java.lang.Math.log(r0)
            float r2 = (float) r0
            r5 = 1083179008(0x40900000, float:4.5)
            float r2 = r2 * r5
            r5 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 + r5
            r5 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r5
            long r0 = p331q0.C5777p.a(r3, r6)
            long r0 = V0.C2558y.b(r0, r2)
            long r3 = F3.m.A(r0, r3)
            r6.J()
            goto L4f
        L46:
            r2 = -1095489470(0xffffffffbeb42842, float:-0.35186964)
            r6.P(r2)
            r6.J()
        L4f:
            r6.J()
            return r3
    }
}
