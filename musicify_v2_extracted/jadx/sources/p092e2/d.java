package p092e2;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p113f2.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends X1.j {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SparseArray<androidx.constraintlayout.widget.a> f57087f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float[] f57088g;

        public b() {
            throw null;
        }

        @Override // X1.j
        public final void b(float f10, int i10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // X1.j
        public final void c(int i10) {
            SparseArray<androidx.constraintlayout.widget.a> sparseArray = this.f57087f;
            int size = sparseArray.size();
            int iC = sparseArray.valueAt(0).c();
            double[] dArr = new double[size];
            this.f57088g = new float[iC];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iC);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = sparseArray.keyAt(i11);
                androidx.constraintlayout.widget.a aVarValueAt = sparseArray.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.b(this.f57088g);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.f57088g;
                    if (i12 < fArr.length) {
                        dArr2[i11][i12] = fArr[i12];
                        i12++;
                    }
                }
            }
            this.f25449a = X1.b.a(i10, dArr, dArr2);
        }

        @Override // p092e2.d
        public final void d(View view, float f10) {
            this.f25449a.d(f10, this.f57088g);
            p092e2.a.b(this.f57087f.valueAt(0), view, this.f57088g);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setPivotX(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setPivotY(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f57089f;

        @Override // p092e2.d
        public final void d(View view, float f10) {
            Method method;
            if (view instanceof q) {
                ((q) view).setProgress(a(f10));
                return;
            }
            if (this.f57089f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f57089f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f10)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class m extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class n extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class o extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public abstract void d(View view, float f10);

    /* JADX INFO: renamed from: e2.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0666d extends d {
        @Override // p092e2.d
        public final void d(View view, float f10) {
        }
    }
}
