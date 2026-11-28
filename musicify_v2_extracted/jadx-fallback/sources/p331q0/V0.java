package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 implements p252m1.InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p331q0.V0 f69034a = null;

    static {
            q0.V0 r0 = new q0.V0
            r0.<init>()
            p331q0.V0.f69034a = r0
            return
    }

    @Override // p252m1.InterfaceC5434a0
    public final p252m1.InterfaceC5436b0 h(p252m1.InterfaceC5440d0 r11, java.util.List<? extends p252m1.Z> r12, long r13) {
            r10 = this;
            java.util.ArrayList r10 = new java.util.ArrayList
            int r0 = r12.size()
            r10.<init>(r0)
            r0 = r12
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 0
            r4 = r1
            r5 = r4
            r3 = r2
            r6 = r3
        L17:
            if (r3 >= r0) goto L57
            java.lang.Object r7 = r12.get(r3)
            m1.Z r7 = (p252m1.Z) r7
            m1.y0 r7 = r7.z(r13)
            r10.add(r7)
            m1.o r8 = p252m1.C5435b.f64951a
            int r9 = r7.h(r8)
            if (r9 == r1) goto L3a
            if (r4 == r1) goto L36
            int r9 = r7.h(r8)
            if (r9 >= r4) goto L3a
        L36:
            int r4 = r7.h(r8)
        L3a:
            m1.o r8 = p252m1.C5435b.f64952b
            int r9 = r7.h(r8)
            if (r9 == r1) goto L4e
            if (r5 == r1) goto L4a
            int r9 = r7.h(r8)
            if (r9 <= r5) goto L4e
        L4a:
            int r5 = r7.h(r8)
        L4e:
            int r7 = r7.f65020b
            int r6 = java.lang.Math.max(r6, r7)
            int r3 = r3 + 1
            goto L17
        L57:
            if (r4 == r1) goto L5c
            if (r5 == r1) goto L5c
            r2 = 1
        L5c:
            if (r4 == r5) goto L64
            if (r2 != 0) goto L61
            goto L64
        L61:
            float r12 = p331q0.W0.f69044g
            goto L66
        L64:
            float r12 = p331q0.W0.f69043f
        L66:
            int r12 = r11.x0(r12)
            int r12 = java.lang.Math.max(r12, r6)
            int r13 = O1.a.h(r13)
            q0.U0 r14 = new q0.U0
            r14.<init>(r12, r10)
            bi.y r10 = p042bi.y.f36259a
            m1.b0 r10 = r11.G0(r13, r12, r10, r14)
            return r10
    }
}
