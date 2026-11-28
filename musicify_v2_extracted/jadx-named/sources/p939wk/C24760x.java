package p939wk;

import bi.AbstractC10064c;
import java.util.ArrayList;
import java.util.RandomAccess;

/* JADX INFO: renamed from: wk.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24760x extends AbstractC10064c<C24745i> implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final C24745i[] f84296a;

    /* JADX INFO: renamed from: b */
    public final int[] f84297b;

    /* JADX INFO: renamed from: wk.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m30840a(long j10, C24742f c24742f, int i10, ArrayList arrayList, int i11, int i12, ArrayList arrayList2) {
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
                if (((C24745i) arrayList4.get(i17)).mo30760n() < i16) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            C24745i c24745i = (C24745i) arrayList.get(i11);
            C24745i c24745i2 = (C24745i) arrayList4.get(i12 - 1);
            if (i16 == c24745i.mo30760n()) {
                int iIntValue = ((Number) arrayList5.get(i11)).intValue();
                int i18 = i11 + 1;
                C24745i c24745i3 = (C24745i) arrayList4.get(i18);
                i13 = i18;
                i14 = iIntValue;
                c24745i = c24745i3;
            } else {
                i13 = i11;
                i14 = -1;
            }
            if (c24745i.mo30764s(i16) == c24745i2.mo30764s(i16)) {
                int iMin = Math.min(c24745i.mo30760n(), c24745i2.mo30760n());
                int i19 = 0;
                for (int i20 = i16; i20 < iMin && c24745i.mo30764s(i20) == c24745i2.mo30764s(i20); i20++) {
                    i19++;
                }
                long j12 = 4;
                long j13 = (c24742f.f84259b / j12) + j10 + ((long) 2) + ((long) i19) + 1;
                c24742f.m30784D0(-i19);
                c24742f.m30784D0(i14);
                int i21 = i16 + i19;
                while (i16 < i21) {
                    c24742f.m30784D0(c24745i.mo30764s(i16) & 255);
                    i16++;
                }
                if (i13 + 1 == i12) {
                    if (i21 != ((C24745i) arrayList4.get(i13)).mo30760n()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c24742f.m30784D0(((Number) arrayList5.get(i13)).intValue());
                    return;
                } else {
                    C24742f c24742f2 = new C24742f();
                    c24742f.m30784D0(((int) ((c24742f2.f84259b / j12) + j13)) * (-1));
                    m30840a(j13, c24742f2, i21, arrayList4, i13, i12, arrayList5);
                    c24742f.m30795f0(c24742f2);
                    return;
                }
            }
            int i22 = 1;
            for (int i23 = i13 + 1; i23 < i12; i23++) {
                if (((C24745i) arrayList4.get(i23 - 1)).mo30764s(i16) != ((C24745i) arrayList4.get(i23)).mo30764s(i16)) {
                    i22++;
                }
            }
            long j14 = 4;
            long j15 = (c24742f.f84259b / j14) + j10 + ((long) 2) + ((long) (i22 * 2));
            c24742f.m30784D0(i22);
            c24742f.m30784D0(i14);
            for (int i24 = i13; i24 < i12; i24++) {
                int iMo30764s = ((C24745i) arrayList4.get(i24)).mo30764s(i16);
                if (i24 == i13 || iMo30764s != ((C24745i) arrayList4.get(i24 - 1)).mo30764s(i16)) {
                    c24742f.m30784D0(iMo30764s & 255);
                }
            }
            C24742f c24742f3 = new C24742f();
            int i25 = i13;
            while (i25 < i12) {
                byte bMo30764s = ((C24745i) arrayList4.get(i25)).mo30764s(i16);
                int i26 = i25 + 1;
                int i27 = i26;
                while (true) {
                    if (i27 >= i12) {
                        i27 = i12;
                        break;
                    } else if (bMo30764s != ((C24745i) arrayList4.get(i27)).mo30764s(i16)) {
                        break;
                    } else {
                        i27++;
                    }
                }
                if (i26 == i27 && i16 + 1 == ((C24745i) arrayList4.get(i25)).mo30760n()) {
                    c24742f.m30784D0(((Number) arrayList5.get(i25)).intValue());
                    arrayList3 = arrayList5;
                    j11 = j15;
                    i15 = i27;
                } else {
                    c24742f.m30784D0(((int) ((c24742f3.f84259b / j14) + j15)) * (-1));
                    arrayList3 = arrayList5;
                    j11 = j15;
                    i15 = i27;
                    m30840a(j11, c24742f3, i16 + 1, arrayList, i25, i15, arrayList3);
                    arrayList4 = arrayList;
                }
                j15 = j11;
                i25 = i15;
                arrayList5 = arrayList3;
            }
            c24742f.m30795f0(c24742f3);
        }
    }

    public C24760x(C24745i[] c24745iArr, int[] iArr) {
        this.f84296a = c24745iArr;
        this.f84297b = iArr;
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C24745i) {
            return super.contains((C24745i) obj);
        }
        return false;
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f84296a.length;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        return this.f84296a[i10];
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C24745i) {
            return super.indexOf((C24745i) obj);
        }
        return -1;
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C24745i) {
            return super.lastIndexOf((C24745i) obj);
        }
        return -1;
    }
}
