package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f33459a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            return cVar.f33460a - cVar2.f33460a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        public abstract boolean a(int i10, int i11);

        public abstract boolean b(int i10, int i11);

        public Object c(int i10, int i11) {
            return null;
        }

        public abstract int d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f33461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f33462c;

        public c(int i10, int i11, int i12) {
            this.f33460a = i10;
            this.f33461b = i11;
            this.f33462c = i12;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f33463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f33464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f33465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f33466d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f33467e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f33468f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f33469g;

        public d(b bVar, ArrayList arrayList, int[] iArr, int[] iArr2) {
            int[] iArr3;
            int[] iArr4;
            b bVar2;
            int i10;
            int i11;
            this.f33463a = arrayList;
            this.f33464b = iArr;
            this.f33465c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f33466d = bVar;
            int iE = bVar.e();
            this.f33467e = iE;
            int iD = bVar.d();
            this.f33468f = iD;
            this.f33469g = true;
            c cVar = arrayList.isEmpty() ? null : (c) arrayList.get(0);
            if (cVar == null || cVar.f33460a != 0 || cVar.f33461b != 0) {
                arrayList.add(0, new c(0, 0, 0));
            }
            arrayList.add(new c(iE, iD, 0));
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                iArr3 = this.f33465c;
                iArr4 = this.f33464b;
                bVar2 = this.f33466d;
                if (!zHasNext) {
                    break;
                }
                c cVar2 = (c) it.next();
                for (int i12 = 0; i12 < cVar2.f33462c; i12++) {
                    int i13 = cVar2.f33460a + i12;
                    int i14 = cVar2.f33461b + i12;
                    int i15 = bVar2.a(i13, i14) ? 1 : 2;
                    iArr4[i13] = (i14 << 4) | i15;
                    iArr3[i14] = (i13 << 4) | i15;
                }
            }
            if (this.f33469g) {
                Iterator it2 = arrayList.iterator();
                int i16 = 0;
                while (it2.hasNext()) {
                    c cVar3 = (c) it2.next();
                    while (true) {
                        i10 = cVar3.f33460a;
                        if (i16 < i10) {
                            if (iArr4[i16] == 0) {
                                int size = arrayList.size();
                                int i17 = 0;
                                for (int i18 = 0; i18 < size; i18++) {
                                    c cVar4 = (c) arrayList.get(i18);
                                    while (true) {
                                        i11 = cVar4.f33461b;
                                        if (i17 < i11) {
                                            if (iArr3[i17] == 0 && bVar2.b(i16, i17)) {
                                                int i19 = bVar2.a(i16, i17) ? 8 : 4;
                                                iArr4[i16] = (i17 << 4) | i19;
                                                iArr3[i17] = i19 | (i16 << 4);
                                                break;
                                            }
                                            i17++;
                                        }
                                    }
                                    i17 = cVar4.f33462c + i11;
                                }
                            }
                            i16++;
                        }
                    }
                    i16 = cVar3.f33462c + i10;
                }
            }
        }

        public static f c(ArrayDeque arrayDeque, int i10, boolean z10) {
            f fVar;
            Iterator it = arrayDeque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    fVar = null;
                    break;
                }
                fVar = (f) it.next();
                if (fVar.f33470a == i10 && fVar.f33472c == z10) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                f fVar2 = (f) it.next();
                if (z10) {
                    fVar2.f33471b--;
                } else {
                    fVar2.f33471b++;
                }
            }
            return fVar;
        }

        public final int a(int i10) {
            int i11 = this.f33467e;
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(J3.r.d(i10, i11, "Index out of bounds - passed position = ", ", old list size = "));
            }
            int i12 = this.f33464b[i10];
            if ((i12 & 15) == 0) {
                return -1;
            }
            return i12 >> 4;
        }

        public final void b(p073d5.b bVar) {
            int[] iArr;
            b bVar2;
            int i10;
            int i11;
            ArrayList arrayList;
            d dVar = this;
            p073d5.a aVar = bVar instanceof p073d5.a ? (p073d5.a) bVar : new p073d5.a(bVar);
            ArrayDeque arrayDeque = new ArrayDeque();
            ArrayList arrayList2 = dVar.f33463a;
            boolean z10 = true;
            int size = arrayList2.size() - 1;
            int i12 = dVar.f33467e;
            int i13 = dVar.f33468f;
            int i14 = i12;
            while (size >= 0) {
                c cVar = (c) arrayList2.get(size);
                int i15 = cVar.f33460a;
                int i16 = cVar.f33462c;
                int i17 = i15 + i16;
                int i18 = cVar.f33461b;
                int i19 = i18 + i16;
                while (true) {
                    iArr = dVar.f33464b;
                    bVar2 = dVar.f33466d;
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
                        f fVarC = c(arrayDeque, i21, false);
                        if (fVarC != null) {
                            int i22 = (i12 - fVarC.f33471b) - 1;
                            aVar.e(i14, i22);
                            if ((i20 & 4) != 0) {
                                aVar.d(i22, z11 ? 1 : 0, bVar2.c(i14, i21));
                            }
                        } else {
                            arrayDeque.add(new f(i14, (i12 - i14) - (z11 ? 1 : 0), z11));
                        }
                    } else {
                        arrayList = arrayList2;
                        aVar.b(i14, z11 ? 1 : 0);
                        i12--;
                    }
                    arrayList2 = arrayList;
                    z10 = true;
                }
                ArrayList arrayList3 = arrayList2;
                while (i13 > i19) {
                    i13--;
                    int i23 = dVar.f33465c[i13];
                    if ((i23 & 12) != 0) {
                        int i24 = i23 >> 4;
                        f fVarC2 = c(arrayDeque, i24, true);
                        if (fVarC2 == null) {
                            arrayDeque.add(new f(i13, i12 - i14, false));
                            i11 = 0;
                        } else {
                            i11 = 0;
                            aVar.e((i12 - fVarC2.f33471b) - 1, i14);
                            if ((i23 & 4) != 0) {
                                aVar.d(i14, 1, bVar2.c(i24, i13));
                            }
                        }
                    } else {
                        i11 = i10;
                        aVar.a(i14, 1);
                        i12++;
                    }
                    dVar = this;
                    i10 = i11;
                }
                i14 = cVar.f33460a;
                int i25 = i14;
                int i26 = i18;
                while (i10 < i16) {
                    if ((iArr[i25] & 15) == 2) {
                        aVar.d(i25, 1, bVar2.c(i25, i26));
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
            aVar.c();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<T> {
        public abstract boolean a(T t9, T t10);

        public abstract boolean b(T t9, T t10);

        public Object c(T t9, T t10) {
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f33470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f33472c;

        public f(int i10, int i11, boolean z10) {
            this.f33470a = i10;
            this.f33471b = i11;
            this.f33472c = z10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33476d;

        public final int a() {
            return this.f33476d - this.f33475c;
        }

        public final int b() {
            return this.f33474b - this.f33473a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33480d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f33481e;

        public final int a() {
            return Math.min(this.f33479c - this.f33477a, this.f33480d - this.f33478b);
        }
    }

    public static d a(b bVar) {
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
        int iE = bVar.e();
        int iD = bVar.d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        g gVar2 = new g();
        int i21 = 0;
        gVar2.f33473a = 0;
        gVar2.f33474b = iE;
        gVar2.f33475c = 0;
        gVar2.f33476d = iD;
        arrayList2.add(gVar2);
        int i22 = iE + iD;
        int i23 = 1;
        int i24 = (((i22 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i24];
        int i25 = i24 / 2;
        int[] iArr2 = new int[i24];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            g gVar3 = (g) arrayList2.remove(arrayList2.size() - i23);
            if (gVar3.b() >= i23 && gVar3.a() >= i23) {
                int iA = ((gVar3.a() + gVar3.b()) + i23) / 2;
                int i26 = i23 + i25;
                iArr[i26] = gVar3.f33473a;
                iArr2[i26] = gVar3.f33474b;
                int i27 = i21;
                while (true) {
                    if (i27 >= iA) {
                        i10 = i25;
                        hVar = null;
                        break;
                    }
                    int i28 = Math.abs(gVar3.b() - gVar3.a()) % 2 == i23 ? i23 : i21;
                    int iB = gVar3.b() - gVar3.a();
                    int i29 = -i27;
                    int i30 = i29;
                    while (true) {
                        if (i30 > i27) {
                            i12 = i21;
                            i10 = i25;
                            i13 = iA;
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
                        int i31 = ((i19 - gVar3.f33473a) + gVar3.f33475c) - i30;
                        int i32 = (i27 == 0 || i19 != i18) ? i31 : i31 - 1;
                        int i33 = i30;
                        int i34 = i31;
                        int i35 = i19;
                        i13 = iA;
                        while (i35 < gVar3.f33474b && i34 < gVar3.f33476d && bVar.b(i35, i34)) {
                            i35++;
                            i34++;
                        }
                        iArr[i33 + i10] = i35;
                        if (i28 != 0) {
                            int i36 = iB - i33;
                            i20 = i28;
                            if (i36 >= i29 + 1 && i36 <= i27 - 1 && iArr2[i36 + i10] <= i35) {
                                hVar2 = new h();
                                hVar2.f33477a = i18;
                                hVar2.f33478b = i32;
                                hVar2.f33479c = i35;
                                hVar2.f33480d = i34;
                                i12 = 0;
                                hVar2.f33481e = false;
                                break;
                            }
                        } else {
                            i20 = i28;
                        }
                        i30 = i33 + 2;
                        i21 = 0;
                        i25 = i10;
                        iA = i13;
                        i28 = i20;
                    }
                    if (hVar2 != null) {
                        hVar = hVar2;
                        break;
                    }
                    int i37 = (gVar3.b() - gVar3.a()) % 2 == 0 ? 1 : i12;
                    int iB2 = gVar3.b() - gVar3.a();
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
                        int i39 = gVar3.f33476d - ((gVar3.f33474b - i15) - i38);
                        int i40 = (i27 == 0 || i15 != i14) ? i39 : i39 + 1;
                        int i41 = i37;
                        while (true) {
                            if (i15 > gVar3.f33473a && i39 > gVar3.f33475c) {
                                i16 = iB2;
                                if (!bVar.b(i15 - 1, i39 - 1)) {
                                    break;
                                }
                                i15--;
                                i39--;
                                iB2 = i16;
                            } else {
                                i16 = iB2;
                                break;
                            }
                        }
                        iArr2[i38 + i10] = i15;
                        if (i41 != 0 && (i17 = i16 - i38) >= i29 && i17 <= i27 && iArr[i17 + i10] >= i15) {
                            hVar3 = new h();
                            hVar3.f33477a = i15;
                            hVar3.f33478b = i39;
                            hVar3.f33479c = i14;
                            hVar3.f33480d = i40;
                            hVar3.f33481e = true;
                            break;
                        }
                        i38 += 2;
                        i37 = i41;
                        iB2 = i16;
                    }
                    if (hVar3 != null) {
                        hVar = hVar3;
                        break;
                    }
                    i27++;
                    i25 = i10;
                    iA = i13;
                    i23 = 1;
                    i21 = 0;
                }
            } else {
                i10 = i25;
                hVar = null;
                break;
            }
            if (hVar != null) {
                if (hVar.a() > 0) {
                    int i42 = hVar.f33480d;
                    int i43 = hVar.f33478b;
                    int i44 = i42 - i43;
                    int i45 = hVar.f33479c;
                    int i46 = hVar.f33477a;
                    int i47 = i45 - i46;
                    if (i44 == i47) {
                        cVar = new c(i46, i43, i47);
                    } else if (hVar.f33481e) {
                        cVar = new c(i46, i43, hVar.a());
                    } else {
                        cVar = i44 > i47 ? new c(i46, i43 + 1, hVar.a()) : new c(i46 + 1, i43, hVar.a());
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
                gVar.f33473a = gVar3.f33473a;
                gVar.f33475c = gVar3.f33475c;
                gVar.f33474b = hVar.f33477a;
                gVar.f33476d = hVar.f33478b;
                arrayList2.add(gVar);
                gVar3.f33474b = gVar3.f33474b;
                gVar3.f33476d = gVar3.f33476d;
                gVar3.f33473a = hVar.f33479c;
                gVar3.f33475c = hVar.f33480d;
                arrayList2.add(gVar3);
            } else {
                i11 = 1;
                arrayList3.add(gVar3);
            }
            i25 = i10;
            i23 = i11;
            i21 = 0;
        }
        Collections.sort(arrayList, f33459a);
        return new d(bVar, arrayList, iArr, iArr2);
    }
}
