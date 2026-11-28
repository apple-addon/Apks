package p112F3;

import android.net.Uri;
import android.util.Base64;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import p000A.C0001b;
import p047C3.C0519d0;
import p195J3.C2448C;
import p987z3.C25701B;

/* JADX INFO: renamed from: F3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1247e extends AbstractC1244b {

    /* JADX INFO: renamed from: e */
    public C1256n f3746e;

    /* JADX INFO: renamed from: f */
    public byte[] f3747f;

    /* JADX INFO: renamed from: g */
    public int f3748g;

    /* JADX INFO: renamed from: h */
    public int f3749h;

    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws IOException {
        m2172e(c1256n);
        this.f3746e = c1256n;
        Uri uriNormalizeScheme = c1256n.f3770a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        C1255m.m2203q("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        int i10 = C0519d0.f1713a;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length != 2) {
            throw new C25701B(C2448C.m3856e(uriNormalizeScheme, "Unexpected URI format: "), null, true, 0);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f3747f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw new C25701B(C0001b.m5e("Error while parsing Base64 encoded string: ", str), e10, true, 0);
            }
        } else {
            this.f3747f = URLDecoder.decode(str, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
        }
        byte[] bArr = this.f3747f;
        long length = bArr.length;
        long j10 = c1256n.f3775f;
        if (j10 > length) {
            this.f3747f = null;
            throw new C1253k(2008);
        }
        int i11 = (int) j10;
        this.f3748g = i11;
        int length2 = bArr.length - i11;
        this.f3749h = length2;
        long j11 = c1256n.f3776g;
        if (j11 != -1) {
            this.f3749h = (int) Math.min(length2, j11);
        }
        m2173f(c1256n);
        return j11 != -1 ? j11 : this.f3749h;
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() {
        if (this.f3747f != null) {
            this.f3747f = null;
            m2171d();
        }
        this.f3746e = null;
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        C1256n c1256n = this.f3746e;
        if (c1256n != null) {
            return c1256n.f3770a;
        }
        return null;
    }

    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f3749h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        byte[] bArr2 = this.f3747f;
        int i13 = C0519d0.f1713a;
        System.arraycopy(bArr2, this.f3748g, bArr, i10, iMin);
        this.f3748g += iMin;
        this.f3749h -= iMin;
        m2170c(iMin);
        return iMin;
    }
}
