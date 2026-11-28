package com.apple.android.music.navigation.deeplink;

import ai.C8541r;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p054Ca.EnumC0614d;
import p067D1.C0767v;
import p118F9.C1364j;
import p195J3.C2446B;
import p262M9.C3671p;
import p292Nj.C4076S0;
import p292Nj.C4125s;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13383A {

    /* JADX INFO: renamed from: a */
    public static final C13383A f46805a = new C13383A();

    /* JADX INFO: renamed from: b */
    public static a f46806b;

    /* JADX INFO: renamed from: c */
    public static C4125s f46807c;

    /* JADX INFO: renamed from: d */
    public static boolean f46808d;

    /* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f46809a;

        /* JADX INFO: renamed from: b */
        public final String f46810b;

        /* JADX INFO: renamed from: c */
        public final boolean f46811c;

        /* JADX INFO: renamed from: d */
        public final String f46812d;

        /* JADX INFO: renamed from: e */
        public final String f46813e;

        public a(int i10, String str, String str2, String str3, boolean z10) {
            this.f46809a = i10;
            this.f46810b = str;
            this.f46811c = z10;
            this.f46812d = str2;
            this.f46813e = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f46809a == aVar.f46809a && C19981l.m26521c(this.f46810b, aVar.f46810b) && this.f46811c == aVar.f46811c && C19981l.m26521c(this.f46812d, aVar.f46812d) && C19981l.m26521c(this.f46813e, aVar.f46813e);
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.f46809a) * 31;
            String str = this.f46810b;
            int iM2296b = C1364j.m2296b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f46811c);
            String str2 = this.f46812d;
            int iHashCode2 = (iM2296b + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f46813e;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PendingSdkAuthRequest(sdkVersion=");
            sb2.append(this.f46809a);
            sb2.append(", referrerAppPackage=");
            sb2.append(this.f46810b);
            sb2.append(", isInstallReferrerDeeplink=");
            sb2.append(this.f46811c);
            sb2.append(", devToken=");
            sb2.append(this.f46812d);
            sb2.append(", appName=");
            return C2446B.m3847a(sb2, this.f46813e, ")");
        }
    }

    static {
        C19965G.f64588a.mo26494b(C13383A.class).mo26515i();
    }

    /* JADX INFO: renamed from: b */
    public static void m16978b(int i10, Intent intent) {
        C4125s c4125s = f46807c;
        if (c4125s != null) {
            c4125s.m6292m0(new C13386D(i10, intent));
        }
        f46807c = null;
        f46806b = null;
        f46808d = false;
    }

    /* JADX INFO: renamed from: c */
    public static void m16979c(int i10, Intent intent, ActivityC9033t activityC9033t) {
        a aVar = f46806b;
        Objects.toString(intent);
        if (aVar != null && aVar.f46811c && aVar.f46809a < 3) {
            String stringExtra = intent != null ? intent.getStringExtra("music_user_token") : null;
            if (stringExtra != null) {
                stringExtra.length();
            }
            Uri.Builder builderScheme = new Uri.Builder().scheme("musicsdk");
            String str = aVar.f46810b;
            Uri.Builder builderAppendPath = builderScheme.authority(str).appendPath("authenticateresult");
            if (intent != null) {
                String stringExtra2 = intent.getStringExtra("music_user_token");
                if (stringExtra2 != null && stringExtra2.length() != 0) {
                    builderAppendPath.appendQueryParameter("usertoken", Uri.encode(stringExtra2));
                } else if (intent.hasExtra("music_user_token_error")) {
                    EnumC0614d enumC0614d = EnumC0614d.UNKNOWN;
                    intent.getIntExtra("music_user_token_error", enumC0614d.m1174a());
                    builderAppendPath.appendQueryParameter("music_user_token_error", String.valueOf(intent.getIntExtra("music_user_token_error", enumC0614d.m1174a())));
                }
            }
            Uri uriBuild = builderAppendPath.build();
            C19981l.m26524f(uriBuild, "build(...)");
            m16980d(activityC9033t, str, uriBuild);
        }
        m16978b(i10, intent);
        if (aVar == null || aVar.f46811c) {
            return;
        }
        activityC9033t.moveTaskToBack(true);
    }

    /* JADX INFO: renamed from: d */
    public static void m16980d(ActivityC9033t activityC9033t, String str, Uri uri) {
        if (str == null || str.length() == 0) {
            return;
        }
        Objects.toString(uri);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.setPackage(str);
        intent.setFlags(268435456);
        try {
            activityC9033t.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
        } catch (SecurityException e10) {
            Objects.toString(uri);
            FirebaseCrashlytics.getInstance().recordException(new Throwable("SecurityException! musicSDK return uri: " + uri + ", storefront: " + C0767v.m1394e().m26799k(), e10));
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m16981e(ActivityC9033t activityC9033t, Bundle bundle, String str) {
        if (activityC9033t instanceof MainActivity) {
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putString("sdk_auth_result_key", str);
            C3671p.m5687d(activityC9033t, R.id.sdk_landing_fragment, bundle2, 4);
            return;
        }
        C13383A c13383a = f46805a;
        if (str == null) {
            c13383a.getClass();
            m16978b(0, null);
            return;
        }
        c13383a.getClass();
        C8990H c8990hM12337M = activityC9033t.m12337M();
        Bundle bundle3 = new Bundle();
        bundle3.putInt("sdk_auth_result_code", 0);
        bundle3.putParcelable("sdk_auth_result_data", null);
        Unit unit = Unit.f64582a;
        c8990hM12337M.m12189g0(str, bundle3);
    }

    /* JADX INFO: renamed from: f */
    public static void m16982f(String str, String str2, String str3, ActivityC9033t activityC9033t) {
        Bundle bundle = new Bundle();
        bundle.putString("url", "https://finance-app.itunes.apple.com/sdkSubscribe");
        bundle.putString("developer_token", str);
        bundle.putString("sdk_app_package", str3);
        bundle.putString("sdk_app_name", str2);
        m16981e(activityC9033t, bundle, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m16983a(AbstractC18775c abstractC18775c) {
        C13384B c13384b;
        if (abstractC18775c instanceof C13384B) {
            c13384b = (C13384B) abstractC18775c;
            int i10 = c13384b.f46816c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c13384b.f46816c = i10 - Integer.MIN_VALUE;
            } else {
                c13384b = new C13384B(this, abstractC18775c);
            }
        } else {
            c13384b = new C13384B(this, abstractC18775c);
        }
        Object objM6185d = c13384b.f46814a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c13384b.f46816c;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM6185d);
                C4125s c4125s = new C4125s();
                f46807c = c4125s;
                C13385C c13385c = new C13385C(c4125s, null);
                c13384b.f46816c = 1;
                objM6185d = C4076S0.m6185d(300000L, c13385c, c13384b);
                if (objM6185d == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM6185d);
            }
            C13386D c13386d = (C13386D) objM6185d;
            f46806b = null;
            f46807c = null;
            f46808d = false;
            return c13386d;
        } catch (Throwable th2) {
            f46806b = null;
            f46807c = null;
            f46808d = false;
            throw th2;
        }
    }
}
