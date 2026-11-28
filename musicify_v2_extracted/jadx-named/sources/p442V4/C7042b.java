package p442V4;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Arrays;
import p108F.C1199a;
import p771n2.C20727a;

/* JADX INFO: renamed from: V4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7042b {

    /* JADX INFO: renamed from: e */
    public static final a f23774e = new a();

    /* JADX INFO: renamed from: a */
    public final ArrayList f23775a;

    /* JADX INFO: renamed from: d */
    public final d f23778d;

    /* JADX INFO: renamed from: c */
    public final SparseBooleanArray f23777c = new SparseBooleanArray();

    /* JADX INFO: renamed from: b */
    public final C1199a f23776b = new C1199a();

    /* JADX INFO: renamed from: V4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements c {
        @Override // p442V4.C7042b.c
        /* JADX INFO: renamed from: a */
        public final boolean mo9548a(float[] fArr) {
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

    /* JADX INFO: renamed from: V4.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Bitmap f23779a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f23780b;

        /* JADX INFO: renamed from: c */
        public int f23781c;

        /* JADX INFO: renamed from: d */
        public final int f23782d;

        /* JADX INFO: renamed from: e */
        public final int f23783e;

        /* JADX INFO: renamed from: f */
        public final ArrayList f23784f;

        public b(Bitmap bitmap) {
            ArrayList arrayList = new ArrayList();
            this.f23780b = arrayList;
            this.f23781c = 16;
            this.f23782d = 12544;
            this.f23783e = -1;
            ArrayList arrayList2 = new ArrayList();
            this.f23784f = arrayList2;
            if (bitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            arrayList2.add(C7042b.f23774e);
            this.f23779a = bitmap;
            arrayList.add(C7043c.f23794d);
            arrayList.add(C7043c.f23795e);
            arrayList.add(C7043c.f23796f);
            arrayList.add(C7043c.f23797g);
            arrayList.add(C7043c.f23798h);
            arrayList.add(C7043c.f23799i);
        }

        /* JADX INFO: renamed from: a */
        public final C7042b m9549a() {
            int iMax;
            ArrayList arrayList;
            int i10;
            float f10;
            Bitmap bitmap = this.f23779a;
            if (bitmap == null) {
                throw new AssertionError();
            }
            int i11 = this.f23782d;
            double dSqrt = -1.0d;
            if (i11 > 0) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                if (height > i11) {
                    dSqrt = Math.sqrt(((double) i11) / ((double) height));
                }
            } else {
                int i12 = this.f23783e;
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
            int i14 = this.f23781c;
            ArrayList arrayList2 = this.f23784f;
            C7041a c7041a = new C7041a(iArr, i14, arrayList2.isEmpty() ? null : (c[]) arrayList2.toArray(new c[arrayList2.size()]));
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
            ArrayList arrayList3 = c7041a.f23761c;
            ArrayList arrayList4 = this.f23780b;
            C7042b c7042b = new C7042b(arrayList3, arrayList4);
            int size = arrayList4.size();
            int i15 = 0;
            while (true) {
                SparseBooleanArray sparseBooleanArray = c7042b.f23777c;
                if (i15 >= size) {
                    sparseBooleanArray.clear();
                    return c7042b;
                }
                C7043c c7043c = (C7043c) arrayList4.get(i15);
                float[] fArr = c7043c.f23802c;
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
                C1199a c1199a = c7042b.f23776b;
                ArrayList arrayList5 = c7042b.f23775a;
                int size2 = arrayList5.size();
                int i18 = i13;
                float f15 = 0.0f;
                d dVar = null;
                while (i18 < size2) {
                    int i19 = i13;
                    d dVar2 = (d) arrayList5.get(i18);
                    float[] fArrM9551b = dVar2.m9551b();
                    float f16 = fArrM9551b[1];
                    float[] fArr2 = c7043c.f23800a;
                    if (f16 < fArr2[i19] || f16 > fArr2[2]) {
                        arrayList = arrayList4;
                        i10 = size;
                        f10 = f11;
                    } else {
                        float f17 = fArrM9551b[2];
                        f10 = f11;
                        float[] fArr3 = c7043c.f23801b;
                        if (f17 < fArr3[i19] || f17 > fArr3[2] || sparseBooleanArray.get(dVar2.f23788d)) {
                            arrayList = arrayList4;
                            i10 = size;
                        } else {
                            float[] fArrM9551b2 = dVar2.m9551b();
                            arrayList = arrayList4;
                            d dVar3 = c7042b.f23778d;
                            int i20 = dVar3 != null ? dVar3.f23789e : 1;
                            i10 = size;
                            float[] fArr4 = c7043c.f23802c;
                            float f18 = fArr4[i19];
                            float fAbs = f18 > f10 ? (1.0f - Math.abs(fArrM9551b2[1] - fArr2[1])) * f18 : f10;
                            float f19 = fArr4[1];
                            float fAbs2 = f19 > f10 ? (1.0f - Math.abs(fArrM9551b2[2] - fArr3[1])) * f19 : f10;
                            float f20 = fArr4[2];
                            float f21 = fAbs + fAbs2 + (f20 > f10 ? (dVar2.f23789e / i20) * f20 : f10);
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
                    sparseBooleanArray.append(dVar.f23788d, true);
                }
                c1199a.put(c7043c, dVar);
                i15++;
                i13 = i22;
                arrayList4 = arrayList6;
                size = i21;
            }
        }
    }

    /* JADX INFO: renamed from: V4.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        boolean mo9548a(float[] fArr);
    }

    /* JADX INFO: renamed from: V4.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f23785a;

        /* JADX INFO: renamed from: b */
        public final int f23786b;

        /* JADX INFO: renamed from: c */
        public final int f23787c;

        /* JADX INFO: renamed from: d */
        public final int f23788d;

        /* JADX INFO: renamed from: e */
        public final int f23789e;

        /* JADX INFO: renamed from: f */
        public boolean f23790f;

        /* JADX INFO: renamed from: g */
        public int f23791g;

        /* JADX INFO: renamed from: h */
        public int f23792h;

        /* JADX INFO: renamed from: i */
        public float[] f23793i;

        public d(int i10, int i11) {
            this.f23785a = Color.red(i10);
            this.f23786b = Color.green(i10);
            this.f23787c = Color.blue(i10);
            this.f23788d = i10;
            this.f23789e = i11;
        }

        /* JADX INFO: renamed from: a */
        public final void m9550a() {
            if (this.f23790f) {
                return;
            }
            int i10 = this.f23788d;
            int iM27290f = C20727a.m27290f(4.5f, -1, i10);
            int iM27290f2 = C20727a.m27290f(3.0f, -1, i10);
            if (iM27290f != -1 && iM27290f2 != -1) {
                this.f23792h = C20727a.m27293i(-1, iM27290f);
                this.f23791g = C20727a.m27293i(-1, iM27290f2);
                this.f23790f = true;
                return;
            }
            int iM27290f3 = C20727a.m27290f(4.5f, -16777216, i10);
            int iM27290f4 = C20727a.m27290f(3.0f, -16777216, i10);
            if (iM27290f3 == -1 || iM27290f4 == -1) {
                this.f23792h = iM27290f != -1 ? C20727a.m27293i(-1, iM27290f) : C20727a.m27293i(-16777216, iM27290f3);
                this.f23791g = iM27290f2 != -1 ? C20727a.m27293i(-1, iM27290f2) : C20727a.m27293i(-16777216, iM27290f4);
                this.f23790f = true;
            } else {
                this.f23792h = C20727a.m27293i(-16777216, iM27290f3);
                this.f23791g = C20727a.m27293i(-16777216, iM27290f4);
                this.f23790f = true;
            }
        }

        /* JADX INFO: renamed from: b */
        public final float[] m9551b() {
            if (this.f23793i == null) {
                this.f23793i = new float[3];
            }
            C20727a.m27285a(this.f23785a, this.f23786b, this.f23787c, this.f23793i);
            return this.f23793i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f23789e == dVar.f23789e && this.f23788d == dVar.f23788d) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.f23788d * 31) + this.f23789e;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(d.class.getSimpleName());
            sb2.append(" [RGB: #");
            sb2.append(Integer.toHexString(this.f23788d));
            sb2.append("] [HSL: ");
            sb2.append(Arrays.toString(m9551b()));
            sb2.append("] [Population: ");
            sb2.append(this.f23789e);
            sb2.append("] [Title Text: #");
            m9550a();
            sb2.append(Integer.toHexString(this.f23791g));
            sb2.append("] [Body Text: #");
            m9550a();
            sb2.append(Integer.toHexString(this.f23792h));
            sb2.append(']');
            return sb2.toString();
        }
    }

    public C7042b(ArrayList arrayList, ArrayList arrayList2) {
        this.f23775a = arrayList;
        int size = arrayList.size();
        int i10 = Integer.MIN_VALUE;
        d dVar = null;
        for (int i11 = 0; i11 < size; i11++) {
            d dVar2 = (d) arrayList.get(i11);
            int i12 = dVar2.f23789e;
            if (i12 > i10) {
                dVar = dVar2;
                i10 = i12;
            }
        }
        this.f23778d = dVar;
    }
}
