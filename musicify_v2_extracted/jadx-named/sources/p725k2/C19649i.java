package p725k2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import p722k.ActivityC19609d;

/* JADX INFO: renamed from: k2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19649i {
    /* JADX INFO: renamed from: a */
    public static Intent m26216a(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strM26218c = m26218c(context, componentName);
        if (strM26218c == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strM26218c);
        return m26218c(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    /* JADX INFO: renamed from: b */
    public static Intent m26217b(ActivityC19609d activityC19609d) {
        Intent parentActivityIntent = activityC19609d.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strM26218c = m26218c(activityC19609d, activityC19609d.getComponentName());
            if (strM26218c == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(activityC19609d, strM26218c);
            try {
                return m26218c(activityC19609d, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m26218c(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, 269222528);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }
}
