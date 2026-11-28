package androidx.work.impl.utils;

import android.content.ComponentName;
import android.content.Context;
import p258M5.AbstractC3639r;

/* JADX INFO: renamed from: androidx.work.impl.utils.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9566j {
    static {
        AbstractC3639r.m5644b("PackageManagerHelper");
    }

    /* JADX INFO: renamed from: a */
    public static void m13954a(Context context, Class<?> cls, boolean z10) {
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z11 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z11 = true;
            }
            if (z10 == z11) {
                AbstractC3639r.m5643a().getClass();
            } else {
                context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z10 ? 1 : 2, 1);
                AbstractC3639r.m5643a().getClass();
            }
        } catch (Exception unused) {
            AbstractC3639r.m5643a().getClass();
        }
    }
}
