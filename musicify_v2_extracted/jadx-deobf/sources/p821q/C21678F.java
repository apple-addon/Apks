package p821q;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: renamed from: q.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21678F {

    /* JADX INFO: renamed from: a */
    public static final int[] f70363a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b */
    public static final int[] f70364b = new int[0];

    /* JADX INFO: renamed from: c */
    public static final Rect f70365c = new Rect();

    /* JADX INFO: renamed from: q.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Insets m28339a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m28336a(Drawable drawable) {
        String name = drawable.getClass().getName();
        if (Build.VERSION.SDK_INT >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f70363a);
        } else {
            drawable.setState(f70364b);
        }
        drawable.setState(state);
    }

    /* JADX INFO: renamed from: b */
    public static Rect m28337b(Drawable drawable) {
        Insets insetsM28339a = a.m28339a(drawable);
        return new Rect(insetsM28339a.left, insetsM28339a.top, insetsM28339a.right, insetsM28339a.bottom);
    }

    /* JADX INFO: renamed from: c */
    public static PorterDuff.Mode m28338c(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
