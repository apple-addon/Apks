package com.google.android.material.carousel;

import J3.C1330c;
import J3.C1366x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p147gf.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f54536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<b> f54537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<b> f54538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f54539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f54540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f54541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f54542g;

    public c(b bVar, ArrayList arrayList, ArrayList arrayList2) {
        this.f54536a = bVar;
        this.f54537b = Collections.unmodifiableList(arrayList);
        this.f54538c = Collections.unmodifiableList(arrayList2);
        float f10 = ((b) C1330c.b(1, arrayList)).b().f54528a - bVar.b().f54528a;
        this.f54541f = f10;
        float f11 = bVar.d().f54528a - ((b) C1330c.b(1, arrayList2)).d().f54528a;
        this.f54542g = f11;
        this.f54539d = d(f10, arrayList, true);
        this.f54540e = d(f11, arrayList2, false);
    }

    public static float[] d(float f10, ArrayList arrayList, boolean z10) {
        int size = arrayList.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            b bVar = (b) arrayList.get(i11);
            b bVar2 = (b) arrayList.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z10 ? bVar2.b().f54528a - bVar.b().f54528a : bVar.d().f54528a - bVar2.d().f54528a) / f10);
            i10++;
        }
        return fArr;
    }

    public static b e(b bVar, int i10, int i11, float f10, int i12, int i13, float f11) {
        ArrayList arrayList = new ArrayList(bVar.f54516b);
        arrayList.add(i11, (b.C0633b) arrayList.remove(i10));
        b.a aVar = new b.a(bVar.f54515a, f11);
        float f12 = f10;
        int i14 = 0;
        while (i14 < arrayList.size()) {
            b.C0633b c0633b = (b.C0633b) arrayList.get(i14);
            float f13 = c0633b.f54531d;
            aVar.b((f13 / 2.0f) + f12, c0633b.f54530c, f13, i14 >= i12 && i14 <= i13, c0633b.f54532e, c0633b.f54533f, 0.0f, 0.0f);
            f12 += c0633b.f54531d;
            i14++;
        }
        return aVar.d();
    }

    public static b f(b bVar, float f10, float f11, boolean z10, float f12) {
        int i10;
        List<b.C0633b> list = bVar.f54516b;
        ArrayList arrayList = new ArrayList(list);
        float f13 = bVar.f54515a;
        b.a aVar = new b.a(f13, f11);
        Iterator<b.C0633b> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().f54532e) {
                i11++;
            }
        }
        float size = f10 / (list.size() - i11);
        float f14 = z10 ? f10 : 0.0f;
        int i12 = 0;
        while (i12 < arrayList.size()) {
            b.C0633b c0633b = (b.C0633b) arrayList.get(i12);
            if (c0633b.f54532e) {
                i10 = i12;
                aVar.b(c0633b.f54529b, c0633b.f54530c, c0633b.f54531d, false, true, c0633b.f54533f, 0.0f, 0.0f);
            } else {
                i10 = i12;
                boolean z11 = i10 >= bVar.f54517c && i10 <= bVar.f54518d;
                float f15 = c0633b.f54531d - size;
                float fA = g.a(f15, f13, f12);
                float f16 = (f15 / 2.0f) + f14;
                float f17 = f16 - c0633b.f54529b;
                float f18 = f17;
                if (!z10) {
                    f17 = 0.0f;
                }
                if (z10) {
                    f18 = 0.0f;
                }
                aVar.b(f16, fA, f15, z11, false, c0633b.f54533f, f17, f18);
                f14 += f15;
            }
            i12 = i10 + 1;
        }
        return aVar.d();
    }

    public final b a() {
        return (b) C1366x.b(1, this.f54538c);
    }

    public final b b(float f10, float f11, float f12) {
        float fB;
        List<b> list;
        float[] fArr;
        float[] fArr2;
        float f13 = this.f54541f;
        float f14 = f11 + f13;
        float f15 = this.f54542g;
        float f16 = f12 - f15;
        float f17 = c().a().f54534g;
        float f18 = a().c().f54535h;
        if (f13 == f17) {
            f14 += f17;
        }
        if (f15 == f18) {
            f16 -= f18;
        }
        if (f10 < f14) {
            fB = Xe.b.b(1.0f, 0.0f, f11, f14, f10);
            list = this.f54537b;
            fArr = this.f54539d;
        } else {
            if (f10 <= f16) {
                return this.f54536a;
            }
            fB = Xe.b.b(0.0f, 1.0f, f16, f12, f10);
            list = this.f54538c;
            fArr = this.f54540e;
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
            if (fB <= f20) {
                fArr2 = new float[]{Xe.b.b(0.0f, 1.0f, f19, f20, fB), i10 - 1, i10};
                break;
            }
            i10++;
            f19 = f20;
        }
        b bVar = list.get((int) fArr2[1]);
        b bVar2 = list.get((int) fArr2[2]);
        float f21 = fArr2[0];
        if (bVar.f54515a != bVar2.f54515a) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List<b.C0633b> list2 = bVar.f54516b;
        int size2 = list2.size();
        List<b.C0633b> list3 = bVar2.f54516b;
        if (size2 != list3.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list2.size(); i11++) {
            b.C0633b c0633b = list2.get(i11);
            b.C0633b c0633b2 = list3.get(i11);
            arrayList.add(new b.C0633b(Xe.b.a(c0633b.f54528a, c0633b2.f54528a, f21), Xe.b.a(c0633b.f54529b, c0633b2.f54529b, f21), Xe.b.a(c0633b.f54530c, c0633b2.f54530c, f21), Xe.b.a(c0633b.f54531d, c0633b2.f54531d, f21), false, 0.0f, 0.0f, 0.0f));
        }
        return new b(bVar.f54515a, arrayList, Xe.b.c(f21, bVar.f54517c, bVar2.f54517c), Xe.b.c(f21, bVar.f54518d, bVar2.f54518d));
    }

    public final b c() {
        return (b) C1366x.b(1, this.f54537b);
    }
}
