package p612e2;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.C8837a;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p479X1.AbstractC7575b;
import p479X1.AbstractC7583j;
import p631f2.C18374q;

/* JADX INFO: renamed from: e2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18230d extends AbstractC7583j {

    /* JADX INFO: renamed from: e2.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setAlpha(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC18230d {

        /* JADX INFO: renamed from: f */
        public SparseArray<C8837a> f58600f;

        /* JADX INFO: renamed from: g */
        public float[] f58601g;

        public b() {
            throw null;
        }

        @Override // p479X1.AbstractC7583j
        /* JADX INFO: renamed from: b */
        public final void mo10081b(float f10, int i10) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // p479X1.AbstractC7583j
        /* JADX INFO: renamed from: c */
        public final void mo10082c(int i10) {
            SparseArray<C8837a> sparseArray = this.f58600f;
            int size = sparseArray.size();
            int iM11550c = sparseArray.valueAt(0).m11550c();
            double[] dArr = new double[size];
            this.f58601g = new float[iM11550c];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iM11550c);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = sparseArray.keyAt(i11);
                C8837a c8837aValueAt = sparseArray.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                c8837aValueAt.m11549b(this.f58601g);
                int i12 = 0;
                while (true) {
                    float[] fArr = this.f58601g;
                    if (i12 < fArr.length) {
                        dArr2[i11][i12] = fArr[i12];
                        i12++;
                    }
                }
            }
            this.f25793a = AbstractC7575b.m10066a(i10, dArr, dArr2);
        }

        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            this.f25793a.mo10056d(f10, this.f58601g);
            C18227a.m24241b(this.f58600f.valueAt(0), view, this.f58601g);
        }
    }

    /* JADX INFO: renamed from: e2.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setElevation(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setPivotX(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setPivotY(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends AbstractC18230d {

        /* JADX INFO: renamed from: f */
        public boolean f58602f;

        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            Method method;
            if (view instanceof C18374q) {
                ((C18374q) view).setProgress(m10080a(f10));
                return;
            }
            if (this.f58602f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f58602f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m10080a(f10)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: e2.d$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setRotation(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setRotationX(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setRotationY(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setScaleX(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setScaleY(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$m */
    /* JADX INFO: compiled from: MusicApp */
    public static class m extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setTranslationX(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$n */
    /* JADX INFO: compiled from: MusicApp */
    public static class n extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setTranslationY(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.d$o */
    /* JADX INFO: compiled from: MusicApp */
    public static class o extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
            view.setTranslationZ(m10080a(f10));
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo24245d(View view, float f10);

    /* JADX INFO: renamed from: e2.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AbstractC18230d {
        @Override // p612e2.AbstractC18230d
        /* JADX INFO: renamed from: d */
        public final void mo24245d(View view, float f10) {
        }
    }
}
