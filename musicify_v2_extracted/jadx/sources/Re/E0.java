package Re;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.internal.cast.C4417i0;
import com.google.android.gms.internal.cast.C4490r2;
import com.google.android.gms.internal.cast.C4507t3;
import com.google.android.gms.internal.cast.C4521v1;
import com.google.android.gms.internal.cast.M4;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import p060ce.C3202b;
import p060ce.C3205e;
import p060ce.C3210j;
import p146ge.C4993b;
import p206je.C5157d;
import p245le.AbstractC5411p;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E0 implements Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17234a;

    public /* synthetic */ E0(Object obj) {
        this.f17234a = obj;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [java.io.Serializable, java.lang.String[]] */
    @Override // Ve.g
    public void onSuccess(Object obj) {
        C4507t3 c4507t3;
        com.google.android.gms.internal.cast.N2 n2C;
        C3202b c3202b = (C3202b) this.f17234a;
        Bundle bundle = (Bundle) obj;
        c3202b.getClass();
        if (C4521v1.f53335k) {
            Context context = c3202b.f37224a;
            p146ge.B b10 = c3202b.f37229f;
            final C4521v1 c4521v1 = new C4521v1(context, b10, c3202b.f37226c, c3202b.f37234k, c3202b.f37230g);
            final int i10 = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
            boolean z10 = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            boolean z11 = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_ANALYTICS_ENABLED", false);
            C4521v1.f53335k = z11;
            if (i10 == 0) {
                if (!z10 && !z11) {
                    return;
                } else {
                    i10 = 0;
                }
            }
            c4521v1.f53343h = new C4417i0(context, bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_CONSENT_TIMEOUT_SECONDS", 5L));
            final String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String strD = A.c.d(packageName, ".client_cast_analytics_data");
            c4521v1.f53344i = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") != 0 ? 2 : 1;
            Hd.y.b(context);
            c4521v1.f53342g = Hd.y.a().c(Fd.a.f4375e).a("CAST_SENDER_SDK", new Ed.c("proto"), C4490r2.f53274b);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                c4521v1.f53340e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            final SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(strD, 0);
            if (i10 != 0) {
                AbstractC5411p.a aVarA = AbstractC5411p.a();
                aVarA.f64446a = new Eg.a(new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"}, b10);
                aVarA.f64448c = new C5157d[]{p038be.A.f35897c};
                aVarA.f64447b = false;
                aVarA.f64449d = 8426;
                b10.d(0, aVarA.a()).f(new Ve.g() { // from class: com.google.android.gms.internal.cast.j1
                    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
                    @Override // Ve.g
                    public final /* synthetic */ void onSuccess(Object obj2) {
                        G6 g10;
                        Bundle bundle2 = (Bundle) obj2;
                        C4521v1 c4521v2 = c4521v1;
                        C3210j c3210j = c4521v2.f53336a;
                        C5538m.h(c3210j);
                        String str = packageName;
                        int i11 = i10;
                        C4377d0 c4377d0 = c4521v2.f53337b;
                        if (i11 == 3) {
                            g10 = new G6(c4521v2, c4521v2.f53338c, str);
                            c3210j.a(new Mf.c(g10), C3205e.class);
                            if (c4377d0 != null) {
                                c4377d0.a(new C4439k6(g10));
                            }
                        } else if (i11 == 2) {
                            i11 = 2;
                            g10 = new G6(c4521v2, c4521v2.f53338c, str);
                            c3210j.a(new Mf.c(g10), C3205e.class);
                            if (c4377d0 != null) {
                                c4377d0.a(new C4439k6(g10));
                            }
                        }
                        if (i11 == 1 || i11 == 2) {
                            C4395f2 c4395f2 = new C4395f2(sharedPreferences, c4521v2, c4521v2.f53338c, bundle2, str);
                            c3210j.a(new F1(c4395f2), C3205e.class);
                            if (c4377d0 != null) {
                                c4377d0.a(new R1(c4395f2));
                            }
                        }
                    }
                });
            }
            if (z10) {
                C5538m.h(sharedPreferences);
                C4993b c4993b = C4507t3.f53309i;
                synchronized (C4507t3.class) {
                    try {
                        if (C4507t3.f53311k == null) {
                            C4507t3.f53311k = new C4507t3(sharedPreferences, c4521v1, packageName);
                        }
                        c4507t3 = C4507t3.f53311k;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                HashSet hashSet = c4507t3.f53317f;
                SharedPreferences sharedPreferences2 = c4507t3.f53313b;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = c4507t3.f53318g;
                hashSet2.clear();
                c4507t3.f53319h = 0L;
                String str = C4507t3.f53310j;
                boolean zEquals = str.equals(string);
                String str2 = c4507t3.f53314c;
                if (zEquals && str2.equals(string2)) {
                    c4507t3.f53319h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j10 = sharedPreferences2.getLong(str3, 0L);
                            if (j10 != 0 && jCurrentTimeMillis - j10 > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                com.google.android.gms.internal.cast.N2 n2C2 = C4507t3.c(str3.substring(41));
                                if (n2C2 != null) {
                                    hashSet2.add(n2C2);
                                    hashSet.add(n2C2);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (n2C = C4507t3.c(str3.substring(41))) != null) {
                                hashSet.add(n2C);
                            }
                        }
                    }
                    c4507t3.b(hashSet3);
                    C5538m.h(c4507t3.f53316e);
                    C5538m.h(c4507t3.f53315d);
                    c4507t3.f53316e.post(c4507t3.f53315d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    c4507t3.b(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str).putString("feature_usage_package_name", str2).apply();
                }
                C4507t3.a(com.google.android.gms.internal.cast.N2.CAST_CONTEXT);
            }
            if (C4521v1.f53335k) {
                synchronized (M4.class) {
                    if (M4.f52953a == null) {
                        M4 m10 = new M4();
                        new ConcurrentHashMap();
                        M4.f52953a = m10;
                    }
                }
            }
        }
    }
}
