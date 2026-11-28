package p612e2;

import android.view.View;
import androidx.constraintlayout.widget.C8837a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p479X1.AbstractC7578e;
import p631f2.C18374q;

/* JADX INFO: renamed from: e2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18229c extends AbstractC7578e {

    /* JADX INFO: renamed from: e2.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            view.setAlpha(m10072a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC18229c {

        /* JADX INFO: renamed from: g */
        public final float[] f58597g = new float[1];

        /* JADX INFO: renamed from: h */
        public C8837a f58598h;

        @Override // p479X1.AbstractC7578e
        /* JADX INFO: renamed from: b */
        public final void mo10073b(C8837a c8837a) {
            this.f58598h = c8837a;
        }

        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            float fM10072a = m10072a(f10);
            float[] fArr = this.f58597g;
            fArr[0] = fM10072a;
            C18227a.m24241b(this.f58598h, view, fArr);
        }
    }

    /* JADX INFO: renamed from: e2.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            view.setElevation(m10072a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends AbstractC18229c {

        /* JADX INFO: renamed from: g */
        public boolean f58599g;

        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            Method method;
            if (view instanceof C18374q) {
                ((C18374q) view).setProgress(m10072a(f10));
                return;
            }
            if (this.f58599g) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f58599g = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m10072a(f10)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: e2.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            view.setRotation(m10072a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.c$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            view.setRotationX(m10072a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.c$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            view.setRotationY(m10072a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.c$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            view.setScaleX(m10072a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.c$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            view.setScaleY(m10072a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.c$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            view.setTranslationX(m10072a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.c$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            view.setTranslationY(m10072a(f10));
        }
    }

    /* JADX INFO: renamed from: e2.c$m */
    /* JADX INFO: compiled from: MusicApp */
    public static class m extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
            view.setTranslationZ(m10072a(f10));
        }
    }

    public AbstractC18229c() {
        this.f25762c = 0;
        this.f25763d = null;
        this.f25764e = 0;
        this.f25765f = new ArrayList<>();
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo24244d(View view, float f10);

    /* JADX INFO: renamed from: e2.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AbstractC18229c {
        @Override // p612e2.AbstractC18229c
        /* JADX INFO: renamed from: d */
        public final void mo24244d(View view, float f10) {
        }
    }
}
