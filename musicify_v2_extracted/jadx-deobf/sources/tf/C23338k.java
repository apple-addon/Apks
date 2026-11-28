package tf;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Path;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import p195J3.C2454F;
import p771n2.C20730d;
import p956xf.C25115b;

/* JADX INFO: renamed from: tf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23338k {
    /* JADX INFO: renamed from: a */
    public static float m29644a(int i10, String[] strArr) {
        float f10 = Float.parseFloat(strArr[i10]);
        if (f10 >= 0.0f && f10 <= 1.0f) {
            return f10;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f10);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m29645b(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    /* JADX INFO: renamed from: c */
    public static int m29646c(Context context, int i10, int i11) {
        TypedValue typedValueM31229a = C25115b.m31229a(context, i10);
        return (typedValueM31229a == null || typedValueM31229a.type != 16) ? i11 : typedValueM31229a.data;
    }

    /* JADX INFO: renamed from: d */
    public static TimeInterpolator m29647d(Context context, int i10, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!m29645b(strValueOf, "cubic-bezier") && !m29645b(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (m29645b(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return new PathInterpolator(m29644a(0, strArrSplit), m29644a(1, strArrSplit), m29644a(2, strArrSplit), m29644a(3, strArrSplit));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
        }
        if (!m29645b(strValueOf, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String strM3865c = C2454F.m3865c(1, 5, strValueOf);
        Path path = new Path();
        try {
            C20730d.a.m27301b(C20730d.m27298b(strM3865c), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e10) {
            throw new RuntimeException("Error in parsing ".concat(strM3865c), e10);
        }
    }
}
