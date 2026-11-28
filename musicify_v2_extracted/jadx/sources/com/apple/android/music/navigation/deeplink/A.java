package com.apple.android.music.navigation.deeplink;

import Nj.C1722s;
import Nj.S0;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f45557a = new A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f45558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C1722s f45559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f45560d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f45561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f45562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f45563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f45564d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f45565e;

        public a(int i10, String str, String str2, String str3, boolean z10) {
            this.f45561a = i10;
            this.f45562b = str;
            this.f45563c = z10;
            this.f45564d = str2;
            this.f45565e = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f45561a == aVar.f45561a && kotlin.jvm.internal.l.c(this.f45562b, aVar.f45562b) && this.f45563c == aVar.f45563c && kotlin.jvm.internal.l.c(this.f45564d, aVar.f45564d) && kotlin.jvm.internal.l.c(this.f45565e, aVar.f45565e);
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.f45561a) * 31;
            String str = this.f45562b;
            int iB = F9.j.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f45563c);
            String str2 = this.f45564d;
            int iHashCode2 = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f45565e;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("PendingSdkAuthRequest(sdkVersion=");
            sb2.append(this.f45561a);
            sb2.append(", referrerAppPackage=");
            sb2.append(this.f45562b);
            sb2.append(", isInstallReferrerDeeplink=");
            sb2.append(this.f45563c);
            sb2.append(", devToken=");
            sb2.append(this.f45564d);
            sb2.append(", appName=");
            return J3.B.a(sb2, this.f45565e, ")");
        }
    }

    static {
        kotlin.jvm.internal.G.f62970a.b(A.class).i();
    }

    public static void b(int i10, Intent intent) {
        C1722s c1722s = f45559c;
        if (c1722s != null) {
            c1722s.m0(new D(i10, intent));
        }
        f45559c = null;
        f45558b = null;
        f45560d = false;
    }

    public static void c(int i10, Intent intent, ActivityC2871t activityC2871t) {
        a aVar = f45558b;
        Objects.toString(intent);
        if (aVar != null && aVar.f45563c && aVar.f45561a < 3) {
            String stringExtra = intent != null ? intent.getStringExtra("music_user_token") : null;
            if (stringExtra != null) {
                stringExtra.length();
            }
            Uri.Builder builderScheme = new Uri.Builder().scheme("musicsdk");
            String str = aVar.f45562b;
            Uri.Builder builderAppendPath = builderScheme.authority(str).appendPath("authenticateresult");
            if (intent != null) {
                String stringExtra2 = intent.getStringExtra("music_user_token");
                if (stringExtra2 != null && stringExtra2.length() != 0) {
                    builderAppendPath.appendQueryParameter("usertoken", Uri.encode(stringExtra2));
                } else if (intent.hasExtra("music_user_token_error")) {
                    Ca.d dVar = Ca.d.UNKNOWN;
                    intent.getIntExtra("music_user_token_error", dVar.a());
                    builderAppendPath.appendQueryParameter("music_user_token_error", String.valueOf(intent.getIntExtra("music_user_token_error", dVar.a())));
                }
            }
            Uri uriBuild = builderAppendPath.build();
            kotlin.jvm.internal.l.f(uriBuild, "build(...)");
            d(activityC2871t, str, uriBuild);
        }
        b(i10, intent);
        if (aVar == null || aVar.f45563c) {
            return;
        }
        activityC2871t.moveTaskToBack(true);
    }

    public static void d(ActivityC2871t activityC2871t, String str, Uri uri) {
        if (str == null || str.length() == 0) {
            return;
        }
        Objects.toString(uri);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.setPackage(str);
        intent.setFlags(268435456);
        try {
            activityC2871t.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
        } catch (SecurityException e10) {
            Objects.toString(uri);
            FirebaseCrashlytics.getInstance().recordException(new Throwable("SecurityException! musicSDK return uri: " + uri + ", storefront: " + D1.v.e().k(), e10));
        }
    }

    public static final void e(ActivityC2871t activityC2871t, Bundle bundle, String str) {
        if (activityC2871t instanceof MainActivity) {
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putString("sdk_auth_result_key", str);
            M9.p.d(activityC2871t, R.id.sdk_landing_fragment, bundle2, 4);
            return;
        }
        A a10 = f45557a;
        if (str == null) {
            a10.getClass();
            b(0, null);
            return;
        }
        a10.getClass();
        androidx.fragment.app.H hM = activityC2871t.M();
        Bundle bundle3 = new Bundle();
        bundle3.putInt("sdk_auth_result_code", 0);
        bundle3.putParcelable("sdk_auth_result_data", null);
        Unit unit = Unit.f62964a;
        hM.g0(str, bundle3);
    }

    public static void f(String str, String str2, String str3, ActivityC2871t activityC2871t) {
        Bundle bundle = new Bundle();
        bundle.putString("url", "https://finance-app.itunes.apple.com/sdkSubscribe");
        bundle.putString("developer_token", str);
        bundle.putString("sdk_app_package", str3);
        bundle.putString("sdk_app_name", str2);
        e(activityC2871t, bundle, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(p150gi.c cVar) {
        B b10;
        if (cVar instanceof B) {
            b10 = (B) cVar;
            int i10 = b10.f45568c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                b10.f45568c = i10 - Integer.MIN_VALUE;
            } else {
                b10 = new B(this, cVar);
            }
        } else {
            b10 = new B(this, cVar);
        }
        Object objD = b10.f45566a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = b10.f45568c;
        try {
            if (i11 == 0) {
                p020ai.r.b(objD);
                C1722s c1722s = new C1722s();
                f45559c = c1722s;
                C c10 = new C(c1722s, null);
                b10.f45568c = 1;
                objD = S0.d(300000L, c10, b10);
                if (objD == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(objD);
            }
            D d10 = (D) objD;
            f45558b = null;
            f45559c = null;
            f45560d = false;
            return d10;
        } catch (Throwable th2) {
            f45558b = null;
            f45559c = null;
            f45560d = false;
            throw th2;
        }
    }
}
