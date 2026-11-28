package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.l0 f197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.nio.ByteBuffer[] f199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f200d;

    public k(Uf.l0 r2) {
            r1 = this;
            r1.<init>()
            r1.f197a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f198b = r2
            r2 = 0
            java.nio.ByteBuffer[] r0 = new java.nio.ByteBuffer[r2]
            r1.f199c = r0
            A3.l$a r0 = A3.l.a.f202e
            r1.f200d = r2
            return
    }

    public final A3.l.a a(A3.l.a r4) throws A3.l.c {
            r3 = this;
            A3.l$a r0 = A3.l.a.f202e
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L2f
            r0 = 0
        L9:
            Uf.l0 r1 = r3.f197a
            int r2 = r1.f22822d
            if (r0 >= r2) goto L2e
            java.lang.Object r1 = r1.get(r0)
            A3.l r1 = (A3.l) r1
            A3.l$a r2 = r1.a(r4)
            boolean r1 = r1.isActive()
            if (r1 == 0) goto L2b
            A3.l$a r4 = A3.l.a.f202e
            boolean r4 = r2.equals(r4)
            r4 = r4 ^ 1
            F3.m.y(r4)
            r4 = r2
        L2b:
            int r0 = r0 + 1
            goto L9
        L2e:
            return r4
        L2f:
            A3.l$c r3 = new A3.l$c
            r3.<init>(r4)
            throw r3
    }

    @java.lang.Deprecated
    public final void b() {
            r8 = this;
            A3.l$b r0 = A3.l.b.f207b
            java.util.ArrayList r1 = r8.f198b
            r1.clear()
            r2 = 0
            r8.f200d = r2
            long r3 = r0.f208a
            r0 = r2
        Ld:
            Uf.l0 r5 = r8.f197a
            int r6 = r5.f22822d
            if (r0 >= r6) goto L3e
            java.lang.Object r5 = r5.get(r0)
            A3.l r5 = (A3.l) r5
            A3.l$b r6 = new A3.l$b
            r6.<init>(r3)
            r5.c(r6)
            boolean r6 = r5.isActive()
            if (r6 != 0) goto L28
            goto L3b
        L28:
            long r3 = r5.b(r3)
            r6 = 0
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 < 0) goto L34
            r6 = 1
            goto L35
        L34:
            r6 = r2
        L35:
            F3.m.y(r6)
            r1.add(r5)
        L3b:
            int r0 = r0 + 1
            goto Ld
        L3e:
            int r0 = r1.size()
            java.nio.ByteBuffer[] r0 = new java.nio.ByteBuffer[r0]
            r8.f199c = r0
        L46:
            int r0 = r8.c()
            if (r2 > r0) goto L5d
            java.nio.ByteBuffer[] r0 = r8.f199c
            java.lang.Object r3 = r1.get(r2)
            A3.l r3 = (A3.l) r3
            java.nio.ByteBuffer r3 = r3.getOutput()
            r0[r2] = r3
            int r2 = r2 + 1
            goto L46
        L5d:
            return
    }

    public final int c() {
            r0 = this;
            java.nio.ByteBuffer[] r0 = r0.f199c
            int r0 = r0.length
            int r0 = r0 + (-1)
            return r0
    }

    public final boolean d() {
            r2 = this;
            boolean r0 = r2.f200d
            if (r0 == 0) goto L26
            java.util.ArrayList r0 = r2.f198b
            int r1 = r2.c()
            java.lang.Object r0 = r0.get(r1)
            A3.l r0 = (A3.l) r0
            boolean r0 = r0.isEnded()
            if (r0 == 0) goto L26
            java.nio.ByteBuffer[] r0 = r2.f199c
            int r2 = r2.c()
            r2 = r0[r2]
            boolean r2 = r2.hasRemaining()
            if (r2 != 0) goto L26
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }

    public final boolean e() {
            r0 = this;
            java.util.ArrayList r0 = r0.f198b
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L2b
        L3:
            boolean r0 = r5 instanceof A3.k
            r1 = 0
            if (r0 != 0) goto L9
            goto L27
        L9:
            A3.k r5 = (A3.k) r5
            Uf.l0 r4 = r4.f197a
            int r0 = r4.f22822d
            Uf.l0 r2 = r5.f197a
            int r2 = r2.f22822d
            if (r0 == r2) goto L16
            goto L27
        L16:
            r0 = r1
        L17:
            int r2 = r4.f22822d
            if (r0 >= r2) goto L2b
            java.lang.Object r2 = r4.get(r0)
            Uf.l0 r3 = r5.f197a
            java.lang.Object r3 = r3.get(r0)
            if (r2 == r3) goto L28
        L27:
            return r1
        L28:
            int r0 = r0 + 1
            goto L17
        L2b:
            r4 = 1
            return r4
    }

    public final void f(java.nio.ByteBuffer r10) {
            r9 = this;
            r0 = 1
            r1 = r0
        L2:
            if (r1 == 0) goto L87
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            int r4 = r9.c()
            if (r3 > r4) goto L84
            java.nio.ByteBuffer[] r4 = r9.f199c
            r4 = r4[r3]
            boolean r4 = r4.hasRemaining()
            if (r4 == 0) goto L19
            goto L81
        L19:
            java.util.ArrayList r4 = r9.f198b
            java.lang.Object r5 = r4.get(r3)
            A3.l r5 = (A3.l) r5
            boolean r6 = r5.isEnded()
            if (r6 == 0) goto L43
            java.nio.ByteBuffer[] r5 = r9.f199c
            r5 = r5[r3]
            boolean r5 = r5.hasRemaining()
            if (r5 != 0) goto L81
            int r5 = r9.c()
            if (r3 >= r5) goto L81
            int r5 = r3 + 1
            java.lang.Object r4 = r4.get(r5)
            A3.l r4 = (A3.l) r4
            r4.queueEndOfStream()
            goto L81
        L43:
            if (r3 <= 0) goto L4c
            java.nio.ByteBuffer[] r4 = r9.f199c
            int r6 = r3 + (-1)
            r4 = r4[r6]
            goto L56
        L4c:
            boolean r4 = r10.hasRemaining()
            if (r4 == 0) goto L54
            r4 = r10
            goto L56
        L54:
            java.nio.ByteBuffer r4 = A3.l.f201a
        L56:
            int r6 = r4.remaining()
            long r6 = (long) r6
            r5.queueInput(r4)
            java.nio.ByteBuffer[] r8 = r9.f199c
            java.nio.ByteBuffer r5 = r5.getOutput()
            r8[r3] = r5
            int r4 = r4.remaining()
            long r4 = (long) r4
            long r6 = r6 - r4
            r4 = 0
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 > 0) goto L7f
            java.nio.ByteBuffer[] r4 = r9.f199c
            r4 = r4[r3]
            boolean r4 = r4.hasRemaining()
            if (r4 == 0) goto L7d
            goto L7f
        L7d:
            r4 = r1
            goto L80
        L7f:
            r4 = r0
        L80:
            r2 = r2 | r4
        L81:
            int r3 = r3 + 1
            goto L7
        L84:
            r1 = r2
            goto L2
        L87:
            return
    }

    public final int hashCode() {
            r0 = this;
            Uf.l0 r0 = r0.f197a
            int r0 = r0.hashCode()
            return r0
    }
}
