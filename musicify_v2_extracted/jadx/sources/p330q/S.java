package p330q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import com.apple.android.music.playback.BR;
import p191j.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f68773a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f68774b = {-16842910};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f68775c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f68776d = {R.attr.state_pressed};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f68777e = {R.attr.state_checked};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f68778f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f68779g = new int[1];

    public static void a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(a.f59953j);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(BR.downloaded)) {
                view.getClass().toString();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i10) {
        ColorStateList colorStateListD = d(context, i10);
        if (colorStateListD != null && colorStateListD.isStateful()) {
            return colorStateListD.getColorForState(f68774b, colorStateListD.getDefaultColor());
        }
        ThreadLocal<TypedValue> threadLocal = f68773a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f10 = typedValue.getFloat();
        int iC = c(context, i10);
        return p272n2.a.i(iC, Math.round(Color.alpha(iC) * f10));
    }

    public static int c(Context context, int i10) {
        int[] iArr = f68779g;
        iArr[0] = i10;
        X xE = X.e(context, null, iArr);
        try {
            return xE.f68786b.getColor(0, 0);
        } finally {
            xE.g();
        }
    }

    public static ColorStateList d(Context context, int i10) {
        int[] iArr = f68779g;
        iArr[0] = i10;
        X xE = X.e(context, null, iArr);
        try {
            return xE.a(0);
        } finally {
            xE.g();
        }
    }
}
