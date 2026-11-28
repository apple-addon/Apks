package p360R3;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import p047C3.C0497K;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.InterfaceC1241C;
import p112F3.InterfaceC1248f;
import p521Z3.InterfaceC8183M;

/* JADX INFO: renamed from: R3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4993p implements InterfaceC1248f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1248f f16999a;

    /* JADX INFO: renamed from: b */
    public final int f17000b;

    /* JADX INFO: renamed from: c */
    public final C4962F.b f17001c;

    /* JADX INFO: renamed from: d */
    public final byte[] f17002d;

    /* JADX INFO: renamed from: e */
    public int f17003e;

    public C4993p(InterfaceC1248f interfaceC1248f, int i10, C4962F.b bVar) {
        C1255m.m2200n(i10 > 0);
        this.f16999a = interfaceC1248f;
        this.f17000b = i10;
        this.f17001c = bVar;
        this.f17002d = new byte[1];
        this.f17003e = i10;
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: a */
    public final void mo2165a(InterfaceC1241C interfaceC1241C) {
        interfaceC1241C.getClass();
        this.f16999a.mo2165a(interfaceC1241C);
    }

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) {
        throw new UnsupportedOperationException();
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p112F3.InterfaceC1248f
    public final Map<String, List<String>> getResponseHeaders() {
        return this.f16999a.getResponseHeaders();
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        return this.f16999a.getUri();
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        long jMax;
        int i12 = this.f17003e;
        InterfaceC1248f interfaceC1248f = this.f16999a;
        if (i12 == 0) {
            byte[] bArr2 = this.f17002d;
            int i13 = 0;
            if (interfaceC1248f.read(bArr2, 0, 1) != -1) {
                int i14 = (bArr2[0] & 255) << 4;
                if (i14 != 0) {
                    byte[] bArr3 = new byte[i14];
                    int i15 = i14;
                    while (i15 > 0) {
                        int i16 = interfaceC1248f.read(bArr3, i13, i15);
                        if (i16 != -1) {
                            i13 += i16;
                            i15 -= i16;
                        }
                    }
                    while (i14 > 0 && bArr3[i14 - 1] == 0) {
                        i14--;
                    }
                    if (i14 > 0) {
                        C0497K c0497k = new C0497K(bArr3, i14);
                        C4962F.b bVar = this.f17001c;
                        if (bVar.f16768l) {
                            Map<String, String> map = C4962F.f16708u0;
                            jMax = Math.max(C4962F.this.m7209n(true), bVar.f16765i);
                        } else {
                            jMax = bVar.f16765i;
                        }
                        long j10 = jMax;
                        int iM885a = c0497k.m885a();
                        InterfaceC8183M interfaceC8183M = bVar.f16767k;
                        interfaceC8183M.getClass();
                        interfaceC8183M.mo7219b(iM885a, c0497k);
                        interfaceC8183M.mo5384e(j10, 1, iM885a, 0, null);
                        bVar.f16768l = true;
                    }
                }
                this.f17003e = this.f17000b;
            }
            return -1;
        }
        int i17 = interfaceC1248f.read(bArr, i10, Math.min(this.f17003e, i11));
        if (i17 != -1) {
            this.f17003e -= i17;
        }
        return i17;
    }
}
