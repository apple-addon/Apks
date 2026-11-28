package F3;

import C3.d0;
import android.net.Uri;
import android.util.Base64;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f3735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f3736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3738h;

    @Override // F3.f
    public final long b(n nVar) throws IOException {
        e(nVar);
        this.f3735e = nVar;
        Uri uriNormalizeScheme = nVar.f3759a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        m.q("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        int i10 = d0.f1720a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new p509z3.B(J3.C.e(uriNormalizeScheme, "Unexpected URI format: "), null, true, 0);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f3736f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw new p509z3.B(A.b.e("Error while parsing Base64 encoded string: ", str), e10, true, 0);
            }
        } else {
            this.f3736f = URLDecoder.decode(str, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        byte[] bArr = this.f3736f;
        long length = bArr.length;
        long j10 = nVar.f3764f;
        if (j10 > length) {
            this.f3736f = null;
            throw new k(2008);
        }
        int i11 = (int) j10;
        this.f3737g = i11;
        int length2 = bArr.length - i11;
        this.f3738h = length2;
        long j11 = nVar.f3765g;
        if (j11 != -1) {
            this.f3738h = (int) Math.min(length2, j11);
        }
        f(nVar);
        return j11 != -1 ? j11 : this.f3738h;
    }

    @Override // F3.f
    public final void close() {
        if (this.f3736f != null) {
            this.f3736f = null;
            d();
        }
        this.f3735e = null;
    }

    @Override // F3.f
    public final Uri getUri() {
        n nVar = this.f3735e;
        if (nVar != null) {
            return nVar.f3759a;
        }
        return null;
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f3738h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        byte[] bArr2 = this.f3736f;
        int i13 = d0.f1720a;
        System.arraycopy(bArr2, this.f3737g, bArr, i10, iMin);
        this.f3737g += iMin;
        this.f3738h -= iMin;
        c(iMin);
        return iMin;
    }
}
