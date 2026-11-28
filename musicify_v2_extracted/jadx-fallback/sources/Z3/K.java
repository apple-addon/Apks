package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements Z3.InterfaceC2807o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.C2802j f27989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27990b;

    public K(Z3.C2802j r3, long r4) {
            r2 = this;
            r2.<init>()
            r2.f27989a = r3
            long r0 = r3.f28092d
            int r3 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r3 < 0) goto Ld
            r3 = 1
            goto Le
        Ld:
            r3 = 0
        Le:
            F3.m.n(r3)
            r2.f27990b = r4
            return
    }

    @Override // Z3.InterfaceC2807o
    public final void advancePeekPosition(int r2) throws java.io.IOException {
            r1 = this;
            r0 = 0
            Z3.j r1 = r1.f27989a
            r1.c(r2, r0)
            return
    }

    @Override // Z3.InterfaceC2807o
    public final long getLength() {
            r4 = this;
            Z3.j r0 = r4.f27989a
            long r0 = r0.f28091c
            long r2 = r4.f27990b
            long r0 = r0 - r2
            return r0
    }

    @Override // Z3.InterfaceC2807o
    public final long getPeekPosition() {
            r4 = this;
            Z3.j r0 = r4.f27989a
            long r0 = r0.getPeekPosition()
            long r2 = r4.f27990b
            long r0 = r0 - r2
            return r0
    }

    @Override // Z3.InterfaceC2807o
    public final long getPosition() {
            r4 = this;
            Z3.j r0 = r4.f27989a
            long r0 = r0.f28092d
            long r2 = r4.f27990b
            long r0 = r0 - r2
            return r0
    }

    @Override // Z3.InterfaceC2807o
    public final void peekFully(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            r0 = 0
            Z3.j r1 = r1.f27989a
            r1.peekFully(r2, r3, r4, r0)
            return
    }

    @Override // Z3.InterfaceC2807o
    public final boolean peekFully(byte[] r1, int r2, int r3, boolean r4) throws java.io.IOException {
            r0 = this;
            Z3.j r0 = r0.f27989a
            boolean r0 = r0.peekFully(r1, r2, r3, r4)
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r1, int r2, int r3) throws java.io.IOException {
            r0 = this;
            Z3.j r0 = r0.f27989a
            int r0 = r0.read(r1, r2, r3)
            return r0
    }

    @Override // Z3.InterfaceC2807o
    public final void readFully(byte[] r2, int r3, int r4) throws java.io.IOException {
            r1 = this;
            r0 = 0
            Z3.j r1 = r1.f27989a
            r1.readFully(r2, r3, r4, r0)
            return
    }

    @Override // Z3.InterfaceC2807o
    public final boolean readFully(byte[] r1, int r2, int r3, boolean r4) throws java.io.IOException {
            r0 = this;
            r2 = 0
            Z3.j r0 = r0.f27989a
            boolean r0 = r0.readFully(r1, r2, r3, r4)
            return r0
    }

    @Override // Z3.InterfaceC2807o
    public final void resetPeekPosition() {
            r1 = this;
            r0 = 0
            Z3.j r1 = r1.f27989a
            r1.f28094f = r0
            return
    }

    @Override // Z3.InterfaceC2807o
    public final void skipFully(int r2) throws java.io.IOException {
            r1 = this;
            r0 = 0
            Z3.j r1 = r1.f27989a
            r1.h(r2, r0)
            return
    }
}
