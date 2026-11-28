package p410Tc;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import p041Bj.C0433a;
import p758m2.C20565g;
import p784o.C20925d;

/* JADX INFO: renamed from: Tc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6441b {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f21716a = true;

    /* JADX INFO: renamed from: a */
    public static Drawable m8686a(Context context, Context context2, int i10, Resources.Theme theme) {
        try {
            if (f21716a) {
                return m8687b(context2, i10, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e10) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e10;
            }
            return context2.getDrawable(i10);
        } catch (NoClassDefFoundError unused2) {
            f21716a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
        return resources.getDrawable(i10, theme);
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m8687b(Context context, int i10, Resources.Theme theme) {
        if (theme != null) {
            C20925d c20925d = new C20925d(context);
            c20925d.f67910b = theme;
            c20925d.m27504a(theme.getResources().getConfiguration());
            context = c20925d;
        }
        return C0433a.m810f(context, i10);
    }
}
