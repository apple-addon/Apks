package com.apple.android.music.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.fragment.app.C8990H;
import cc.C10283a;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p138G8.C1588i;
import p270Mh.C3747a;
import p270Mh.C3759m;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p296O2.AbstractC4310e;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p603dc.C18088c;
import p712ja.C19374E0;
import p712ja.C19422c;
import p712ja.C19444k;
import p734kb.C19887a;
import p734kb.C19892f;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.utils.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15555f {

    /* JADX INFO: renamed from: a */
    public final Context f52639a;

    /* JADX INFO: renamed from: b */
    public final C8990H f52640b;

    /* JADX INFO: renamed from: c */
    public int f52641c;

    /* JADX INFO: renamed from: d */
    public final boolean f52642d = true;

    /* JADX INFO: renamed from: com.apple.android.music.utils.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC0873e<SoftwareUpdatesResponse> {
        public a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(SoftwareUpdatesResponse softwareUpdatesResponse) throws Throwable {
            C15555f c15555f = C15555f.this;
            Map<String, Object> appleApps = softwareUpdatesResponse.getAppleApps();
            LinkedTreeMap linkedTreeMap = (LinkedTreeMap) appleApps.get("AppleMusic_2");
            LinkedTreeMap linkedTreeMap2 = (LinkedTreeMap) appleApps.get("AppleMusic_Beta");
            try {
                if (c15555f.f52642d) {
                    return;
                }
                if (linkedTreeMap != null && linkedTreeMap.get("version") != null) {
                    double dDoubleValue = ((Double) linkedTreeMap.get("version")).doubleValue();
                    String value = String.valueOf(dDoubleValue);
                    C19422c c19422c = C19422c.f62311a;
                    C19981l.m26525g(value, "value");
                    C19422c.f62311a.getClass();
                    C19422c.m25780f().m25683h(C19422c.f62328j, value);
                    if (dDoubleValue > c15555f.f52641c) {
                        if (!((Boolean) linkedTreeMap.get("mandatoryUpdate")).booleanValue()) {
                            C15500I0.m19347l(new C15558g(c15555f));
                            return;
                        }
                        c15555f.m19396c();
                        C7858c c7858c = C4087Y.f13770a;
                        C4101g.m6222d(ExecutorC7857b.f26834b, new C19444k(2, null));
                        return;
                    }
                    return;
                }
                if (linkedTreeMap2 == null || linkedTreeMap2.get("version") == null) {
                    return;
                }
                double dDoubleValue2 = ((Double) linkedTreeMap2.get("version")).doubleValue();
                String value2 = String.valueOf(dDoubleValue2);
                C19422c c19422c2 = C19422c.f62311a;
                C19981l.m26525g(value2, "value");
                C19422c.f62311a.getClass();
                C19422c.m25780f().m25683h(C19422c.f62328j, value2);
                if (dDoubleValue2 > c15555f.f52641c) {
                    if (!((Boolean) linkedTreeMap2.get("mandatoryUpdate")).booleanValue()) {
                        C15500I0.m19347l(new C15558g(c15555f));
                        return;
                    }
                    c15555f.m19396c();
                    C7858c c7858c2 = C4087Y.f13770a;
                    C4101g.m6222d(ExecutorC7857b.f26834b, new C19444k(2, null));
                }
            } catch (Exception e10) {
                C18088c.m24075b("Error when checking for app update " + e10);
            }
        }
    }

    public C15555f(Context context) {
        this.f52639a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m19394a() {
        double d10;
        long j10;
        try {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication appleMusicApplicationM15195c = AppleMusicApplication.C10541a.m15195c();
            this.f52641c = appleMusicApplicationM15195c.getPackageManager().getPackageInfo(appleMusicApplicationM15195c.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            this.f52641c = 0;
        }
        try {
            C19422c.f62311a.getClass();
            d10 = Double.parseDouble((String) C19422c.m25780f().m25679d(C19422c.f62328j, "0"));
        } catch (NumberFormatException unused2) {
            d10 = 0.0d;
        }
        C19422c c19422c = C19422c.f62311a;
        c19422c.getClass();
        C19374E0 c19374e0M25780f = C19422c.m25780f();
        Boolean bool = Boolean.FALSE;
        AbstractC4310e.a<Boolean> aVar = C19422c.f62330l;
        if (((Boolean) c19374e0M25780f.m25679d(aVar, bool)).booleanValue() && this.f52641c < d10) {
            m19396c();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f52642d) {
            String value = String.valueOf(jCurrentTimeMillis);
            C19981l.m26525g(value, "value");
            c19422c.getClass();
            C19422c.m25780f().m25683h(C19422c.f62329k, value);
            m19395b();
            return;
        }
        C19422c.m25780f().m25683h(aVar, bool);
        try {
            j10 = Long.parseLong((String) C19422c.m25780f().m25679d(C19422c.f62329k, "0"));
        } catch (NumberFormatException unused3) {
            j10 = 0;
        }
        if (jCurrentTimeMillis - j10 > 86400000) {
            String value2 = String.valueOf(jCurrentTimeMillis);
            C19981l.m26525g(value2, "value");
            C19422c.f62311a.getClass();
            C19422c.m25780f().m25683h(C19422c.f62329k, value2);
            m19395b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19395b() {
        Gson gson = C19892f.f64339a;
        C3759m c3759mM32294i = new C3747a(new C19887a()).m32294i(C25431a.m31570a());
        a aVar = new a();
        C11497D0 c11497d0 = new C11497D0();
        c11497d0.f41620a = new C1588i(this, 6);
        c3759mM32294i.m32295j(aVar, c11497d0.m15767a());
    }

    /* JADX INFO: renamed from: c */
    public final void m19396c() {
        String simpleName = C10283a.class.getSimpleName();
        C8990H c8990h = this.f52640b;
        if (((C10283a) c8990h.m12158E(simpleName)) == null) {
            C10283a c10283a = new C10283a();
            c10283a.setCancelable(false);
            c10283a.show(c8990h, simpleName);
        }
    }

    public C15555f(TopNavigationActivity topNavigationActivity, C8990H c8990h) {
        this.f52639a = topNavigationActivity;
        this.f52640b = c8990h;
    }
}
