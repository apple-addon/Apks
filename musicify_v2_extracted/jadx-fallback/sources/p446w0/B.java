package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f77968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f77969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f77970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f77971d;

    public B(long r1, long r3, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.f77968a = r1
            r0.f77969b = r3
            r0.f77970c = r5
            r0.f77971d = r7
            return
    }

    public static /* synthetic */ p446w0.B b(p446w0.B r9, long r10, long r12, int r14) {
            r14 = r14 & 2
            if (r14 == 0) goto L6
            long r12 = r9.f77969b
        L6:
            r3 = r12
            long r5 = r9.f77970c
            long r7 = r9.f77971d
            r0 = r9
            r1 = r10
            w0.B r9 = r0.a(r1, r3, r5, r7)
            return r9
    }

    public final p446w0.B a(long r10, long r12, long r14, long r16) {
            r9 = this;
            r1 = 16
            int r3 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r3 == 0) goto L8
            r3 = r10
            goto La
        L8:
            long r3 = r9.f77968a
        La:
            int r5 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r5 == 0) goto L10
            r5 = r12
            goto L12
        L10:
            long r5 = r9.f77969b
        L12:
            int r7 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r7 == 0) goto L18
            r7 = r14
            goto L1a
        L18:
            long r7 = r9.f77970c
        L1a:
            int r1 = (r16 > r1 ? 1 : (r16 == r1 ? 0 : -1))
            if (r1 == 0) goto L21
            r0 = r16
            goto L23
        L21:
            long r0 = r9.f77971d
        L23:
            w0.B r2 = new w0.B
            r16 = r0
            r9 = r2
            r10 = r3
            r12 = r5
            r14 = r7
            r9.<init>(r10, r12, r14, r16)
            r0 = r9
            return r0
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L3b
            boolean r2 = r7 instanceof p446w0.B
            if (r2 != 0) goto Lc
            goto L3b
        Lc:
            w0.B r7 = (p446w0.B) r7
            long r2 = r7.f77968a
            long r4 = r6.f77968a
            boolean r2 = V0.C2558y.c(r4, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.f77969b
            long r4 = r7.f77969b
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.f77970c
            long r4 = r7.f77970c
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.f77971d
            long r6 = r7.f77971d
            boolean r6 = V0.C2558y.c(r2, r6)
            if (r6 != 0) goto L3a
            return r1
        L3a:
            return r0
        L3b:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f77968a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f77969b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f77970c
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f77971d
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }
}
