package p985z1;

import p118F9.C1361g;
import p150H.C1787a;
import p170I.C2084W;
import p292Nj.C4130u0;
import p419U0.C6544d;
import p902ui.C23539j;

/* JADX INFO: renamed from: z1.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25690u {

    /* JADX INFO: renamed from: a */
    public final C25670b f88328a;

    /* JADX INFO: renamed from: b */
    public final int f88329b;

    /* JADX INFO: renamed from: c */
    public final int f88330c;

    /* JADX INFO: renamed from: d */
    public final int f88331d;

    /* JADX INFO: renamed from: e */
    public final int f88332e;

    /* JADX INFO: renamed from: f */
    public final float f88333f;

    /* JADX INFO: renamed from: g */
    public final float f88334g;

    public C25690u(C25670b c25670b, int i10, int i11, int i12, int i13, float f10, float f11) {
        this.f88328a = c25670b;
        this.f88329b = i10;
        this.f88330c = i11;
        this.f88331d = i12;
        this.f88332e = i13;
        this.f88333f = f10;
        this.f88334g = f11;
    }

    /* JADX INFO: renamed from: a */
    public final C6544d m32047a(C6544d c6544d) {
        return c6544d.m8829k((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(this.f88333f)) & 4294967295L));
    }

    /* JADX INFO: renamed from: b */
    public final long m32048b(long j10, boolean z10) {
        if (z10) {
            long j11 = C25664W.f88245b;
            if (C25664W.m31987c(j10, j11)) {
                return j11;
            }
        }
        int i10 = C25664W.f88246c;
        int i11 = this.f88329b;
        return C4130u0.m6260d(((int) (j10 >> 32)) + i11, ((int) (j10 & 4294967295L)) + i11);
    }

    /* JADX INFO: renamed from: c */
    public final C6544d m32049c(C6544d c6544d) {
        float f10 = -this.f88333f;
        return c6544d.m8829k((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
    }

    /* JADX INFO: renamed from: d */
    public final int m32050d(int i10) {
        int i11 = this.f88330c;
        int i12 = this.f88329b;
        return C23539j.m29860h(i10, i12, i11) - i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25690u)) {
            return false;
        }
        C25690u c25690u = (C25690u) obj;
        return this.f88328a.equals(c25690u.f88328a) && this.f88329b == c25690u.f88329b && this.f88330c == c25690u.f88330c && this.f88331d == c25690u.f88331d && this.f88332e == c25690u.f88332e && Float.compare(this.f88333f, c25690u.f88333f) == 0 && Float.compare(this.f88334g, c25690u.f88334g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f88334g) + C1361g.m2290b(this.f88333f, C2084W.m3470a(this.f88332e, C2084W.m3470a(this.f88331d, C2084W.m3470a(this.f88330c, C2084W.m3470a(this.f88329b, this.f88328a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphInfo(paragraph=");
        sb2.append(this.f88328a);
        sb2.append(", startIndex=");
        sb2.append(this.f88329b);
        sb2.append(", endIndex=");
        sb2.append(this.f88330c);
        sb2.append(", startLineIndex=");
        sb2.append(this.f88331d);
        sb2.append(", endLineIndex=");
        sb2.append(this.f88332e);
        sb2.append(", top=");
        sb2.append(this.f88333f);
        sb2.append(", bottom=");
        return C1787a.m3019e(sb2, this.f88334g, ')');
    }
}
