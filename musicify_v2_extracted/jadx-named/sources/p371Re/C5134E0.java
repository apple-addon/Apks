package p371Re;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import be.C9953A;
import com.google.android.gms.internal.cast.C16592M4;
import com.google.android.gms.internal.cast.C16771i0;
import com.google.android.gms.internal.cast.C16854r2;
import com.google.android.gms.internal.cast.C16873t3;
import com.google.android.gms.internal.cast.C16889v1;
import com.google.android.gms.internal.cast.EnumC16598N2;
import ge.C18721B;
import ge.C18732b;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import je.C19514d;
import ne.C20856m;
import p000A.C0002c;
import p101Ed.C1061c;
import p104Eg.C1096a;
import p122Fd.C1414a;
import p163Hd.C1962y;
import p268Mf.C3723c;
import p452Ve.InterfaceC7197g;
import p582ce.C10309b;
import p582ce.C10312e;
import p582ce.C10317j;
import p750le.AbstractC20376p;

/* JADX INFO: renamed from: Re.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5134E0 implements InterfaceC7197g {

    /* JADX INFO: renamed from: a */
    public final Object f17453a;

    public /* synthetic */ C5134E0(Object obj) {
        this.f17453a = obj;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [java.io.Serializable, java.lang.String[]] */
    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        C16873t3 c16873t3;
        EnumC16598N2 enumC16598N2M20687c;
        C10309b c10309b = (C10309b) this.f17453a;
        Bundle bundle = (Bundle) obj;
        c10309b.getClass();
        if (C16889v1.f54776k) {
            Context context = c10309b.f37803a;
            C18721B c18721b = c10309b.f37808f;
            final C16889v1 c16889v1 = new C16889v1(context, c18721b, c10309b.f37805c, c10309b.f37813k, c10309b.f37809g);
            final int i10 = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
            boolean z10 = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            boolean z11 = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_ANALYTICS_ENABLED", false);
            C16889v1.f54776k = z11;
            if (i10 == 0) {
                if (!z10 && !z11) {
                    return;
                } else {
                    i10 = 0;
                }
            }
            c16889v1.f54784h = new C16771i0(context, bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_CONSENT_TIMEOUT_SECONDS", 5L));
            final String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String strM10d = C0002c.m10d(packageName, ".client_cast_analytics_data");
            c16889v1.f54785i = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") != 0 ? 2 : 1;
            C1962y.m3270b(context);
            c16889v1.f54783g = C1962y.m3269a().m3271c(C1414a.f4395e).mo1788a("CAST_SENDER_SDK", new C1061c("proto"), C16854r2.f54714b);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                c16889v1.f54781e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            final SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(strM10d, 0);
            if (i10 != 0) {
                AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
                aVarM26842a.f66090a = new C1096a(new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"}, c18721b);
                aVarM26842a.f66092c = new C19514d[]{C9953A.f36452c};
                aVarM26842a.f66091b = false;
                aVarM26842a.f66093d = 8426;
                c18721b.m26404d(0, aVarM26842a.m26843a()).mo9666f(new InterfaceC7197g() { // from class: com.google.android.gms.internal.cast.j1
                    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
                    @Override // p452Ve.InterfaceC7197g
                    public final /* synthetic */ void onSuccess(Object obj2) {
                        C16546G6 c16546g6;
                        Bundle bundle2 = (Bundle) obj2;
                        C16889v1 c16889v2 = c16889v1;
                        C10317j c10317j = c16889v2.f54777a;
                        C20856m.m27427h(c10317j);
                        String str = packageName;
                        int i11 = i10;
                        C16726d0 c16726d0 = c16889v2.f54778b;
                        if (i11 == 3) {
                            c16546g6 = new C16546G6(c16889v2, c16889v2.f54779c, str);
                            c10317j.m14802a(new C3723c(c16546g6), C10312e.class);
                            if (c16726d0 != null) {
                                c16726d0.m20515a(new C16795k6(c16546g6));
                            }
                        } else if (i11 == 2) {
                            i11 = 2;
                            c16546g6 = new C16546G6(c16889v2, c16889v2.f54779c, str);
                            c10317j.m14802a(new C3723c(c16546g6), C10312e.class);
                            if (c16726d0 != null) {
                                c16726d0.m20515a(new C16795k6(c16546g6));
                            }
                        }
                        if (i11 == 1 || i11 == 2) {
                            C16746f2 c16746f2 = new C16746f2(sharedPreferences, c16889v2, c16889v2.f54779c, bundle2, str);
                            c10317j.m14802a(new C16533F1(c16746f2), C10312e.class);
                            if (c16726d0 != null) {
                                c16726d0.m20515a(new C16628R1(c16746f2));
                            }
                        }
                    }
                });
            }
            if (z10) {
                C20856m.m27427h(sharedPreferences);
                C18732b c18732b = C16873t3.f54750i;
                synchronized (C16873t3.class) {
                    try {
                        if (C16873t3.f54752k == null) {
                            C16873t3.f54752k = new C16873t3(sharedPreferences, c16889v1, packageName);
                        }
                        c16873t3 = C16873t3.f54752k;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                HashSet hashSet = c16873t3.f54758f;
                SharedPreferences sharedPreferences2 = c16873t3.f54754b;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = c16873t3.f54759g;
                hashSet2.clear();
                c16873t3.f54760h = 0L;
                String str = C16873t3.f54751j;
                boolean zEquals = str.equals(string);
                String str2 = c16873t3.f54755c;
                if (zEquals && str2.equals(string2)) {
                    c16873t3.f54760h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j10 = sharedPreferences2.getLong(str3, 0L);
                            if (j10 != 0 && jCurrentTimeMillis - j10 > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                EnumC16598N2 enumC16598N2M20687c2 = C16873t3.m20687c(str3.substring(41));
                                if (enumC16598N2M20687c2 != null) {
                                    hashSet2.add(enumC16598N2M20687c2);
                                    hashSet.add(enumC16598N2M20687c2);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (enumC16598N2M20687c = C16873t3.m20687c(str3.substring(41))) != null) {
                                hashSet.add(enumC16598N2M20687c);
                            }
                        }
                    }
                    c16873t3.m20688b(hashSet3);
                    C20856m.m27427h(c16873t3.f54757e);
                    C20856m.m27427h(c16873t3.f54756d);
                    c16873t3.f54757e.post(c16873t3.f54756d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    c16873t3.m20688b(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str).putString("feature_usage_package_name", str2).apply();
                }
                C16873t3.m20686a(EnumC16598N2.CAST_CONTEXT);
            }
            if (C16889v1.f54776k) {
                synchronized (C16592M4.class) {
                    if (C16592M4.f54389a == null) {
                        C16592M4 c16592m4 = new C16592M4();
                        new ConcurrentHashMap();
                        C16592M4.f54389a = c16592m4;
                    }
                }
            }
        }
    }
}
