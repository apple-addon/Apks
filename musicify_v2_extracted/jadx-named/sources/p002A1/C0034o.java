package p002A1;

import android.text.Layout;
import android.text.TextUtils;
import bi.C10076o;
import com.google.android.exoplayer2.C16311C;
import java.text.Bidi;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p170I.C2084W;
import p179I8.C2316a;
import p869s7.C23116x;

/* JADX INFO: renamed from: A1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0034o {

    /* JADX INFO: renamed from: a */
    public final Layout f106a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f107b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f108c;

    /* JADX INFO: renamed from: d */
    public final boolean[] f109d;

    /* JADX INFO: renamed from: e */
    public char[] f110e;

    /* JADX INFO: renamed from: A1.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f111a;

        /* JADX INFO: renamed from: b */
        public final int f112b;

        /* JADX INFO: renamed from: c */
        public final boolean f113c;

        public a(int i10, int i11, boolean z10) {
            this.f111a = i10;
            this.f112b = i11;
            this.f113c = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f111a == aVar.f111a && this.f112b == aVar.f112b && this.f113c == aVar.f113c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f113c) + C2084W.m3470a(this.f112b, Integer.hashCode(this.f111a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BidiRun(start=");
            sb2.append(this.f111a);
            sb2.append(", end=");
            sb2.append(this.f112b);
            sb2.append(", isRtl=");
            return C2316a.m3648a(sb2, this.f113c, ')');
        }
    }

    public C0034o(Layout layout) {
        this.f106a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iM2857N = C1708A.m2857N(this.f106a.getText(), '\n', length, 4);
            length = iM2857N < 0 ? this.f106a.getText().length() : iM2857N + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.f106a.getText().length());
        this.f107b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(null);
        }
        this.f108c = arrayList2;
        this.f109d = new boolean[this.f107b.size()];
        this.f107b.size();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX INFO: renamed from: a */
    public final Bidi m111a(int i10) {
        Bidi bidi;
        boolean[] zArr = this.f109d;
        boolean z10 = zArr[i10];
        ArrayList arrayList = this.f108c;
        if (z10) {
            return (Bidi) arrayList.get(i10);
        }
        ArrayList arrayList2 = this.f107b;
        int iIntValue = i10 == 0 ? 0 : ((Number) arrayList2.get(i10 - 1)).intValue();
        int iIntValue2 = ((Number) arrayList2.get(i10)).intValue();
        int i11 = iIntValue2 - iIntValue;
        char[] cArr = this.f110e;
        if (cArr == null || cArr.length < i11) {
            cArr = new char[i11];
        }
        char[] cArr2 = cArr;
        Layout layout = this.f106a;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i11)) {
            bidi = new Bidi(cArr2, 0, null, 0, i11, layout.getParagraphDirection(layout.getLineForOffset(m115e(i10))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList.set(i10, bidi);
        zArr[i10] = true;
        if (bidi != null) {
            char[] cArr3 = this.f110e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f110e = cArr2;
        return bidi;
    }

    /* JADX INFO: renamed from: b */
    public final float m112b(int i10, boolean z10) {
        Layout layout = this.f106a;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i10));
        if (i10 > lineEnd) {
            i10 = lineEnd;
        }
        return z10 ? layout.getPrimaryHorizontal(i10) : layout.getSecondaryHorizontal(i10);
    }

    /* JADX INFO: renamed from: c */
    public final float m113c(int i10, boolean z10, boolean z11) {
        int i11;
        int i12;
        if (!z11) {
            return m112b(i10, z10);
        }
        Layout layout = this.f106a;
        int iM29406d = C23116x.m29406d(layout, i10, z11);
        int lineStart = layout.getLineStart(iM29406d);
        int lineEnd = layout.getLineEnd(iM29406d);
        if (i10 != lineStart && i10 != lineEnd) {
            return m112b(i10, z10);
        }
        if (i10 == 0 || i10 == layout.getText().length()) {
            return m112b(i10, z10);
        }
        int iM114d = m114d(i10, z11);
        boolean z12 = layout.getParagraphDirection(layout.getLineForOffset(m115e(iM114d))) == -1;
        int iM116f = m116f(lineEnd, lineStart);
        int iM115e = m115e(iM114d);
        int i13 = lineStart - iM115e;
        int i14 = iM116f - iM115e;
        Bidi bidiM111a = m111a(iM114d);
        Bidi bidiCreateLineBidi = bidiM111a != null ? bidiM111a.createLineBidi(i13, i14) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z10 || z12 == zIsRtlCharAt) {
                z12 = !z12;
            }
            return i10 == lineStart ? z12 : !z12 ? layout.getLineLeft(iM29406d) : layout.getLineRight(iM29406d);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        a[] aVarArr = new a[runCount];
        for (int i15 = 0; i15 < runCount; i15++) {
            aVarArr[i15] = new a(bidiCreateLineBidi.getRunStart(i15) + lineStart, bidiCreateLineBidi.getRunLimit(i15) + lineStart, bidiCreateLineBidi.getRunLevel(i15) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i16 = 0; i16 < runCount2; i16++) {
            bArr[i16] = (byte) bidiCreateLineBidi.getRunLevel(i16);
        }
        Bidi.reorderVisually(bArr, 0, aVarArr, 0, runCount);
        if (i10 == lineStart) {
            int i17 = 0;
            while (true) {
                if (i17 >= runCount) {
                    i12 = -1;
                    break;
                }
                if (aVarArr[i17].f111a == i10) {
                    i12 = i17;
                    break;
                }
                i17++;
            }
            boolean z13 = (z10 || z12 == aVarArr[i12].f113c) ? !z12 : z12;
            if (i12 == 0 && z13) {
                return layout.getLineLeft(iM29406d);
            }
            if (i12 != runCount - 1 || z13) {
                return z13 ? layout.getPrimaryHorizontal(aVarArr[i12 - 1].f111a) : layout.getPrimaryHorizontal(aVarArr[i12 + 1].f111a);
            }
            return layout.getLineRight(iM29406d);
        }
        int iM116f2 = i10 > iM116f ? m116f(i10, lineStart) : i10;
        int i18 = 0;
        while (true) {
            if (i18 >= runCount) {
                i11 = -1;
                break;
            }
            if (aVarArr[i18].f112b == iM116f2) {
                i11 = i18;
                break;
            }
            i18++;
        }
        boolean z14 = (z10 || z12 == aVarArr[i11].f113c) ? z12 : !z12;
        if (i11 == 0 && z14) {
            return layout.getLineLeft(iM29406d);
        }
        if (i11 != runCount - 1 || z14) {
            return z14 ? layout.getPrimaryHorizontal(aVarArr[i11 - 1].f112b) : layout.getPrimaryHorizontal(aVarArr[i11 + 1].f112b);
        }
        return layout.getLineRight(iM29406d);
    }

    /* JADX INFO: renamed from: d */
    public final int m114d(int i10, boolean z10) {
        ArrayList arrayList = this.f107b;
        int iM14387q = C10076o.m14387q(arrayList, Integer.valueOf(i10));
        int i11 = iM14387q < 0 ? -(iM14387q + 1) : iM14387q + 1;
        if (z10 && i11 > 0) {
            int i12 = i11 - 1;
            if (i10 == ((Number) arrayList.get(i12)).intValue()) {
                return i12;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: e */
    public final int m115e(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return ((Number) this.f107b.get(i10 - 1)).intValue();
    }

    /* JADX INFO: renamed from: f */
    public final int m116f(int i10, int i11) {
        while (i10 > i11) {
            char cCharAt = this.f106a.getText().charAt(i10 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((C19981l.m26526h(cCharAt, C16311C.ROLE_FLAG_EASY_TO_READ) < 0 || C19981l.m26526h(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i10;
            }
            i10--;
        }
        return i10;
    }
}
