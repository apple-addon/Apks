package p612e2;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.C8837a;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import p253M0.C3578k;
import p479X1.AbstractC7575b;
import p479X1.AbstractC7588o;
import p631f2.C18374q;

/* JADX INFO: renamed from: e2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18231e extends AbstractC7588o {

    /* JADX INFO: renamed from: e2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            view.setAlpha(m24246d(f10, j10, c3578k, view));
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC18231e {

        /* JADX INFO: renamed from: i */
        public String f58603i;

        /* JADX INFO: renamed from: j */
        public SparseArray<C8837a> f58604j;

        /* JADX INFO: renamed from: k */
        public SparseArray<float[]> f58605k;

        /* JADX INFO: renamed from: l */
        public float[] f58606l;

        /* JADX INFO: renamed from: m */
        public float[] f58607m;

        public b() {
            throw null;
        }

        @Override // p479X1.AbstractC7588o
        /* JADX INFO: renamed from: b */
        public final void mo10088b(float f10, float f11, float f12, int i10, int i11) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // p479X1.AbstractC7588o
        /* JADX INFO: renamed from: c */
        public final void mo10089c(int i10) {
            SparseArray<C8837a> sparseArray = this.f58604j;
            int size = sparseArray.size();
            int iM11550c = sparseArray.valueAt(0).m11550c();
            double[] dArr = new double[size];
            int i11 = iM11550c + 2;
            this.f58606l = new float[i11];
            this.f58607m = new float[iM11550c];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i11);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = sparseArray.keyAt(i12);
                C8837a c8837aValueAt = sparseArray.valueAt(i12);
                float[] fArrValueAt = this.f58605k.valueAt(i12);
                dArr[i12] = ((double) iKeyAt) * 0.01d;
                c8837aValueAt.m11549b(this.f58606l);
                int i13 = 0;
                while (true) {
                    float[] fArr = this.f58606l;
                    if (i13 < fArr.length) {
                        dArr2[i12][i13] = fArr[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iM11550c] = fArrValueAt[0];
                dArr3[iM11550c + 1] = fArrValueAt[1];
            }
            this.f25822a = AbstractC7575b.m10066a(i10, dArr, dArr2);
        }

        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            this.f25822a.mo10056d(f10, this.f58606l);
            float[] fArr = this.f58606l;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j11 = j10 - this.last_time;
            if (Float.isNaN(this.last_cycle)) {
                this.last_cycle = c3578k.m5522f(view, this.f58603i);
                if (Float.isNaN(this.last_cycle)) {
                    this.last_cycle = 0.0f;
                }
            }
            this.last_cycle = (float) ((((j11 * 1.0E-9d) * ((double) f11)) + ((double) this.last_cycle)) % 1.0d);
            this.last_time = j10;
            float fM10087a = m10087a(this.last_cycle);
            this.f25829h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f58607m;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f25829h;
                float f13 = this.f58606l[i10];
                this.f25829h = z10 | (((double) f13) != 0.0d);
                fArr2[i10] = (f13 * fM10087a) + f12;
                i10++;
            }
            C18227a.m24241b(this.f58604j.valueAt(0), view, this.f58607m);
            if (f11 != 0.0f) {
                this.f25829h = true;
            }
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            view.setElevation(m24246d(f10, j10, c3578k, view));
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends AbstractC18231e {

        /* JADX INFO: renamed from: i */
        public boolean f58608i;

        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            Method method;
            if (view instanceof C18374q) {
                ((C18374q) view).setProgress(m24246d(f10, j10, c3578k, view));
            } else {
                if (this.f58608i) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f58608i = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(m24246d(f10, j10, c3578k, view)));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            view.setRotation(m24246d(f10, j10, c3578k, view));
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            view.setRotationX(m24246d(f10, j10, c3578k, view));
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            view.setRotationY(m24246d(f10, j10, c3578k, view));
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            view.setScaleX(m24246d(f10, j10, c3578k, view));
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            view.setScaleY(m24246d(f10, j10, c3578k, view));
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            view.setTranslationX(m24246d(f10, j10, c3578k, view));
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            view.setTranslationY(m24246d(f10, j10, c3578k, view));
            return this.f25829h;
        }
    }

    /* JADX INFO: renamed from: e2.e$m */
    /* JADX INFO: compiled from: MusicApp */
    public static class m extends AbstractC18231e {
        @Override // p612e2.AbstractC18231e
        /* JADX INFO: renamed from: e */
        public final boolean mo24247e(float f10, long j10, C3578k c3578k, View view) {
            view.setTranslationZ(m24246d(f10, j10, c3578k, view));
            return this.f25829h;
        }
    }

    public AbstractC18231e() {
        this.f25823b = 0;
        this.f25824c = new int[10];
        this.f25825d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);
        this.f25828g = new float[3];
        this.f25829h = false;
    }

    /* JADX INFO: renamed from: d */
    public final float m24246d(float f10, long j10, C3578k c3578k, View view) {
        this.f25822a.mo10056d(f10, this.f25828g);
        float[] fArr = this.f25828g;
        boolean z10 = true;
        float f11 = fArr[1];
        if (f11 == 0.0f) {
            this.f25829h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.last_cycle)) {
            this.last_cycle = c3578k.m5522f(view, this.f25827f);
            if (Float.isNaN(this.last_cycle)) {
                this.last_cycle = 0.0f;
            }
        }
        this.last_cycle = (float) (((((j10 - this.last_time) * 1.0E-9d) * ((double) f11)) + ((double) this.last_cycle)) % 1.0d);
        String str = this.f25827f;
        float f12 = this.last_cycle;
        HashMap map = (HashMap) c3578k.f12031a;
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
        float f13 = this.f25828g[0];
        float fM10087a = (m10087a(this.last_cycle) * f13) + this.f25828g[2];
        if (f13 == 0.0f && f11 == 0.0f) {
            z10 = false;
        }
        this.f25829h = z10;
        return fM10087a;
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo24247e(float f10, long j10, C3578k c3578k, View view);
}
