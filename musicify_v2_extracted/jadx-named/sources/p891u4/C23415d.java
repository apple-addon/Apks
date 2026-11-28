package p891u4;

import com.google.android.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.EOFException;
import java.io.IOException;
import p047C3.C0497K;
import p112F3.C1255m;
import p521Z3.C8196j;

/* JADX INFO: renamed from: u4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23415d {

    /* JADX INFO: renamed from: a */
    public final C23416e f78185a = new C23416e();

    /* JADX INFO: renamed from: b */
    public final C0497K f78186b = new C0497K(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);

    /* JADX INFO: renamed from: c */
    public int f78187c = -1;

    /* JADX INFO: renamed from: d */
    public int f78188d;

    /* JADX INFO: renamed from: e */
    public boolean f78189e;

    /* JADX INFO: renamed from: a */
    public final int m29707a(int i10) {
        int i11;
        int i12 = 0;
        this.f78188d = 0;
        do {
            int i13 = this.f78188d;
            int i14 = i10 + i13;
            C23416e c23416e = this.f78185a;
            if (i14 >= c23416e.f78192c) {
                break;
            }
            int[] iArr = c23416e.f78195f;
            this.f78188d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29708b(C8196j c8196j) throws IOException {
        int i10;
        C1255m.m2211y(c8196j != null);
        boolean z10 = this.f78189e;
        C0497K c0497k = this.f78186b;
        if (z10) {
            this.f78189e = false;
            c0497k.m880K(0);
        }
        while (!this.f78189e) {
            int i11 = this.f78187c;
            C23416e c23416e = this.f78185a;
            if (i11 < 0) {
                if (c23416e.m29710b(c8196j, -1L) && c23416e.m29709a(c8196j, true)) {
                    int iM29707a = c23416e.f78193d;
                    if ((c23416e.f78190a & 1) == 1 && c0497k.f1633c == 0) {
                        iM29707a += m29707a(0);
                        i10 = this.f78188d;
                    } else {
                        i10 = 0;
                    }
                    try {
                        c8196j.m10730h(iM29707a, false);
                        this.f78187c = i10;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iM29707a2 = m29707a(this.f78187c);
            int i12 = this.f78187c + this.f78188d;
            if (iM29707a2 > 0) {
                c0497k.m886c(c0497k.f1633c + iM29707a2);
                c8196j.readFully(c0497k.f1631a, c0497k.f1633c, iM29707a2, false);
                c0497k.m882M(c0497k.f1633c + iM29707a2);
                this.f78189e = c23416e.f78195f[i12 + (-1)] != 255;
            }
            if (i12 == c23416e.f78192c) {
                i12 = -1;
            }
            this.f78187c = i12;
        }
        return true;
    }
}
