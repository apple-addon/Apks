package wk;

import java.util.ArrayList;
import java.util.RandomAccess;
import p042bi.AbstractC3139c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends AbstractC3139c<C6719i> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6719i[] f82451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f82452b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(long j10, C6716f c6716f, int i10, ArrayList arrayList, int i11, int i12, ArrayList arrayList2) {
            int i13;
            int i14;
            ArrayList arrayList3;
            long j11;
            int i15;
            int i16 = i10;
            ArrayList arrayList4 = arrayList;
            ArrayList arrayList5 = arrayList2;
            if (i11 >= i12) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i17 = i11; i17 < i12; i17++) {
                if (((C6719i) arrayList4.get(i17)).n() < i16) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            C6719i c6719i = (C6719i) arrayList.get(i11);
            C6719i c6719i2 = (C6719i) arrayList4.get(i12 - 1);
            if (i16 == c6719i.n()) {
                int iIntValue = ((Number) arrayList5.get(i11)).intValue();
                int i18 = i11 + 1;
                C6719i c6719i3 = (C6719i) arrayList4.get(i18);
                i13 = i18;
                i14 = iIntValue;
                c6719i = c6719i3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (c6719i.s(i16) == c6719i2.s(i16)) {
                int iMin = Math.min(c6719i.n(), c6719i2.n());
                int i19 = 0;
                for (int i20 = i16; i20 < iMin && c6719i.s(i20) == c6719i2.s(i20); i20++) {
                    i19++;
                }
                long j12 = 4;
                long j13 = (c6716f.f82414b / j12) + j10 + ((long) 2) + ((long) i19) + 1;
                c6716f.D0(-i19);
                c6716f.D0(i14);
                int i21 = i16 + i19;
                while (i16 < i21) {
                    c6716f.D0(c6719i.s(i16) & 255);
                    i16++;
                }
                if (i13 + 1 == i12) {
                    if (i21 != ((C6719i) arrayList4.get(i13)).n()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c6716f.D0(((Number) arrayList5.get(i13)).intValue());
                    return;
                } else {
                    C6716f c6716f2 = new C6716f();
                    c6716f.D0(((int) ((c6716f2.f82414b / j12) + j13)) * (-1));
                    a(j13, c6716f2, i21, arrayList4, i13, i12, arrayList5);
                    c6716f.f0(c6716f2);
                    return;
                }
            }
            int i22 = 1;
            for (int i23 = i13 + 1; i23 < i12; i23++) {
                if (((C6719i) arrayList4.get(i23 - 1)).s(i16) != ((C6719i) arrayList4.get(i23)).s(i16)) {
                    i22++;
                }
            }
            long j14 = 4;
            long j15 = (c6716f.f82414b / j14) + j10 + ((long) 2) + ((long) (i22 * 2));
            c6716f.D0(i22);
            c6716f.D0(i14);
            for (int i24 = i13; i24 < i12; i24++) {
                int iS = ((C6719i) arrayList4.get(i24)).s(i16);
                if (i24 == i13 || iS != ((C6719i) arrayList4.get(i24 - 1)).s(i16)) {
                    c6716f.D0(iS & 255);
                }
            }
            C6716f c6716f3 = new C6716f();
            int i25 = i13;
            while (i25 < i12) {
                byte bS = ((C6719i) arrayList4.get(i25)).s(i16);
                int i26 = i25 + 1;
                int i27 = i26;
                while (true) {
                    if (i27 >= i12) {
                        i27 = i12;
                        break;
                    } else if (bS != ((C6719i) arrayList4.get(i27)).s(i16)) {
                        break;
                    } else {
                        i27++;
                    }
                }
                if (i26 == i27 && i16 + 1 == ((C6719i) arrayList4.get(i25)).n()) {
                    c6716f.D0(((Number) arrayList5.get(i25)).intValue());
                    arrayList3 = arrayList5;
                    j11 = j15;
                    i15 = i27;
                } else {
                    c6716f.D0(((int) ((c6716f3.f82414b / j14) + j15)) * (-1));
                    arrayList3 = arrayList5;
                    j11 = j15;
                    i15 = i27;
                    a(j11, c6716f3, i16 + 1, arrayList, i25, i15, arrayList3);
                    arrayList4 = arrayList;
                }
                j15 = j11;
                i25 = i15;
                arrayList5 = arrayList3;
            }
            c6716f.f0(c6716f3);
        }
    }

    public x(C6719i[] c6719iArr, int[] iArr) {
        this.f82451a = c6719iArr;
        this.f82452b = iArr;
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C6719i) {
            return super.contains((C6719i) obj);
        }
        return false;
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f82451a.length;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        return this.f82451a[i10];
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C6719i) {
            return super.indexOf((C6719i) obj);
        }
        return -1;
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C6719i) {
            return super.lastIndexOf((C6719i) obj);
        }
        return -1;
    }
}
