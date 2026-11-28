package p368Rb;

import ai.C8535l;
import ai.C8543t;
import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10076o;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p048C4.C0558f;
import p089E1.C0953M;
import p116F7.C1326i;
import p282N8.C3931c;
import p282N8.C3932d;
import p347Qb.C4777a;
import p803oi.InterfaceC21237p;
import p824q3.C21845c;
import p864s2.InterfaceC23014b;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Rb.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5054I {

    /* JADX INFO: renamed from: a */
    public static final List<String> f17205a = C10076o.m14390t("logcat", "-d");

    /* JADX INFO: renamed from: b */
    public static final C8543t f17206b = C8535l.m11031b(new C1326i(1));

    /* JADX INFO: renamed from: a */
    public static final boolean m7345a(InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(1970345633);
        boolean zM1664e = C0953M.m1664e(interfaceC25604n, R.bool.is_tablet);
        interfaceC25604n.mo31804J();
        return zM1664e;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m7346b(Context context) {
        C19981l.m26525g(context, "context");
        ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
        return (Settings.Global.getFloat(contentResolver, "transition_animation_scale", 1.0f) == 0.0f || Settings.Global.getFloat(contentResolver, "window_animation_scale", 1.0f) == 0.0f) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static void m7347c(String str, int i10, String str2, int i11, String str3, String str4, String str5, String str6, boolean z10, Map map, C3932d c3932d, String str7, String str8, int i12) {
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        String str9 = (i12 & 16) != 0 ? null : str3;
        String str10 = (i12 & 32) != 0 ? null : str4;
        String str11 = (i12 & 64) != 0 ? null : str5;
        String str12 = (i12 & 128) != 0 ? null : str6;
        boolean z11 = (i12 & 256) == 0 ? z10 : false;
        Map map2 = (i12 & 512) != 0 ? null : map;
        String str13 = (i12 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : str7;
        String str14 = (i12 & 4096) == 0 ? str8 : null;
        C3931c.b bVar = new C3931c.b();
        bVar.f13401a = str;
        bVar.f13404d = i10;
        bVar.f13402b = str2;
        C3931c.Companion.getClass();
        bVar.f13403c = C3931c.c.m6024a(i11);
        bVar.f13409i = str9;
        bVar.f13408h = str10;
        bVar.f13414n = str12;
        bVar.f13412l = z11;
        bVar.m6023b(System.currentTimeMillis());
        bVar.f13410j = str13;
        bVar.f13411k = str14;
        bVar.f13415o = map2;
        if (c3932d != null) {
            c3932d.m6038k(bVar.m6022a(), str11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final boolean m7348d(InterfaceC25604n interfaceC25604n) {
        boolean z10;
        interfaceC25604n.mo31810P(-53406782);
        interfaceC25604n.mo31810P(876169936);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            if (C0001b.m7g()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7054h()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            objMo31795A = C0558f.m1093h(Boolean.valueOf(z10));
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        interfaceC25604n.mo31804J();
        InterfaceC9131C interfaceC9131C = (InterfaceC9131C) interfaceC25604n.mo31835y(C21845c.f71070a);
        interfaceC25604n.mo31810P(876175577);
        boolean zMo31797C = interfaceC25604n.mo31797C(interfaceC9131C);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj) {
            objMo31795A2 = new C5049D(interfaceC9131C, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(interfaceC9131C, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        boolean zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
        interfaceC25604n.mo31804J();
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m7349e(InterfaceC25604n interfaceC25604n) {
        EnumC5069o enumC5069o;
        EnumC5069o enumC5069o2;
        interfaceC25604n.mo31810P(-1097088201);
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        interfaceC25604n.mo31810P(1509760862);
        boolean zMo31809O = interfaceC25604n.mo31809O(context);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            InterfaceC23014b devicePerformance = (InterfaceC23014b) f17206b.getValue();
            C19981l.m26525g(context, "context");
            C19981l.m26525g(devicePerformance, "devicePerformance");
            int i10 = Build.VERSION.SDK_INT;
            boolean z10 = false;
            if (i10 >= 31) {
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (activityManager == null || !activityManager.isLowRamDevice()) {
                    int iMo29347a = devicePerformance.mo29347a();
                    if (iMo29347a != 0) {
                        if (iMo29347a >= 33) {
                            enumC5069o2 = EnumC5069o.HIGH;
                        } else {
                            enumC5069o2 = iMo29347a >= 31 ? EnumC5069o.MID : EnumC5069o.LOW;
                        }
                        Objects.toString(enumC5069o2);
                    } else if (activityManager == null) {
                        enumC5069o2 = EnumC5069o.MID;
                    } else {
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        activityManager.getMemoryInfo(memoryInfo);
                        double d10 = memoryInfo.totalMem / 1.073741824E9d;
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        if (d10 < 6.5d || iAvailableProcessors <= 4) {
                            enumC5069o = EnumC5069o.LOW;
                        } else {
                            enumC5069o = (d10 < 9.0d || iAvailableProcessors <= 6) ? EnumC5069o.MID : EnumC5069o.HIGH;
                        }
                        String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d10)}, 1));
                        if (i10 >= 31) {
                            String unused = Build.SOC_MANUFACTURER;
                            String unused2 = Build.SOC_MODEL;
                        }
                        Objects.toString(enumC5069o);
                        enumC5069o2 = enumC5069o;
                    }
                } else {
                    enumC5069o2 = EnumC5069o.LOW;
                }
                z10 = enumC5069o2 == EnumC5069o.LOW;
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                z10 = !z10;
            }
            objMo31795A = Boolean.valueOf(z10);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        boolean zBooleanValue = ((Boolean) objMo31795A).booleanValue();
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return zBooleanValue;
    }
}
