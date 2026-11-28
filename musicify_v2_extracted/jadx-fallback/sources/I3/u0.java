package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends R3.AbstractC1865o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z3.M.d f7165f;

    public u0(p509z3.M r1) {
            r0 = this;
            r0.<init>(r1)
            z3.M$d r1 = new z3.M$d
            r1.<init>()
            r0.f7165f = r1
            return
    }

    @Override // R3.AbstractC1865o, p509z3.M
    public final z3.M.b f(int r12, z3.M.b r13, boolean r14) {
            r11 = this;
            z3.M r0 = r11.f16786e
            z3.M$b r1 = r0.f(r12, r13, r14)
            int r12 = r1.f86506c
            z3.M$d r11 = r11.f7165f
            r2 = 0
            z3.M$d r11 = r0.m(r12, r11, r2)
            boolean r11 = r11.a()
            if (r11 == 0) goto L27
            java.lang.Object r2 = r13.f86504a
            java.lang.Object r3 = r13.f86505b
            int r4 = r13.f86506c
            long r5 = r13.f86507d
            long r7 = r13.f86508e
            z3.a r9 = p509z3.C7038a.f86695f
            r10 = 1
            r1.i(r2, r3, r4, r5, r7, r9, r10)
            return r1
        L27:
            r11 = 1
            r1.f86509f = r11
            return r1
    }
}
