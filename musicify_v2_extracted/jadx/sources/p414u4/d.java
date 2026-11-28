package p414u4;

import C3.K;
import F3.m;
import Z3.C2802j;
import com.google.android.exoplayer2.extractor.ogg.OggPageHeader;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f76438a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f76439b = new K(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76440c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f76442e;

    public final int a(int i10) {
        int i11;
        int i12 = 0;
        this.f76441d = 0;
        do {
            int i13 = this.f76441d;
            int i14 = i10 + i13;
            e eVar = this.f76438a;
            if (i14 >= eVar.f76445c) {
                break;
            }
            int[] iArr = eVar.f76448f;
            this.f76441d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public final boolean b(C2802j c2802j) throws IOException {
        int i10;
        m.y(c2802j != null);
        boolean z10 = this.f76442e;
        K k10 = this.f76439b;
        if (z10) {
            this.f76442e = false;
            k10.K(0);
        }
        while (!this.f76442e) {
            int i11 = this.f76440c;
            e eVar = this.f76438a;
            if (i11 < 0) {
                if (eVar.b(c2802j, -1L) && eVar.a(c2802j, true)) {
                    int iA = eVar.f76446d;
                    if ((eVar.f76443a & 1) == 1 && k10.f1640c == 0) {
                        iA += a(0);
                        i10 = this.f76441d;
                    } else {
                        i10 = 0;
                    }
                    try {
                        c2802j.h(iA, false);
                        this.f76440c = i10;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.f76440c);
            int i12 = this.f76440c + this.f76441d;
            if (iA2 > 0) {
                k10.c(k10.f1640c + iA2);
                c2802j.readFully(k10.f1638a, k10.f1640c, iA2, false);
                k10.M(k10.f1640c + iA2);
                this.f76442e = eVar.f76448f[i12 + (-1)] != 255;
            }
            if (i12 == eVar.f76445c) {
                i12 = -1;
            }
            this.f76440c = i12;
        }
        return true;
    }
}
