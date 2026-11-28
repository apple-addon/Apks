package R3;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: R3.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1866p implements F3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.f f16787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.b f16789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16791e;

    public C1866p(F3.f fVar, int i10, F.b bVar) {
        F3.m.n(i10 > 0);
        this.f16787a = fVar;
        this.f16788b = i10;
        this.f16789c = bVar;
        this.f16790d = new byte[1];
        this.f16791e = i10;
    }

    @Override // F3.f
    public final void a(F3.C c10) {
        c10.getClass();
        this.f16787a.a(c10);
    }

    @Override // F3.f
    public final long b(F3.n nVar) {
        throw new UnsupportedOperationException();
    }

    @Override // F3.f
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // F3.f
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f16787a.getResponseHeaders();
    }

    @Override // F3.f
    public final Uri getUri() {
        return this.f16787a.getUri();
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        long jMax;
        int i12 = this.f16791e;
        F3.f fVar = this.f16787a;
        if (i12 == 0) {
            byte[] bArr2 = this.f16790d;
            int i13 = 0;
            if (fVar.read(bArr2, 0, 1) != -1) {
                int i14 = (bArr2[0] & 255) << 4;
                if (i14 != 0) {
                    byte[] bArr3 = new byte[i14];
                    int i15 = i14;
                    while (i15 > 0) {
                        int i16 = fVar.read(bArr3, i13, i15);
                        if (i16 != -1) {
                            i13 += i16;
                            i15 -= i16;
                        }
                    }
                    while (i14 > 0 && bArr3[i14 - 1] == 0) {
                        i14--;
                    }
                    if (i14 > 0) {
                        C3.K k10 = new C3.K(bArr3, i14);
                        F.b bVar = this.f16789c;
                        if (bVar.l) {
                            Map<String, String> map = F.f16506u0;
                            jMax = Math.max(F.this.n(true), bVar.f16562i);
                        } else {
                            jMax = bVar.f16562i;
                        }
                        long j10 = jMax;
                        int iA = k10.a();
                        Z3.M m10 = bVar.f16564k;
                        m10.getClass();
                        m10.b(iA, k10);
                        m10.e(j10, 1, iA, 0, null);
                        bVar.l = true;
                    }
                }
                this.f16791e = this.f16788b;
            }
            return -1;
        }
        int i17 = fVar.read(bArr, i10, Math.min(this.f16791e, i11));
        if (i17 != -1) {
            this.f16791e -= i17;
        }
        return i17;
    }
}
