package p521Z3;

import java.io.EOFException;
import java.io.IOException;
import p047C3.C0497K;
import p987z3.C25739r;
import p987z3.InterfaceC25734m;

/* JADX INFO: renamed from: Z3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8198l implements InterfaceC8183M {

    /* JADX INFO: renamed from: a */
    public final byte[] f28504a = new byte[4096];

    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: c */
    public final int mo5382c(InterfaceC25734m interfaceC25734m, int i10, boolean z10) throws IOException {
        byte[] bArr = this.f28504a;
        int i11 = interfaceC25734m.read(bArr, 0, Math.min(bArr.length, i10));
        if (i11 != -1) {
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: d */
    public final void mo5383d(C0497K c0497k, int i10, int i11) {
        c0497k.m884O(i10);
    }

    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: f */
    public final void mo5385f(C25739r c25739r) {
    }

    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: e */
    public final void mo5384e(long j10, int i10, int i11, int i12, InterfaceC8183M.a aVar) {
    }
}
