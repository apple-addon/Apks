package p092e2;

import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p113f2.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends X1.e {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float[] f57084g = new float[1];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.constraintlayout.widget.a f57085h;

        @Override // X1.e
        public final void b(androidx.constraintlayout.widget.a aVar) {
            this.f57085h = aVar;
        }

        @Override // p092e2.c
        public final void d(View view, float f10) {
            float fA = a(f10);
            float[] fArr = this.f57084g;
            fArr[0] = fA;
            p092e2.a.b(this.f57085h, view, fArr);
        }
    }

    /* JADX INFO: renamed from: e2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0665c extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f57086g;

        @Override // p092e2.c
        public final void d(View view, float f10) {
            Method method;
            if (view instanceof q) {
                ((q) view).setProgress(a(f10));
                return;
            }
            if (this.f57086g) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f57086g = true;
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
    public static class f extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class l extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class m extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public c() {
        this.f25418c = 0;
        this.f25419d = null;
        this.f25420e = 0;
        this.f25421f = new ArrayList<>();
    }

    public abstract void d(View view, float f10);

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends c {
        @Override // p092e2.c
        public final void d(View view, float f10) {
        }
    }
}
