package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I3.w0[] f22052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U3.q[] f22053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p509z3.Q f22054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final U3.t.a f22055e;

    public w(I3.w0[] r3, U3.q[] r4, p509z3.Q r5, U3.t.a r6) {
            r2 = this;
            r2.<init>()
            int r0 = r3.length
            int r1 = r4.length
            if (r0 != r1) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            F3.m.n(r0)
            r2.f22052b = r3
            java.lang.Object r4 = r4.clone()
            U3.q[] r4 = (U3.q[]) r4
            r2.f22053c = r4
            r2.f22054d = r5
            r2.f22055e = r6
            int r3 = r3.length
            r2.f22051a = r3
            return
    }

    public final boolean a(U3.w r4, int r5) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            I3.w0[] r1 = r3.f22052b
            r1 = r1[r5]
            I3.w0[] r2 = r4.f22052b
            r2 = r2[r5]
            boolean r1 = java.util.Objects.equals(r1, r2)
            if (r1 == 0) goto L22
            U3.q[] r3 = r3.f22053c
            r3 = r3[r5]
            U3.q[] r4 = r4.f22053c
            r4 = r4[r5]
            boolean r3 = java.util.Objects.equals(r3, r4)
            if (r3 == 0) goto L22
            r3 = 1
            return r3
        L22:
            return r0
    }

    public final boolean b(int r1) {
            r0 = this;
            I3.w0[] r0 = r0.f22052b
            r0 = r0[r1]
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }
}
