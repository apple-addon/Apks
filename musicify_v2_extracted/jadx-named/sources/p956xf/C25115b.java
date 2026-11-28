package p956xf;

import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: renamed from: xf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25115b {
    /* JADX INFO: renamed from: a */
    public static TypedValue m31229a(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m31230b(int i10, Context context, boolean z10) {
        TypedValue typedValueM31229a = m31229a(context, i10);
        if (typedValueM31229a == null || typedValueM31229a.type != 18) {
            return z10;
        }
        return typedValueM31229a.data != 0;
    }

    /* JADX INFO: renamed from: c */
    public static TypedValue m31231c(int i10, Context context, String str) {
        TypedValue typedValueM31229a = m31229a(context, i10);
        if (typedValueM31229a != null) {
            return typedValueM31229a;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i10)));
    }
}
