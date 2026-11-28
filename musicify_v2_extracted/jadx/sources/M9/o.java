package M9;

import D1.v;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.common.activity.BaseActivity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static o f12357a;

    public static void a(Context context) {
        r rVarE = e(context);
        NavHostFragment navHostFragmentB = rVarE == null ? null : rVarE.b();
        if (navHostFragmentB == null || navHostFragmentB.getChildFragmentManager().Q()) {
            return;
        }
        while (navHostFragmentB.getChildFragmentManager().H() != 0) {
            navHostFragmentB.getChildFragmentManager().U();
        }
    }

    public static o b() {
        if (f12357a == null) {
            f12357a = new o();
        }
        return f12357a;
    }

    public static boolean c(Context context, int i10) {
        r rVarE = e(context);
        NavHostFragment navHostFragmentB = rVarE == null ? null : rVarE.b();
        if (navHostFragmentB != null) {
            int iH = navHostFragmentB.getChildFragmentManager().H();
            for (int i11 = 0; i11 < iH; i11++) {
                String name = navHostFragmentB.getChildFragmentManager().f30884d.get(i11).getName();
                String strValueOf = String.valueOf(i10);
                if (name != null && name.contains(strValueOf)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void d(Context context, int i10) {
        NavHostFragment navHostFragmentG;
        BaseActivity baseActivityJ = v.j(context);
        if ((baseActivityJ != null && baseActivityJ.M().Q()) || (navHostFragmentG = p.g(context)) == null || navHostFragmentG.getChildFragmentManager().Q()) {
            return;
        }
        navHostFragmentG.d1().g(i10, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static r e(Context context) {
        if (context == 0) {
            return null;
        }
        if (context instanceof Activity) {
            if (context instanceof r) {
                return (r) context;
            }
            throw new RuntimeException("Please attach ".concat(r.class.getSimpleName()));
        }
        if (context instanceof ContextWrapper) {
            return e(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }
}
