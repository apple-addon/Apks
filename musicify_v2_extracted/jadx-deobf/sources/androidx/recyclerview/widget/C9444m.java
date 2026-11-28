package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import p195J3.C2521r;
import p596d5.C18050a;
import p596d5.InterfaceC18051b;

/* JADX INFO: renamed from: androidx.recyclerview.widget.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9444m {

    /* JADX INFO: renamed from: a */
    public static final a f33966a = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            return cVar.f33967a - cVar2.f33967a;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo8634a(int i10, int i11);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo8635b(int i10, int i11);

        /* JADX INFO: renamed from: c */
        public Object mo8636c(int i10, int i11) {
            return null;
        }

        /* JADX INFO: renamed from: d */
        public abstract int mo8637d();

        /* JADX INFO: renamed from: e */
        public abstract int mo8638e();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final int f33967a;

        /* JADX INFO: renamed from: b */
        public final int f33968b;

        /* JADX INFO: renamed from: c */
        public final int f33969c;

        public c(int i10, int i11, int i12) {
            this.f33967a = i10;
            this.f33968b = i11;
            this.f33969c = i12;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final ArrayList f33970a;

        /* JADX INFO: renamed from: b */
        public final int[] f33971b;

        /* JADX INFO: renamed from: c */
        public final int[] f33972c;

        /* JADX INFO: renamed from: d */
        public final b f33973d;

        /* JADX INFO: renamed from: e */
        public final int f33974e;

        /* JADX INFO: renamed from: f */
        public final int f33975f;

        /* JADX INFO: renamed from: g */
        public final boolean f33976g;

        public d(b bVar, ArrayList arrayList, int[] iArr, int[] iArr2) {
            int[] iArr3;
            int[] iArr4;
            b bVar2;
            int i10;
            int i11;
            this.f33970a = arrayList;
            this.f33971b = iArr;
            this.f33972c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f33973d = bVar;
            int iMo8638e = bVar.mo8638e();
            this.f33974e = iMo8638e;
            int iMo8637d = bVar.mo8637d();
            this.f33975f = iMo8637d;
            this.f33976g = true;
            c cVar = arrayList.isEmpty() ? null : (c) arrayList.get(0);
            if (cVar == null || cVar.f33967a != 0 || cVar.f33968b != 0) {
                arrayList.add(0, new c(0, 0, 0));
            }
            arrayList.add(new c(iMo8638e, iMo8637d, 0));
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                iArr3 = this.f33972c;
                iArr4 = this.f33971b;
                bVar2 = this.f33973d;
                if (!zHasNext) {
                    break;
                }
                c cVar2 = (c) it.next();
                for (int i12 = 0; i12 < cVar2.f33969c; i12++) {
                    int i13 = cVar2.f33967a + i12;
                    int i14 = cVar2.f33968b + i12;
                    int i15 = bVar2.mo8634a(i13, i14) ? 1 : 2;
                    iArr4[i13] = (i14 << 4) | i15;
                    iArr3[i14] = (i13 << 4) | i15;
                }
            }
            if (this.f33976g) {
                Iterator it2 = arrayList.iterator();
                int i16 = 0;
                while (it2.hasNext()) {
                    c cVar3 = (c) it2.next();
                    while (true) {
                        i10 = cVar3.f33967a;
                        if (i16 < i10) {
                            if (iArr4[i16] == 0) {
                                int size = arrayList.size();
                                int i17 = 0;
                                for (int i18 = 0; i18 < size; i18++) {
                                    c cVar4 = (c) arrayList.get(i18);
                                    while (true) {
                                        i11 = cVar4.f33968b;
                                        if (i17 < i11) {
                                            if (iArr3[i17] == 0 && bVar2.mo8635b(i16, i17)) {
                                                int i19 = bVar2.mo8634a(i16, i17) ? 8 : 4;
                                                iArr4[i16] = (i17 << 4) | i19;
                                                iArr3[i17] = i19 | (i16 << 4);
                                                break;
                                            }
                                            i17++;
                                        }
                                    }
                                    i17 = cVar4.f33969c + i11;
                                }
                            }
                            i16++;
                        }
                    }
                    i16 = cVar3.f33969c + i10;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public static f m13732c(ArrayDeque arrayDeque, int i10, boolean z10) {
            f fVar;
            Iterator it = arrayDeque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    fVar = null;
                    break;
                }
                fVar = (f) it.next();
                if (fVar.f33977a == i10 && fVar.f33979c == z10) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                f fVar2 = (f) it.next();
                if (z10) {
                    fVar2.f33978b--;
                } else {
                    fVar2.f33978b++;
                }
            }
            return fVar;
        }

        /* JADX INFO: renamed from: a */
        public final int m13733a(int i10) {
            int i11 = this.f33974e;
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "Index out of bounds - passed position = ", ", old list size = "));
            }
            int i12 = this.f33971b[i10];
            if ((i12 & 15) == 0) {
                return -1;
            }
            return i12 >> 4;
        }

        /* JADX INFO: renamed from: b */
        public final void m13734b(InterfaceC18051b interfaceC18051b) {
            int[] iArr;
            b bVar;
            int i10;
            int i11;
            ArrayList arrayList;
            d dVar = this;
            C18050a c18050a = interfaceC18051b instanceof C18050a ? (C18050a) interfaceC18051b : new C18050a(interfaceC18051b);
            ArrayDeque arrayDeque = new ArrayDeque();
            ArrayList arrayList2 = dVar.f33970a;
            boolean z10 = true;
            int size = arrayList2.size() - 1;
            int i12 = dVar.f33974e;
            int i13 = dVar.f33975f;
            int i14 = i12;
            while (size >= 0) {
                c cVar = (c) arrayList2.get(size);
                int i15 = cVar.f33967a;
                int i16 = cVar.f33969c;
                int i17 = i15 + i16;
                int i18 = cVar.f33968b;
                int i19 = i18 + i16;
                while (true) {
                    iArr = dVar.f33971b;
                    bVar = dVar.f33973d;
                    boolean z11 = z10;
                    i10 = 0;
                    if (i14 <= i17) {
                        break;
                    }
                    i14--;
                    int i20 = iArr[i14];
                    if ((i20 & 12) != 0) {
                        arrayList = arrayList2;
                        int i21 = i20 >> 4;
                        f fVarM13732c = m13732c(arrayDeque, i21, false);
                        if (fVarM13732c != null) {
                            int i22 = (i12 - fVarM13732c.f33978b) - 1;
                            c18050a.mo8626e(i14, i22);
                            if ((i20 & 4) != 0) {
                                c18050a.mo8625d(i22, z11 ? 1 : 0, bVar.mo8636c(i14, i21));
                            }
                        } else {
                            arrayDeque.add(new f(i14, (i12 - i14) - (z11 ? 1 : 0), z11));
                        }
                    } else {
                        arrayList = arrayList2;
                        c18050a.mo8624b(i14, z11 ? 1 : 0);
                        i12--;
                    }
                    arrayList2 = arrayList;
                    z10 = true;
                }
                ArrayList arrayList3 = arrayList2;
                while (i13 > i19) {
                    i13--;
                    int i23 = dVar.f33972c[i13];
                    if ((i23 & 12) != 0) {
                        int i24 = i23 >> 4;
                        f fVarM13732c2 = m13732c(arrayDeque, i24, true);
                        if (fVarM13732c2 == null) {
                            arrayDeque.add(new f(i13, i12 - i14, false));
                            i11 = 0;
                        } else {
                            i11 = 0;
                            c18050a.mo8626e((i12 - fVarM13732c2.f33978b) - 1, i14);
                            if ((i23 & 4) != 0) {
                                c18050a.mo8625d(i14, 1, bVar.mo8636c(i24, i13));
                            }
                        }
                    } else {
                        i11 = i10;
                        c18050a.mo8623a(i14, 1);
                        i12++;
                    }
                    dVar = this;
                    i10 = i11;
                }
                i14 = cVar.f33967a;
                int i25 = i14;
                int i26 = i18;
                while (i10 < i16) {
                    if ((iArr[i25] & 15) == 2) {
                        c18050a.mo8625d(i25, 1, bVar.mo8636c(i25, i26));
                    }
                    i25++;
                    i26++;
                    i10++;
                }
                size--;
                dVar = this;
                z10 = true;
                i13 = i18;
                arrayList2 = arrayList3;
            }
            c18050a.m24065c();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<T> {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo13735a(T t9, T t10);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo13736b(T t9, T t10);

        /* JADX INFO: renamed from: c */
        public Object mo13737c(T t9, T t10) {
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a */
        public final int f33977a;

        /* JADX INFO: renamed from: b */
        public int f33978b;

        /* JADX INFO: renamed from: c */
        public final boolean f33979c;

        public f(int i10, int i11, boolean z10) {
            this.f33977a = i10;
            this.f33978b = i11;
            this.f33979c = z10;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g {

        /* JADX INFO: renamed from: a */
        public int f33980a;

        /* JADX INFO: renamed from: b */
        public int f33981b;

        /* JADX INFO: renamed from: c */
        public int f33982c;

        /* JADX INFO: renamed from: d */
        public int f33983d;

        /* JADX INFO: renamed from: a */
        public final int m13738a() {
            return this.f33983d - this.f33982c;
        }

        /* JADX INFO: renamed from: b */
        public final int m13739b() {
            return this.f33981b - this.f33980a;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.m$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h {

        /* JADX INFO: renamed from: a */
        public int f33984a;

        /* JADX INFO: renamed from: b */
        public int f33985b;

        /* JADX INFO: renamed from: c */
        public int f33986c;

        /* JADX INFO: renamed from: d */
        public int f33987d;

        /* JADX INFO: renamed from: e */
        public boolean f33988e;

        /* JADX INFO: renamed from: a */
        public final int m13740a() {
            return Math.min(this.f33986c - this.f33984a, this.f33987d - this.f33985b);
        }
    }

    /* JADX INFO: renamed from: a */
    public static d m13731a(b bVar) {
        int i10;
        h hVar;
        int i11;
        g gVar;
        c cVar;
        int i12;
        int i13;
        h hVar2;
        h hVar3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int iMo8638e = bVar.mo8638e();
        int iMo8637d = bVar.mo8637d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        g gVar2 = new g();
        int i21 = 0;
        gVar2.f33980a = 0;
        gVar2.f33981b = iMo8638e;
        gVar2.f33982c = 0;
        gVar2.f33983d = iMo8637d;
        arrayList2.add(gVar2);
        int i22 = iMo8638e + iMo8637d;
        int i23 = 1;
        int i24 = (((i22 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i24];
        int i25 = i24 / 2;
        int[] iArr2 = new int[i24];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            g gVar3 = (g) arrayList2.remove(arrayList2.size() - i23);
            if (gVar3.m13739b() >= i23 && gVar3.m13738a() >= i23) {
                int iM13738a = ((gVar3.m13738a() + gVar3.m13739b()) + i23) / 2;
                int i26 = i23 + i25;
                iArr[i26] = gVar3.f33980a;
                iArr2[i26] = gVar3.f33981b;
                int i27 = i21;
                while (true) {
                    if (i27 >= iM13738a) {
                        i10 = i25;
                        hVar = null;
                        break;
                    }
                    int i28 = Math.abs(gVar3.m13739b() - gVar3.m13738a()) % 2 == i23 ? i23 : i21;
                    int iM13739b = gVar3.m13739b() - gVar3.m13738a();
                    int i29 = -i27;
                    int i30 = i29;
                    while (true) {
                        if (i30 > i27) {
                            i12 = i21;
                            i10 = i25;
                            i13 = iM13738a;
                            hVar2 = null;
                            break;
                        }
                        if (i30 == i29 || (i30 != i27 && iArr[i30 + 1 + i25] > iArr[(i30 - 1) + i25])) {
                            i18 = iArr[i30 + 1 + i25];
                            i19 = i18;
                        } else {
                            i18 = iArr[(i30 - 1) + i25];
                            i19 = i18 + 1;
                        }
                        i10 = i25;
                        int i31 = ((i19 - gVar3.f33980a) + gVar3.f33982c) - i30;
                        int i32 = (i27 == 0 || i19 != i18) ? i31 : i31 - 1;
                        int i33 = i30;
                        int i34 = i31;
                        int i35 = i19;
                        i13 = iM13738a;
                        while (i35 < gVar3.f33981b && i34 < gVar3.f33983d && bVar.mo8635b(i35, i34)) {
                            i35++;
                            i34++;
                        }
                        iArr[i33 + i10] = i35;
                        if (i28 != 0) {
                            int i36 = iM13739b - i33;
                            i20 = i28;
                            if (i36 >= i29 + 1 && i36 <= i27 - 1 && iArr2[i36 + i10] <= i35) {
                                hVar2 = new h();
                                hVar2.f33984a = i18;
                                hVar2.f33985b = i32;
                                hVar2.f33986c = i35;
                                hVar2.f33987d = i34;
                                i12 = 0;
                                hVar2.f33988e = false;
                                break;
                            }
                        } else {
                            i20 = i28;
                        }
                        i30 = i33 + 2;
                        i21 = 0;
                        i25 = i10;
                        iM13738a = i13;
                        i28 = i20;
                    }
                    if (hVar2 != null) {
                        hVar = hVar2;
                        break;
                    }
                    int i37 = (gVar3.m13739b() - gVar3.m13738a()) % 2 == 0 ? 1 : i12;
                    int iM13739b2 = gVar3.m13739b() - gVar3.m13738a();
                    int i38 = i29;
                    while (true) {
                        if (i38 > i27) {
                            hVar3 = null;
                            break;
                        }
                        if (i38 == i29 || (i38 != i27 && iArr2[i38 + 1 + i10] < iArr2[(i38 - 1) + i10])) {
                            i14 = iArr2[i38 + 1 + i10];
                            i15 = i14;
                        } else {
                            i14 = iArr2[(i38 - 1) + i10];
                            i15 = i14 - 1;
                        }
                        int i39 = gVar3.f33983d - ((gVar3.f33981b - i15) - i38);
                        int i40 = (i27 == 0 || i15 != i14) ? i39 : i39 + 1;
                        int i41 = i37;
                        while (true) {
                            if (i15 > gVar3.f33980a && i39 > gVar3.f33982c) {
                                i16 = iM13739b2;
                                if (!bVar.mo8635b(i15 - 1, i39 - 1)) {
                                    break;
                                }
                                i15--;
                                i39--;
                                iM13739b2 = i16;
                            } else {
                                i16 = iM13739b2;
                                break;
                            }
                        }
                        iArr2[i38 + i10] = i15;
                        if (i41 != 0 && (i17 = i16 - i38) >= i29 && i17 <= i27 && iArr[i17 + i10] >= i15) {
                            hVar3 = new h();
                            hVar3.f33984a = i15;
                            hVar3.f33985b = i39;
                            hVar3.f33986c = i14;
                            hVar3.f33987d = i40;
                            hVar3.f33988e = true;
                            break;
                        }
                        i38 += 2;
                        i37 = i41;
                        iM13739b2 = i16;
                    }
                    if (hVar3 != null) {
                        hVar = hVar3;
                        break;
                    }
                    i27++;
                    i25 = i10;
                    iM13738a = i13;
                    i23 = 1;
                    i21 = 0;
                }
            } else {
                i10 = i25;
                hVar = null;
                break;
            }
            if (hVar != null) {
                if (hVar.m13740a() > 0) {
                    int i42 = hVar.f33987d;
                    int i43 = hVar.f33985b;
                    int i44 = i42 - i43;
                    int i45 = hVar.f33986c;
                    int i46 = hVar.f33984a;
                    int i47 = i45 - i46;
                    if (i44 == i47) {
                        cVar = new c(i46, i43, i47);
                    } else if (hVar.f33988e) {
                        cVar = new c(i46, i43, hVar.m13740a());
                    } else {
                        cVar = i44 > i47 ? new c(i46, i43 + 1, hVar.m13740a()) : new c(i46 + 1, i43, hVar.m13740a());
                    }
                    arrayList.add(cVar);
                }
                if (arrayList3.isEmpty()) {
                    gVar = new g();
                    i11 = 1;
                } else {
                    i11 = 1;
                    gVar = (g) arrayList3.remove(arrayList3.size() - 1);
                }
                gVar.f33980a = gVar3.f33980a;
                gVar.f33982c = gVar3.f33982c;
                gVar.f33981b = hVar.f33984a;
                gVar.f33983d = hVar.f33985b;
                arrayList2.add(gVar);
                gVar3.f33981b = gVar3.f33981b;
                gVar3.f33983d = gVar3.f33983d;
                gVar3.f33980a = hVar.f33986c;
                gVar3.f33982c = hVar.f33987d;
                arrayList2.add(gVar3);
            } else {
                i11 = 1;
                arrayList3.add(gVar3);
            }
            i25 = i10;
            i23 = i11;
            i21 = 0;
        }
        Collections.sort(arrayList, f33966a);
        return new d(bVar, arrayList, iArr, iArr2);
    }
}
