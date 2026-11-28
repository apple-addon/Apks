package p742l2;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;
import p118F9.C1364j;
import p234L0.C3408a;
import p725k2.C19657q;
import p758m2.C20561c;
import p758m2.C20565g;

/* JADX INFO: renamed from: l2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C20117a {

    /* JADX INFO: renamed from: a */
    public static final Object f65030a = null;

    /* JADX INFO: renamed from: a */
    public static int m26661a(Context context, String str) {
        if (str == null) {
            throw new NullPointerException("permission must be non-null");
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new C19657q(context).f63420a.areNotificationsEnabled() ? 0 : -1;
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m26662b(Context context, int i10) {
        ColorStateList colorStateListM27105a;
        ColorStateList colorStateList;
        C20565g.a aVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        C20565g.b bVar = new C20565g.b(resources, theme);
        synchronized (C20565g.f66710c) {
            try {
                SparseArray<C20565g.a> sparseArray = C20565g.f66709b.get(bVar);
                colorStateListM27105a = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (aVar = sparseArray.get(i10)) == null) {
                    colorStateList = null;
                } else {
                    if (aVar.f66712b.equals(resources.getConfiguration())) {
                        if (theme != null || aVar.f66713c != 0) {
                            if (theme == null || aVar.f66713c != theme.hashCode()) {
                            }
                        }
                        colorStateList = aVar.f66711a;
                    }
                    sparseArray.remove(i10);
                    colorStateList = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i10, typedValue, true);
        int i11 = typedValue.type;
        if (i11 < 28 || i11 > 31) {
            try {
                colorStateListM27105a = C20561c.m27105a(resources, resources.getXml(i10), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateListM27105a == null) {
            return resources.getColorStateList(i10, theme);
        }
        synchronized (C20565g.f66710c) {
            try {
                WeakHashMap<C20565g.b, SparseArray<C20565g.a>> weakHashMap = C20565g.f66709b;
                SparseArray<C20565g.a> sparseArray2 = weakHashMap.get(bVar);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray<>();
                    weakHashMap.put(bVar, sparseArray2);
                }
                sparseArray2.append(i10, new C20565g.a(colorStateListM27105a, bVar.f66714a.getConfiguration(), theme));
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return colorStateListM27105a;
    }

    /* JADX INFO: renamed from: c */
    public static Intent m26663c(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, int i10) {
        int i11 = i10 & 2;
        if (i11 == 0 && (i10 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i11 != 0 && (i10 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, null, i10);
        }
        if ((i10 & 4) == 0 || str != null) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, null, 0);
        }
        String str2 = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (C3408a.m5304i(context, str2) != 0) {
            str2 = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (C3408a.m5304i(context, str2) != 0) {
                throw new RuntimeException(C1364j.m2297c("Permission ", str2, " is required by your application to receive broadcasts, please add it to your manifest"));
            }
        }
        return context.registerReceiver(broadcastReceiver, intentFilter, str2, null);
    }
}
