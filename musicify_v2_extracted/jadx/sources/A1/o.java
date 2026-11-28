package A1;

import I.W;
import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Layout f145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean[] f148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char[] f149e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f152c;

        public a(int i10, int i11, boolean z10) {
            this.f150a = i10;
            this.f151b = i11;
            this.f152c = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f150a == aVar.f150a && this.f151b == aVar.f151b && this.f152c == aVar.f152c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f152c) + W.a(this.f151b, Integer.hashCode(this.f150a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BidiRun(start=");
            sb2.append(this.f150a);
            sb2.append(", end=");
            sb2.append(this.f151b);
            sb2.append(", isRtl=");
            return I8.a.a(sb2, this.f152c, ')');
        }
    }

    public o(Layout layout) {
        this.f145a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iN = Gj.A.N(this.f145a.getText(), '\n', length, 4);
            length = iN < 0 ? this.f145a.getText().length() : iN + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.f145a.getText().length());
        this.f146b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(null);
        }
        this.f147c = arrayList2;
        this.f148d = new boolean[this.f146b.size()];
        this.f146b.size();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    public final Bidi a(int i10) {
        Bidi bidi;
        boolean[] zArr = this.f148d;
        boolean z10 = zArr[i10];
        ArrayList arrayList = this.f147c;
        if (z10) {
            return (Bidi) arrayList.get(i10);
        }
        ArrayList arrayList2 = this.f146b;
        int iIntValue = i10 == 0 ? 0 : ((Number) arrayList2.get(i10 - 1)).intValue();
        int iIntValue2 = ((Number) arrayList2.get(i10)).intValue();
        int i11 = iIntValue2 - iIntValue;
        char[] cArr = this.f149e;
        if (cArr == null || cArr.length < i11) {
            cArr = new char[i11];
        }
        char[] cArr2 = cArr;
        Layout layout = this.f145a;
        TextUtils.getChars(layout.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i11)) {
            bidi = new Bidi(cArr2, 0, null, 0, i11, layout.getParagraphDirection(layout.getLineForOffset(e(i10))) == -1 ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        arrayList.set(i10, bidi);
        zArr[i10] = true;
        if (bidi != null) {
            char[] cArr3 = this.f149e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f149e = cArr2;
        return bidi;
    }

    public final float b(int i10, boolean z10) {
        Layout layout = this.f145a;
        int lineEnd = layout.getLineEnd(layout.getLineForOffset(i10));
        if (i10 > lineEnd) {
            i10 = lineEnd;
        }
        return z10 ? layout.getPrimaryHorizontal(i10) : layout.getSecondaryHorizontal(i10);
    }

    public final float c(int i10, boolean z10, boolean z11) {
        int i11;
        int i12;
        if (!z11) {
            return b(i10, z10);
        }
        Layout layout = this.f145a;
        int iD = p378s7.x.d(layout, i10, z11);
        int lineStart = layout.getLineStart(iD);
        int lineEnd = layout.getLineEnd(iD);
        if (i10 != lineStart && i10 != lineEnd) {
            return b(i10, z10);
        }
        if (i10 == 0 || i10 == layout.getText().length()) {
            return b(i10, z10);
        }
        int iD2 = d(i10, z11);
        boolean z12 = layout.getParagraphDirection(layout.getLineForOffset(e(iD2))) == -1;
        int iF = f(lineEnd, lineStart);
        int iE = e(iD2);
        int i13 = lineStart - iE;
        int i14 = iF - iE;
        Bidi bidiA = a(iD2);
        Bidi bidiCreateLineBidi = bidiA != null ? bidiA.createLineBidi(i13, i14) : null;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart);
            if (z10 || z12 == zIsRtlCharAt) {
                z12 = !z12;
            }
            return i10 == lineStart ? z12 : !z12 ? layout.getLineLeft(iD) : layout.getLineRight(iD);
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
                if (aVarArr[i17].f150a == i10) {
                    i12 = i17;
                    break;
                }
                i17++;
            }
            boolean z13 = (z10 || z12 == aVarArr[i12].f152c) ? !z12 : z12;
            if (i12 == 0 && z13) {
                return layout.getLineLeft(iD);
            }
            if (i12 != runCount - 1 || z13) {
                return z13 ? layout.getPrimaryHorizontal(aVarArr[i12 - 1].f150a) : layout.getPrimaryHorizontal(aVarArr[i12 + 1].f150a);
            }
            return layout.getLineRight(iD);
        }
        int iF2 = i10 > iF ? f(i10, lineStart) : i10;
        int i18 = 0;
        while (true) {
            if (i18 >= runCount) {
                i11 = -1;
                break;
            }
            if (aVarArr[i18].f151b == iF2) {
                i11 = i18;
                break;
            }
            i18++;
        }
        boolean z14 = (z10 || z12 == aVarArr[i11].f152c) ? z12 : !z12;
        if (i11 == 0 && z14) {
            return layout.getLineLeft(iD);
        }
        if (i11 != runCount - 1 || z14) {
            return z14 ? layout.getPrimaryHorizontal(aVarArr[i11 - 1].f151b) : layout.getPrimaryHorizontal(aVarArr[i11 + 1].f151b);
        }
        return layout.getLineRight(iD);
    }

    public final int d(int i10, boolean z10) {
        ArrayList arrayList = this.f146b;
        int iQ = p042bi.o.q(arrayList, Integer.valueOf(i10));
        int i11 = iQ < 0 ? -(iQ + 1) : iQ + 1;
        if (z10 && i11 > 0) {
            int i12 = i11 - 1;
            if (i10 == ((Number) arrayList.get(i12)).intValue()) {
                return i12;
            }
        }
        return i11;
    }

    public final int e(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return ((Number) this.f146b.get(i10 - 1)).intValue();
    }

    public final int f(int i10, int i11) {
        while (i10 > i11) {
            char cCharAt = this.f145a.getText().charAt(i10 - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != 5760 && ((kotlin.jvm.internal.l.h(cCharAt, com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) < 0 || kotlin.jvm.internal.l.h(cCharAt, 8202) > 0 || cCharAt == 8199) && cCharAt != 8287 && cCharAt != 12288)) {
                return i10;
            }
            i10--;
        }
        return i10;
    }
}
