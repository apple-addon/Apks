package p262M9;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.common.activity.BaseActivity;
import p067D1.C0767v;

/* JADX INFO: renamed from: M9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class C3670o {

    /* JADX INFO: renamed from: a */
    public static C3670o f12509a;

    /* JADX INFO: renamed from: a */
    public static void m5679a(Context context) {
        InterfaceC3673r interfaceC3673rM5683e = m5683e(context);
        NavHostFragment navHostFragmentMo5700b = interfaceC3673rM5683e == null ? null : interfaceC3673rM5683e.mo5700b();
        if (navHostFragmentMo5700b == null || navHostFragmentMo5700b.getChildFragmentManager().m12166Q()) {
            return;
        }
        while (navHostFragmentMo5700b.getChildFragmentManager().m12160H() != 0) {
            navHostFragmentMo5700b.getChildFragmentManager().m12170U();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C3670o m5680b() {
        if (f12509a == null) {
            f12509a = new C3670o();
        }
        return f12509a;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5681c(Context context, int i10) {
        InterfaceC3673r interfaceC3673rM5683e = m5683e(context);
        NavHostFragment navHostFragmentMo5700b = interfaceC3673rM5683e == null ? null : interfaceC3673rM5683e.mo5700b();
        if (navHostFragmentMo5700b != null) {
            int iM12160H = navHostFragmentMo5700b.getChildFragmentManager().m12160H();
            for (int i11 = 0; i11 < iM12160H; i11++) {
                String name = navHostFragmentMo5700b.getChildFragmentManager().f31341d.get(i11).getName();
                String strValueOf = String.valueOf(i10);
                if (name != null && name.contains(strValueOf)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static void m5682d(Context context, int i10) {
        NavHostFragment navHostFragmentM5690g;
        BaseActivity baseActivityM1398j = C0767v.m1398j(context);
        if ((baseActivityM1398j != null && baseActivityM1398j.m12337M().m12166Q()) || (navHostFragmentM5690g = C3671p.m5690g(context)) == null || navHostFragmentM5690g.getChildFragmentManager().m12166Q()) {
            return;
        }
        navHostFragmentM5690g.m13112d1().m6722g(i10, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static InterfaceC3673r m5683e(Context context) {
        if (context == 0) {
            return null;
        }
        if (context instanceof Activity) {
            if (context instanceof InterfaceC3673r) {
                return (InterfaceC3673r) context;
            }
            throw new RuntimeException("Please attach ".concat(InterfaceC3673r.class.getSimpleName()));
        }
        if (context instanceof ContextWrapper) {
            return m5683e(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }
}
