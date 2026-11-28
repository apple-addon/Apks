package p092e2;

import X1.o;
import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import p113f2.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends o {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            view.setAlpha(d(f10, j10, kVar, view));
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f57090i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public SparseArray<androidx.constraintlayout.widget.a> f57091j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public SparseArray<float[]> f57092k;
        public float[] l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float[] f57093m;

        public b() {
            throw null;
        }

        @Override // X1.o
        public final void b(float f10, float f11, float f12, int i10, int i11) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // X1.o
        public final void c(int i10) {
            SparseArray<androidx.constraintlayout.widget.a> sparseArray = this.f57091j;
            int size = sparseArray.size();
            int iC = sparseArray.valueAt(0).c();
            double[] dArr = new double[size];
            int i11 = iC + 2;
            this.l = new float[i11];
            this.f57093m = new float[iC];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i11);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = sparseArray.keyAt(i12);
                androidx.constraintlayout.widget.a aVarValueAt = sparseArray.valueAt(i12);
                float[] fArrValueAt = this.f57092k.valueAt(i12);
                dArr[i12] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.b(this.l);
                int i13 = 0;
                while (true) {
                    float[] fArr = this.l;
                    if (i13 < fArr.length) {
                        dArr2[i12][i13] = fArr[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iC] = fArrValueAt[0];
                dArr3[iC + 1] = fArrValueAt[1];
            }
            this.f25477a = X1.b.a(i10, dArr, dArr2);
        }

        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            this.f25477a.d(f10, this.l);
            float[] fArr = this.l;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j11 = j10 - this.last_time;
            if (Float.isNaN(this.last_cycle)) {
                this.last_cycle = kVar.f(view, this.f57090i);
                if (Float.isNaN(this.last_cycle)) {
                    this.last_cycle = 0.0f;
                }
            }
            this.last_cycle = (float) ((((j11 * 1.0E-9d) * ((double) f11)) + ((double) this.last_cycle)) % 1.0d);
            this.last_time = j10;
            float fA = a(this.last_cycle);
            this.f25484h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f57093m;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f25484h;
                float f13 = this.l[i10];
                this.f25484h = z10 | (((double) f13) != 0.0d);
                fArr2[i10] = (f13 * fA) + f12;
                i10++;
            }
            p092e2.a.b(this.f57091j.valueAt(0), view, this.f57093m);
            if (f11 != 0.0f) {
                this.f25484h = true;
            }
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            view.setElevation(d(f10, j10, kVar, view));
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            return this.f25484h;
        }
    }

    /* JADX INFO: renamed from: e2.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0667e extends e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f57094i;

        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            Method method;
            if (view instanceof q) {
                ((q) view).setProgress(d(f10, j10, kVar, view));
            } else {
                if (this.f57094i) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f57094i = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(d(f10, j10, kVar, view)));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            view.setRotation(d(f10, j10, kVar, view));
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            view.setRotationX(d(f10, j10, kVar, view));
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            view.setRotationY(d(f10, j10, kVar, view));
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            view.setScaleX(d(f10, j10, kVar, view));
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            view.setScaleY(d(f10, j10, kVar, view));
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            view.setTranslationX(d(f10, j10, kVar, view));
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            view.setTranslationY(d(f10, j10, kVar, view));
            return this.f25484h;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class m extends e {
        @Override // p092e2.e
        public final boolean e(float f10, long j10, M0.k kVar, View view) {
            view.setTranslationZ(d(f10, j10, kVar, view));
            return this.f25484h;
        }
    }

    public e() {
        this.f25478b = 0;
        this.f25479c = new int[10];
        this.f25480d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);
        this.f25483g = new float[3];
        this.f25484h = false;
    }

    public final float d(float f10, long j10, M0.k kVar, View view) {
        this.f25477a.d(f10, this.f25483g);
        float[] fArr = this.f25483g;
        boolean z10 = true;
        float f11 = fArr[1];
        if (f11 == 0.0f) {
            this.f25484h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.last_cycle)) {
            this.last_cycle = kVar.f(view, this.f25482f);
            if (Float.isNaN(this.last_cycle)) {
                this.last_cycle = 0.0f;
            }
        }
        this.last_cycle = (float) (((((j10 - this.last_time) * 1.0E-9d) * ((double) f11)) + ((double) this.last_cycle)) % 1.0d);
        String str = this.f25482f;
        float f12 = this.last_cycle;
        HashMap map = (HashMap) kVar.f11891a;
        if (map.containsKey(view)) {
            HashMap map2 = (HashMap) map.get(view);
            if (map2 == null) {
                map2 = new HashMap();
            }
            if (map2.containsKey(str)) {
                float[] fArrCopyOf = (float[]) map2.get(str);
                if (fArrCopyOf == null) {
                    fArrCopyOf = new float[0];
                }
                if (fArrCopyOf.length <= 0) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, 1);
                }
                fArrCopyOf[0] = f12;
                map2.put(str, fArrCopyOf);
            } else {
                map2.put(str, new float[]{f12});
                map.put(view, map2);
            }
        } else {
            HashMap map3 = new HashMap();
            map3.put(str, new float[]{f12});
            map.put(view, map3);
        }
        this.last_time = j10;
        float f13 = this.f25483g[0];
        float fA = (a(this.last_cycle) * f13) + this.f25483g[2];
        if (f13 == 0.0f && f11 == 0.0f) {
            z10 = false;
        }
        this.f25484h = z10;
        return fA;
    }

    public abstract boolean e(float f10, long j10, M0.k kVar, View view);
}
