package V4;

import F.C1093a;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f23470e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f23471a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f23474d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f23473c = new SparseBooleanArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1093a f23472b = new C1093a();

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements c {
        @Override // V4.b.c
        public final boolean a(float[] fArr) {
            float f10 = fArr[2];
            if (f10 < 0.95f && f10 > 0.05f) {
                float f11 = fArr[0];
                if (f11 < 10.0f || f11 > 37.0f || fArr[1] > 0.82f) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: V4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0244b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bitmap f23475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f23476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f23478d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f23479e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f23480f;

        public C0244b(Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.f23476b = arrayList;
            this.f23477c = 16;
            this.f23478d = 12544;
            this.f23479e = -1;
            ArrayList arrayList2 = new ArrayList();
            this.f23480f = arrayList2;
            if (bitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(b.f23470e);
            this.f23475a = bitmap;
            arrayList.add(V4.c.f23490d);
            arrayList.add(V4.c.f23491e);
            arrayList.add(V4.c.f23492f);
            arrayList.add(V4.c.f23493g);
            arrayList.add(V4.c.f23494h);
            arrayList.add(V4.c.f23495i);
        }

        public final b a() {
            int iMax;
            ArrayList arrayList;
            int i10;
            float f10;
            Bitmap bitmap = this.f23475a;
            if (bitmap == null) {
                throw new AssertionError();
            }
            int i11 = this.f23478d;
            double dSqrt = -1.0d;
            if (i11 > 0) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                if (height > i11) {
                    dSqrt = Math.sqrt(((double) i11) / ((double) height));
                }
            } else {
                int i12 = this.f23479e;
                if (i12 > 0 && (iMax = Math.max(bitmap.getWidth(), bitmap.getHeight())) > i12) {
                    dSqrt = ((double) i12) / ((double) iMax);
                }
            }
            int i13 = 0;
            Bitmap bitmapCreateScaledBitmap = dSqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dSqrt), (int) Math.ceil(((double) bitmap.getHeight()) * dSqrt), false);
            int width = bitmapCreateScaledBitmap.getWidth();
            int height2 = bitmapCreateScaledBitmap.getHeight();
            int[] iArr = new int[width * height2];
            bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
            int i14 = this.f23477c;
            ArrayList arrayList2 = this.f23480f;
            V4.a aVar = new V4.a(iArr, i14, arrayList2.isEmpty() ? null : (c[]) arrayList2.toArray(new c[arrayList2.size()]));
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
            ArrayList arrayList3 = aVar.f23457c;
            ArrayList arrayList4 = this.f23476b;
            b bVar = new b(arrayList3, arrayList4);
            int size = arrayList4.size();
            int i15 = 0;
            while (true) {
                SparseBooleanArray sparseBooleanArray = bVar.f23473c;
                if (i15 >= size) {
                    sparseBooleanArray.clear();
                    return bVar;
                }
                V4.c cVar = (V4.c) arrayList4.get(i15);
                float[] fArr = cVar.f23498c;
                int length = fArr.length;
                float f11 = 0.0f;
                float f12 = 0.0f;
                for (int i16 = i13; i16 < length; i16++) {
                    float f13 = fArr[i16];
                    if (f13 > 0.0f) {
                        f12 += f13;
                    }
                }
                if (f12 != 0.0f) {
                    int length2 = fArr.length;
                    for (int i17 = i13; i17 < length2; i17++) {
                        float f14 = fArr[i17];
                        if (f14 > 0.0f) {
                            fArr[i17] = f14 / f12;
                        }
                    }
                }
                C1093a c1093a = bVar.f23472b;
                ArrayList arrayList5 = bVar.f23471a;
                int size2 = arrayList5.size();
                int i18 = i13;
                float f15 = 0.0f;
                d dVar = null;
                while (i18 < size2) {
                    int i19 = i13;
                    d dVar2 = (d) arrayList5.get(i18);
                    float[] fArrB = dVar2.b();
                    float f16 = fArrB[1];
                    float[] fArr2 = cVar.f23496a;
                    if (f16 < fArr2[i19] || f16 > fArr2[2]) {
                        arrayList = arrayList4;
                        i10 = size;
                        f10 = f11;
                    } else {
                        float f17 = fArrB[2];
                        f10 = f11;
                        float[] fArr3 = cVar.f23497b;
                        if (f17 < fArr3[i19] || f17 > fArr3[2] || sparseBooleanArray.get(dVar2.f23484d)) {
                            arrayList = arrayList4;
                            i10 = size;
                        } else {
                            float[] fArrB2 = dVar2.b();
                            arrayList = arrayList4;
                            d dVar3 = bVar.f23474d;
                            int i20 = dVar3 != null ? dVar3.f23485e : 1;
                            i10 = size;
                            float[] fArr4 = cVar.f23498c;
                            float f18 = fArr4[i19];
                            float fAbs = f18 > f10 ? (1.0f - Math.abs(fArrB2[1] - fArr2[1])) * f18 : f10;
                            float f19 = fArr4[1];
                            float fAbs2 = f19 > f10 ? (1.0f - Math.abs(fArrB2[2] - fArr3[1])) * f19 : f10;
                            float f20 = fArr4[2];
                            float f21 = fAbs + fAbs2 + (f20 > f10 ? (dVar2.f23485e / i20) * f20 : f10);
                            if (dVar == null || f21 > f15) {
                                dVar = dVar2;
                                f15 = f21;
                            }
                        }
                    }
                    i18++;
                    f11 = f10;
                    i13 = i19;
                    arrayList4 = arrayList;
                    size = i10;
                }
                ArrayList arrayList6 = arrayList4;
                int i21 = size;
                int i22 = i13;
                if (dVar != null) {
                    sparseBooleanArray.append(dVar.f23484d, true);
                }
                c1093a.put(cVar, dVar);
                i15++;
                i13 = i22;
                arrayList4 = arrayList6;
                size = i21;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        boolean a(float[] fArr);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f23484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f23485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f23486f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f23487g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f23488h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float[] f23489i;

        public d(int i10, int i11) {
            this.f23481a = Color.red(i10);
            this.f23482b = Color.green(i10);
            this.f23483c = Color.blue(i10);
            this.f23484d = i10;
            this.f23485e = i11;
        }

        public final void a() {
            if (this.f23486f) {
                return;
            }
            int i10 = this.f23484d;
            int iF = p272n2.a.f(4.5f, -1, i10);
            int iF2 = p272n2.a.f(3.0f, -1, i10);
            if (iF != -1 && iF2 != -1) {
                this.f23488h = p272n2.a.i(-1, iF);
                this.f23487g = p272n2.a.i(-1, iF2);
                this.f23486f = true;
                return;
            }
            int iF3 = p272n2.a.f(4.5f, -16777216, i10);
            int iF4 = p272n2.a.f(3.0f, -16777216, i10);
            if (iF3 == -1 || iF4 == -1) {
                this.f23488h = iF != -1 ? p272n2.a.i(-1, iF) : p272n2.a.i(-16777216, iF3);
                this.f23487g = iF2 != -1 ? p272n2.a.i(-1, iF2) : p272n2.a.i(-16777216, iF4);
                this.f23486f = true;
            } else {
                this.f23488h = p272n2.a.i(-16777216, iF3);
                this.f23487g = p272n2.a.i(-16777216, iF4);
                this.f23486f = true;
            }
        }

        public final float[] b() {
            if (this.f23489i == null) {
                this.f23489i = new float[3];
            }
            p272n2.a.a(this.f23481a, this.f23482b, this.f23483c, this.f23489i);
            return this.f23489i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f23485e == dVar.f23485e && this.f23484d == dVar.f23484d) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.f23484d * 31) + this.f23485e;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(d.class.getSimpleName());
            sb2.append(" [RGB: #");
            sb2.append(Integer.toHexString(this.f23484d));
            sb2.append("] [HSL: ");
            sb2.append(Arrays.toString(b()));
            sb2.append("] [Population: ");
            sb2.append(this.f23485e);
            sb2.append("] [Title Text: #");
            a();
            sb2.append(Integer.toHexString(this.f23487g));
            sb2.append("] [Body Text: #");
            a();
            sb2.append(Integer.toHexString(this.f23488h));
            sb2.append(']');
            return sb2.toString();
        }
    }

    public b(ArrayList arrayList, ArrayList arrayList2) {
        this.f23471a = arrayList;
        int size = arrayList.size();
        int i10 = Integer.MIN_VALUE;
        d dVar = null;
        for (int i11 = 0; i11 < size; i11++) {
            d dVar2 = (d) arrayList.get(i11);
            int i12 = dVar2.f23485e;
            if (i12 > i10) {
                dVar = dVar2;
                i10 = i12;
            }
        }
        this.f23474d = dVar;
    }
}
