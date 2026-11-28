package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements S1.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ck.q0 f58433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O1.l f58434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O1.n f58435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public O1.l f58436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public O1.j f58437e;

    public q(Ck.q0 r1) {
            r0 = this;
            r0.<init>()
            r0.f58433a = r1
            return
    }

    @Override // S1.S
    public final long a(O1.k r8, long r9, O1.n r11, long r12) {
            r7 = this;
            O1.j r0 = r7.f58437e
            if (r0 == 0) goto L27
            O1.l r1 = r7.f58434b
            r2 = 0
            if (r1 != 0) goto Lb
            r1 = r2
            goto L11
        Lb:
            long r3 = r1.f14406a
            boolean r1 = O1.l.b(r3, r9)
        L11:
            if (r1 == 0) goto L27
            O1.n r1 = r7.f58435c
            if (r1 != r11) goto L27
            O1.l r1 = r7.f58436d
            if (r1 != 0) goto L1c
            goto L22
        L1c:
            long r1 = r1.f14406a
            boolean r2 = O1.l.b(r1, r12)
        L22:
            if (r2 == 0) goto L27
            long r7 = r0.f14400a
            return r7
        L27:
            Ck.q0 r0 = r7.f58433a
            r1 = r8
            r2 = r9
            r4 = r11
            r5 = r12
            long r8 = r0.a(r1, r2, r4, r5)
            O1.l r10 = new O1.l
            r10.<init>(r2)
            r7.f58434b = r10
            r7.f58435c = r4
            O1.l r10 = new O1.l
            r10.<init>(r5)
            r7.f58436d = r10
            O1.j r10 = new O1.j
            r10.<init>(r8)
            r7.f58437e = r10
            return r8
    }
}
