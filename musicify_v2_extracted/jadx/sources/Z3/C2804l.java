package Z3;

import java.io.EOFException;
import java.io.IOException;
import p509z3.InterfaceC7050m;

/* JADX INFO: renamed from: Z3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2804l implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28107a = new byte[4096];

    @Override // Z3.M
    public final int c(InterfaceC7050m interfaceC7050m, int i10, boolean z10) throws IOException {
        byte[] bArr = this.f28107a;
        int i11 = interfaceC7050m.read(bArr, 0, Math.min(bArr.length, i10));
        if (i11 != -1) {
            return i11;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // Z3.M
    public final void d(C3.K k10, int i10, int i11) {
        k10.O(i10);
    }

    @Override // Z3.M
    public final void f(p509z3.r rVar) {
    }

    @Override // Z3.M
    public final void e(long j10, int i10, int i11, int i12, M.a aVar) {
    }
}
