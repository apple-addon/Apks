package Z3;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements InterfaceC2807o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2802j f27989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27990b;

    public K(C2802j c2802j, long j10) {
        this.f27989a = c2802j;
        F3.m.n(c2802j.f28092d >= j10);
        this.f27990b = j10;
    }

    @Override // Z3.InterfaceC2807o
    public final void advancePeekPosition(int i10) throws IOException {
        this.f27989a.c(i10, false);
    }

    @Override // Z3.InterfaceC2807o
    public final long getLength() {
        return this.f27989a.f28091c - this.f27990b;
    }

    @Override // Z3.InterfaceC2807o
    public final long getPeekPosition() {
        return this.f27989a.getPeekPosition() - this.f27990b;
    }

    @Override // Z3.InterfaceC2807o
    public final long getPosition() {
        return this.f27989a.f28092d - this.f27990b;
    }

    @Override // Z3.InterfaceC2807o
    public final boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f27989a.peekFully(bArr, i10, i11, z10);
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f27989a.read(bArr, i10, i11);
    }

    @Override // Z3.InterfaceC2807o
    public final boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f27989a.readFully(bArr, 0, i11, z10);
    }

    @Override // Z3.InterfaceC2807o
    public final void resetPeekPosition() {
        this.f27989a.f28094f = 0;
    }

    @Override // Z3.InterfaceC2807o
    public final void skipFully(int i10) throws IOException {
        this.f27989a.h(i10, false);
    }

    @Override // Z3.InterfaceC2807o
    public final void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f27989a.peekFully(bArr, i10, i11, false);
    }

    @Override // Z3.InterfaceC2807o
    public final void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f27989a.readFully(bArr, i10, i11, false);
    }
}
