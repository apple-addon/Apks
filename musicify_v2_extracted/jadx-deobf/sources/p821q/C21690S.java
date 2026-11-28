package p821q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import com.apple.android.music.playback.C13449BR;
import p701j.C19253a;
import p771n2.C20727a;

/* JADX INFO: renamed from: q.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21690S {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<TypedValue> f70468a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b */
    public static final int[] f70469b = {-16842910};

    /* JADX INFO: renamed from: c */
    public static final int[] f70470c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    public static final int[] f70471d = {R.attr.state_pressed};

    /* JADX INFO: renamed from: e */
    public static final int[] f70472e = {R.attr.state_checked};

    /* JADX INFO: renamed from: f */
    public static final int[] f70473f = new int[0];

    /* JADX INFO: renamed from: g */
    public static final int[] f70474g = new int[1];

    /* JADX INFO: renamed from: a */
    public static void m28373a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C19253a.f61521j);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(C13449BR.downloaded)) {
                view.getClass().toString();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m28374b(Context context, int i10) {
        ColorStateList colorStateListM28376d = m28376d(context, i10);
        if (colorStateListM28376d != null && colorStateListM28376d.isStateful()) {
            return colorStateListM28376d.getColorForState(f70469b, colorStateListM28376d.getDefaultColor());
        }
        ThreadLocal<TypedValue> threadLocal = f70468a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f10 = typedValue.getFloat();
        int iM28375c = m28375c(context, i10);
        return C20727a.m27293i(iM28375c, Math.round(Color.alpha(iM28375c) * f10));
    }

    /* JADX INFO: renamed from: c */
    public static int m28375c(Context context, int i10) {
        int[] iArr = f70474g;
        iArr[0] = i10;
        C21695X c21695xM28379e = C21695X.m28379e(context, null, iArr);
        try {
            return c21695xM28379e.f70481b.getColor(0, 0);
        } finally {
            c21695xM28379e.m28385g();
        }
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m28376d(Context context, int i10) {
        int[] iArr = f70474g;
        iArr[0] = i10;
        C21695X c21695xM28379e = C21695X.m28379e(context, null, iArr);
        try {
            return c21695xM28379e.m28381a(0);
        } finally {
            c21695xM28379e.m28385g();
        }
    }
}
