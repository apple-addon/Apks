package Rb;

import E1.M;
import F7.C1130i;
import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f16989a = p042bi.o.t("logcat", "-d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p020ai.t f16990b = p020ai.l.b(new C1130i(1));

    public static final boolean a(InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(1970345633);
        boolean zE = M.e(interfaceC6988n, R.bool.is_tablet);
        interfaceC6988n.J();
        return zE;
    }

    public static final boolean b(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
        return (Settings.Global.getFloat(contentResolver, "transition_animation_scale", 1.0f) == 0.0f || Settings.Global.getFloat(contentResolver, "window_animation_scale", 1.0f) == 0.0f) ? false : true;
    }

    public static void c(String str, int i10, String str2, int i11, String str3, String str4, String str5, String str6, boolean z10, Map map, N8.d dVar, String str7, String str8, int i12) {
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        String str9 = (i12 & 16) != 0 ? null : str3;
        String str10 = (i12 & 32) != 0 ? null : str4;
        String str11 = (i12 & 64) != 0 ? null : str5;
        String str12 = (i12 & 128) != 0 ? null : str6;
        boolean z11 = (i12 & 256) == 0 ? z10 : false;
        Map map2 = (i12 & 512) != 0 ? null : map;
        String str13 = (i12 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : str7;
        String str14 = (i12 & 4096) == 0 ? str8 : null;
        N8.c.b bVar = new N8.c.b();
        bVar.f13233a = str;
        bVar.f13236d = i10;
        bVar.f13234b = str2;
        N8.c.Companion.getClass();
        bVar.f13235c = N8.c.C0128c.a(i11);
        bVar.f13241i = str9;
        bVar.f13240h = str10;
        bVar.f13245n = str12;
        bVar.l = z11;
        bVar.b(System.currentTimeMillis());
        bVar.f13242j = str13;
        bVar.f13243k = str14;
        bVar.f13246o = map2;
        if (dVar != null) {
            dVar.k(bVar.a(), str11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean d(InterfaceC6988n interfaceC6988n) {
        boolean z10;
        interfaceC6988n.P(-53406782);
        interfaceC6988n.P(876169936);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            if (A.b.g()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.h()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            objA = C4.f.h(Boolean.valueOf(z10));
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        interfaceC6988n.J();
        androidx.lifecycle.C c10 = (androidx.lifecycle.C) interfaceC6988n.y(p333q3.c.f69365a);
        interfaceC6988n.P(876175577);
        boolean zC = interfaceC6988n.C(c10);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == obj) {
            objA2 = new D(c10, interfaceC7000t0, null);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        V.g(c10, (p308oi.p) objA2, interfaceC6988n);
        boolean zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
        interfaceC6988n.J();
        return zBooleanValue;
    }

    public static final boolean e(InterfaceC6988n interfaceC6988n) {
        o oVar;
        o oVar2;
        interfaceC6988n.P(-1097088201);
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        interfaceC6988n.P(1509760862);
        boolean zO = interfaceC6988n.O(context);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            p373s2.b devicePerformance = (p373s2.b) f16990b.getValue();
            kotlin.jvm.internal.l.g(context, "context");
            kotlin.jvm.internal.l.g(devicePerformance, "devicePerformance");
            int i10 = Build.VERSION.SDK_INT;
            boolean z10 = false;
            if (i10 >= 31) {
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (activityManager == null || !activityManager.isLowRamDevice()) {
                    int iA = devicePerformance.a();
                    if (iA != 0) {
                        if (iA >= 33) {
                            oVar2 = o.HIGH;
                        } else {
                            oVar2 = iA >= 31 ? o.MID : o.LOW;
                        }
                        Objects.toString(oVar2);
                    } else if (activityManager == null) {
                        oVar2 = o.MID;
                    } else {
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        activityManager.getMemoryInfo(memoryInfo);
                        double d10 = memoryInfo.totalMem / 1.073741824E9d;
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        if (d10 < 6.5d || iAvailableProcessors <= 4) {
                            oVar = o.LOW;
                        } else {
                            oVar = (d10 < 9.0d || iAvailableProcessors <= 6) ? o.MID : o.HIGH;
                        }
                        String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d10)}, 1));
                        if (i10 >= 31) {
                            String unused = Build.SOC_MANUFACTURER;
                            String unused2 = Build.SOC_MODEL;
                        }
                        Objects.toString(oVar);
                        oVar2 = oVar;
                    }
                } else {
                    oVar2 = o.LOW;
                }
                z10 = oVar2 == o.LOW;
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                z10 = !z10;
            }
            objA = Boolean.valueOf(z10);
            interfaceC6988n.t(objA);
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        interfaceC6988n.J();
        interfaceC6988n.J();
        return zBooleanValue;
    }
}
