package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.widget.ProgressBar;
import com.apple.android.music.R;
import p041Bj.C0433a;
import p771n2.C20727a;

/* JADX INFO: renamed from: androidx.mediarouter.app.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9264s {
    /* JADX INFO: renamed from: a */
    public static ContextThemeWrapper m13095a(int i10, Context context, boolean z10) {
        if (i10 == 0) {
            i10 = m13101g(context, !z10 ? R.attr.dialogTheme : R.attr.alertDialogTheme);
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        return m13101g(contextThemeWrapper, R.attr.mediaRouteTheme) != 0 ? new ContextThemeWrapper(contextThemeWrapper, m13099e(contextThemeWrapper)) : contextThemeWrapper;
    }

    /* JADX INFO: renamed from: b */
    public static int m13096b(Context context) {
        return C20727a.m27288d(-1, m13100f(context, R.attr.colorPrimary)) >= 3.0d ? -1 : -570425344;
    }

    /* JADX INFO: renamed from: c */
    public static float m13097c(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(android.R.attr.disabledAlpha, typedValue, true)) {
            return typedValue.getFloat();
        }
        return 0.5f;
    }

    /* JADX INFO: renamed from: d */
    public static Drawable m13098d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i10});
        Drawable drawableM810f = C0433a.m810f(context, typedArrayObtainStyledAttributes.getResourceId(0, 0));
        if (m13102h(context)) {
            drawableM810f.setTint(context.getColor(R.color.mr_dynamic_dialog_icon_light));
        }
        typedArrayObtainStyledAttributes.recycle();
        return drawableM810f;
    }

    /* JADX INFO: renamed from: e */
    public static int m13099e(Context context) {
        if (m13102h(context)) {
            return m13096b(context) == -570425344 ? R.style.Theme_MediaRouter_Light : R.style.Theme_MediaRouter_Light_DarkControlPanel;
        }
        return m13096b(context) == -570425344 ? R.style.Theme_MediaRouter_LightControlPanel : R.style.Theme_MediaRouter;
    }

    /* JADX INFO: renamed from: f */
    public static int m13100f(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId != 0 ? context.getResources().getColor(typedValue.resourceId) : typedValue.data;
    }

    /* JADX INFO: renamed from: g */
    public static int m13101g(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue.resourceId;
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m13102h(Context context) {
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(R.attr.isLightTheme, typedValue, true) && typedValue.data != 0;
    }

    /* JADX INFO: renamed from: i */
    public static void m13103i(Context context, ProgressBar progressBar) {
        if (progressBar.isIndeterminate()) {
            progressBar.getIndeterminateDrawable().setColorFilter(context.getColor(m13102h(context) ? R.color.mr_cast_progressbar_progress_and_thumb_light : R.color.mr_cast_progressbar_progress_and_thumb_dark), PorterDuff.Mode.SRC_IN);
        }
    }
}
