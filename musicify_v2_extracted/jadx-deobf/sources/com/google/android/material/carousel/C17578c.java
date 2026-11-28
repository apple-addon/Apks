package com.google.android.material.carousel;

import gf.AbstractC18763g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p195J3.C2491c;
import p195J3.C2533x;
import p491Xe.C7829b;

/* JADX INFO: renamed from: com.google.android.material.carousel.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17578c {

    /* JADX INFO: renamed from: a */
    public final C17577b f55990a;

    /* JADX INFO: renamed from: b */
    public final List<C17577b> f55991b;

    /* JADX INFO: renamed from: c */
    public final List<C17577b> f55992c;

    /* JADX INFO: renamed from: d */
    public final float[] f55993d;

    /* JADX INFO: renamed from: e */
    public final float[] f55994e;

    /* JADX INFO: renamed from: f */
    public final float f55995f;

    /* JADX INFO: renamed from: g */
    public final float f55996g;

    public C17578c(C17577b c17577b, ArrayList arrayList, ArrayList arrayList2) {
        this.f55990a = c17577b;
        this.f55991b = Collections.unmodifiableList(arrayList);
        this.f55992c = Collections.unmodifiableList(arrayList2);
        float f10 = ((C17577b) C2491c.m3973b(1, arrayList)).m22301b().f55982a - c17577b.m22301b().f55982a;
        this.f55995f = f10;
        float f11 = c17577b.m22303d().f55982a - ((C17577b) C2491c.m3973b(1, arrayList2)).m22303d().f55982a;
        this.f55996g = f11;
        this.f55993d = m22308d(f10, arrayList, true);
        this.f55994e = m22308d(f11, arrayList2, false);
    }

    /* JADX INFO: renamed from: d */
    public static float[] m22308d(float f10, ArrayList arrayList, boolean z10) {
        int size = arrayList.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            C17577b c17577b = (C17577b) arrayList.get(i11);
            C17577b c17577b2 = (C17577b) arrayList.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z10 ? c17577b2.m22301b().f55982a - c17577b.m22301b().f55982a : c17577b.m22303d().f55982a - c17577b2.m22303d().f55982a) / f10);
            i10++;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: e */
    public static C17577b m22309e(C17577b c17577b, int i10, int i11, float f10, int i12, int i13, float f11) {
        ArrayList arrayList = new ArrayList(c17577b.f55970b);
        arrayList.add(i11, (C17577b.b) arrayList.remove(i10));
        C17577b.a aVar = new C17577b.a(c17577b.f55969a, f11);
        float f12 = f10;
        int i14 = 0;
        while (i14 < arrayList.size()) {
            C17577b.b bVar = (C17577b.b) arrayList.get(i14);
            float f13 = bVar.f55985d;
            aVar.m22305b((f13 / 2.0f) + f12, bVar.f55984c, f13, i14 >= i12 && i14 <= i13, bVar.f55986e, bVar.f55987f, 0.0f, 0.0f);
            f12 += bVar.f55985d;
            i14++;
        }
        return aVar.m22307d();
    }

    /* JADX INFO: renamed from: f */
    public static C17577b m22310f(C17577b c17577b, float f10, float f11, boolean z10, float f12) {
        int i10;
        List<C17577b.b> list = c17577b.f55970b;
        ArrayList arrayList = new ArrayList(list);
        float f13 = c17577b.f55969a;
        C17577b.a aVar = new C17577b.a(f13, f11);
        Iterator<C17577b.b> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().f55986e) {
                i11++;
            }
        }
        float size = f10 / (list.size() - i11);
        float f14 = z10 ? f10 : 0.0f;
        int i12 = 0;
        while (i12 < arrayList.size()) {
            C17577b.b bVar = (C17577b.b) arrayList.get(i12);
            if (bVar.f55986e) {
                i10 = i12;
                aVar.m22305b(bVar.f55983b, bVar.f55984c, bVar.f55985d, false, true, bVar.f55987f, 0.0f, 0.0f);
            } else {
                i10 = i12;
                boolean z11 = i10 >= c17577b.f55971c && i10 <= c17577b.f55972d;
                float f15 = bVar.f55985d - size;
                float fM24894a = AbstractC18763g.m24894a(f15, f13, f12);
                float f16 = (f15 / 2.0f) + f14;
                float f17 = f16 - bVar.f55983b;
                float f18 = f17;
                if (!z10) {
                    f17 = 0.0f;
                }
                if (z10) {
                    f18 = 0.0f;
                }
                aVar.m22305b(f16, fM24894a, f15, z11, false, bVar.f55987f, f17, f18);
                f14 += f15;
            }
            i12 = i10 + 1;
        }
        return aVar.m22307d();
    }

    /* JADX INFO: renamed from: a */
    public final C17577b m22311a() {
        return (C17577b) C2533x.m4042b(1, this.f55992c);
    }

    /* JADX INFO: renamed from: b */
    public final C17577b m22312b(float f10, float f11, float f12) {
        float fM10266b;
        List<C17577b> list;
        float[] fArr;
        float[] fArr2;
        float f13 = this.f55995f;
        float f14 = f11 + f13;
        float f15 = this.f55996g;
        float f16 = f12 - f15;
        float f17 = m22313c().m22300a().f55988g;
        float f18 = m22311a().m22302c().f55989h;
        if (f13 == f17) {
            f14 += f17;
        }
        if (f15 == f18) {
            f16 -= f18;
        }
        if (f10 < f14) {
            fM10266b = C7829b.m10266b(1.0f, 0.0f, f11, f14, f10);
            list = this.f55991b;
            fArr = this.f55993d;
        } else {
            if (f10 <= f16) {
                return this.f55990a;
            }
            fM10266b = C7829b.m10266b(0.0f, 1.0f, f16, f12, f10);
            list = this.f55992c;
            fArr = this.f55994e;
        }
        int size = list.size();
        float f19 = fArr[0];
        int i10 = 1;
        while (true) {
            if (i10 >= size) {
                fArr2 = new float[]{0.0f, 0.0f, 0.0f};
                break;
            }
            float f20 = fArr[i10];
            if (fM10266b <= f20) {
                fArr2 = new float[]{C7829b.m10266b(0.0f, 1.0f, f19, f20, fM10266b), i10 - 1, i10};
                break;
            }
            i10++;
            f19 = f20;
        }
        C17577b c17577b = list.get((int) fArr2[1]);
        C17577b c17577b2 = list.get((int) fArr2[2]);
        float f21 = fArr2[0];
        if (c17577b.f55969a != c17577b2.f55969a) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<C17577b.b> list2 = c17577b.f55970b;
        int size2 = list2.size();
        List<C17577b.b> list3 = c17577b2.f55970b;
        if (size2 != list3.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list2.size(); i11++) {
            C17577b.b bVar = list2.get(i11);
            C17577b.b bVar2 = list3.get(i11);
            arrayList.add(new C17577b.b(C7829b.m10265a(bVar.f55982a, bVar2.f55982a, f21), C7829b.m10265a(bVar.f55983b, bVar2.f55983b, f21), C7829b.m10265a(bVar.f55984c, bVar2.f55984c, f21), C7829b.m10265a(bVar.f55985d, bVar2.f55985d, f21), false, 0.0f, 0.0f, 0.0f));
        }
        return new C17577b(c17577b.f55969a, arrayList, C7829b.m10267c(f21, c17577b.f55971c, c17577b2.f55971c), C7829b.m10267c(f21, c17577b.f55972d, c17577b2.f55972d));
    }

    /* JADX INFO: renamed from: c */
    public final C17577b m22313c() {
        return (C17577b) C2533x.m4042b(1, this.f55991b);
    }
}
