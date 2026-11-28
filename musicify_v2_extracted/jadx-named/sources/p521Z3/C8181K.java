package p521Z3;

import java.io.IOException;
import p112F3.C1255m;

/* JADX INFO: renamed from: Z3.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8181K implements InterfaceC8201o {

    /* JADX INFO: renamed from: a */
    public final C8196j f28385a;

    /* JADX INFO: renamed from: b */
    public final long f28386b;

    public C8181K(C8196j c8196j, long j10) {
        this.f28385a = c8196j;
        C1255m.m2200n(c8196j.f28489d >= j10);
        this.f28386b = j10;
    }

    @Override // p521Z3.InterfaceC8201o
    public final void advancePeekPosition(int i10) throws IOException {
        this.f28385a.m10725c(i10, false);
    }

    @Override // p521Z3.InterfaceC8201o
    public final long getLength() {
        return this.f28385a.f28488c - this.f28386b;
    }

    @Override // p521Z3.InterfaceC8201o
    public final long getPeekPosition() {
        return this.f28385a.getPeekPosition() - this.f28386b;
    }

    @Override // p521Z3.InterfaceC8201o
    public final long getPosition() {
        return this.f28385a.f28489d - this.f28386b;
    }

    @Override // p521Z3.InterfaceC8201o
    public final boolean peekFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f28385a.peekFully(bArr, i10, i11, z10);
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f28385a.read(bArr, i10, i11);
    }

    @Override // p521Z3.InterfaceC8201o
    public final boolean readFully(byte[] bArr, int i10, int i11, boolean z10) throws IOException {
        return this.f28385a.readFully(bArr, 0, i11, z10);
    }

    @Override // p521Z3.InterfaceC8201o
    public final void resetPeekPosition() {
        this.f28385a.f28491f = 0;
    }

    @Override // p521Z3.InterfaceC8201o
    public final void skipFully(int i10) throws IOException {
        this.f28385a.m10730h(i10, false);
    }

    @Override // p521Z3.InterfaceC8201o
    public final void peekFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f28385a.peekFully(bArr, i10, i11, false);
    }

    @Override // p521Z3.InterfaceC8201o
    public final void readFully(byte[] bArr, int i10, int i11) throws IOException {
        this.f28385a.readFully(bArr, i10, i11, false);
    }
}
