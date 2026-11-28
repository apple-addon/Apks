package com.apple.android.music.utils;

import Nj.C1699g;
import android.content.Context;
import android.content.pm.PackageManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import p202ja.C5107c;
import p202ja.C5123k;
import p224kb.C5247a;
import p224kb.C5252f;

/* JADX INFO: renamed from: com.apple.android.music.utils.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4147f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f51258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.fragment.app.H f51259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f51260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f51261d = true;

    /* JADX INFO: renamed from: com.apple.android.music.utils.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.e<SoftwareUpdatesResponse> {
        public a() {
        }

        @Override // Dh.e
        public final void accept(SoftwareUpdatesResponse softwareUpdatesResponse) throws Throwable {
            C4147f c4147f = C4147f.this;
            Map<String, Object> appleApps = softwareUpdatesResponse.getAppleApps();
            LinkedTreeMap linkedTreeMap = (LinkedTreeMap) appleApps.get("AppleMusic_2");
            LinkedTreeMap linkedTreeMap2 = (LinkedTreeMap) appleApps.get("AppleMusic_Beta");
            try {
                if (c4147f.f51261d) {
                    return;
                }
                if (linkedTreeMap != null && linkedTreeMap.get("version") != null) {
                    double dDoubleValue = ((Double) linkedTreeMap.get("version")).doubleValue();
                    String value = String.valueOf(dDoubleValue);
                    C5107c c5107c = C5107c.f60731a;
                    kotlin.jvm.internal.l.g(value, "value");
                    C5107c.f60731a.getClass();
                    C5107c.f().h(C5107c.f60748j, value);
                    if (dDoubleValue > c4147f.f51260c) {
                        if (!((Boolean) linkedTreeMap.get("mandatoryUpdate")).booleanValue()) {
                            I0.l(new C4149g(c4147f));
                            return;
                        }
                        c4147f.c();
                        Xj.c cVar = Nj.Y.f13596a;
                        C1699g.d(Xj.b.f26480b, new C5123k(2, null));
                        return;
                    }
                    return;
                }
                if (linkedTreeMap2 == null || linkedTreeMap2.get("version") == null) {
                    return;
                }
                double dDoubleValue2 = ((Double) linkedTreeMap2.get("version")).doubleValue();
                String value2 = String.valueOf(dDoubleValue2);
                C5107c c5107c2 = C5107c.f60731a;
                kotlin.jvm.internal.l.g(value2, "value");
                C5107c.f60731a.getClass();
                C5107c.f().h(C5107c.f60748j, value2);
                if (dDoubleValue2 > c4147f.f51260c) {
                    if (!((Boolean) linkedTreeMap2.get("mandatoryUpdate")).booleanValue()) {
                        I0.l(new C4149g(c4147f));
                        return;
                    }
                    c4147f.c();
                    Xj.c cVar2 = Nj.Y.f13596a;
                    C1699g.d(Xj.b.f26480b, new C5123k(2, null));
                }
            } catch (Exception e10) {
                p080dc.c.b("Error when checking for app update " + e10);
            }
        }
    }

    public C4147f(Context context) {
        this.f51258a = context;
    }

    public final void a() {
        double d10;
        long j10;
        try {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication appleMusicApplicationC = AppleMusicApplication.a.c();
            this.f51260c = appleMusicApplicationC.getPackageManager().getPackageInfo(appleMusicApplicationC.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            this.f51260c = 0;
        }
        try {
            C5107c.f60731a.getClass();
            d10 = Double.parseDouble((String) C5107c.f().d(C5107c.f60748j, "0"));
        } catch (NumberFormatException unused2) {
            d10 = 0.0d;
        }
        C5107c c5107c = C5107c.f60731a;
        c5107c.getClass();
        p202ja.E0 e0F = C5107c.f();
        Boolean bool = Boolean.FALSE;
        O2.e.a<Boolean> aVar = C5107c.l;
        if (((Boolean) e0F.d(aVar, bool)).booleanValue() && this.f51260c < d10) {
            c();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f51261d) {
            String value = String.valueOf(jCurrentTimeMillis);
            kotlin.jvm.internal.l.g(value, "value");
            c5107c.getClass();
            C5107c.f().h(C5107c.f60749k, value);
            b();
            return;
        }
        C5107c.f().h(aVar, bool);
        try {
            j10 = Long.parseLong((String) C5107c.f().d(C5107c.f60749k, "0"));
        } catch (NumberFormatException unused3) {
            j10 = 0;
        }
        if (jCurrentTimeMillis - j10 > 86400000) {
            String value2 = String.valueOf(jCurrentTimeMillis);
            kotlin.jvm.internal.l.g(value2, "value");
            C5107c.f60731a.getClass();
            C5107c.f().h(C5107c.f60749k, value2);
            b();
        }
    }

    public final void b() {
        Gson gson = C5252f.f62724a;
        Mh.m mVarI = new Mh.a(new C5247a()).i(p502yh.a.a());
        a aVar = new a();
        com.apple.android.music.common.D0 d10 = new com.apple.android.music.common.D0();
        d10.f40435a = new G8.i(this, 6);
        mVarI.j(aVar, d10.a());
    }

    public final void c() {
        String simpleName = p058cc.a.class.getSimpleName();
        androidx.fragment.app.H h3 = this.f51259b;
        if (((p058cc.a) h3.E(simpleName)) == null) {
            p058cc.a aVar = new p058cc.a();
            aVar.setCancelable(false);
            aVar.show(h3, simpleName);
        }
    }

    public C4147f(TopNavigationActivity topNavigationActivity, androidx.fragment.app.H h3) {
        this.f51258a = topNavigationActivity;
        this.f51259b = h3;
    }
}
