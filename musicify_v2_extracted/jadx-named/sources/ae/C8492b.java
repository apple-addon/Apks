package ae;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import ne.C20856m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p118F9.C1365k;
import p531Zd.C8274b;

/* JADX INFO: renamed from: ae.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8492b {

    /* JADX INFO: renamed from: c */
    public static final ReentrantLock f29470c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public static C8492b f29471d;

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f29472a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f29473b;

    public C8492b(Context context) {
        this.f29473b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* JADX INFO: renamed from: a */
    public static C8492b m11010a(Context context) {
        C20856m.m27427h(context);
        ReentrantLock reentrantLock = f29470c;
        reentrantLock.lock();
        try {
            if (f29471d == null) {
                f29471d = new C8492b(context.getApplicationContext());
            }
            return f29471d;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: f */
    public static final String m11011f(String str, String str2) {
        return C1365k.m2299c(new StringBuilder(str.length() + 1 + String.valueOf(str2).length()), str, ":", str2);
    }

    /* JADX INFO: renamed from: b */
    public final GoogleSignInAccount m11012b() {
        String strM11015e;
        String strM11015e2 = m11015e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strM11015e2) || (strM11015e = m11015e(m11011f("googleSignInAccount", strM11015e2))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.m20327b0(strM11015e);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11013c(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        C20856m.m27427h(googleSignInAccount);
        C20856m.m27427h(googleSignInOptions);
        String str = googleSignInAccount.f54133h;
        m11014d("defaultGoogleSignInAccount", str);
        String strM11011f = m11011f("googleSignInAccount", str);
        JSONObject jSONObject = new JSONObject();
        try {
            String str2 = googleSignInAccount.f54126a;
            if (str2 != null) {
                jSONObject.put("id", str2);
            }
            String str3 = googleSignInAccount.f54127b;
            if (str3 != null) {
                jSONObject.put("tokenId", str3);
            }
            String str4 = googleSignInAccount.f54128c;
            if (str4 != null) {
                jSONObject.put("email", str4);
            }
            String str5 = googleSignInAccount.f54129d;
            if (str5 != null) {
                jSONObject.put(PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, str5);
            }
            String str6 = googleSignInAccount.f54135k;
            if (str6 != null) {
                jSONObject.put("givenName", str6);
            }
            String str7 = googleSignInAccount.f54136l;
            if (str7 != null) {
                jSONObject.put("familyName", str7);
            }
            Uri uri = googleSignInAccount.f54130e;
            if (uri != null) {
                jSONObject.put("photoUrl", uri.toString());
            }
            String str8 = googleSignInAccount.f54131f;
            if (str8 != null) {
                jSONObject.put("serverAuthCode", str8);
            }
            jSONObject.put("expirationTime", googleSignInAccount.f54132g);
            jSONObject.put("obfuscatedIdentifier", str);
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = googleSignInAccount.f54134j;
            Scope[] scopeArr = (Scope[]) arrayList.toArray(new Scope[arrayList.size()]);
            Arrays.sort(scopeArr, C8274b.f28735a);
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.f54255b);
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            m11014d(strM11011f, jSONObject.toString());
            String strM11011f2 = m11011f("googleSignInOptions", str);
            String str9 = googleSignInOptions.f54150h;
            String str10 = googleSignInOptions.f54149g;
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList arrayList2 = googleSignInOptions.f54144b;
                Collections.sort(arrayList2, GoogleSignInOptions.f54139L);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(((Scope) it.next()).f54255b);
                }
                jSONObject2.put("scopes", jSONArray2);
                Account account = googleSignInOptions.f54145c;
                if (account != null) {
                    jSONObject2.put("accountName", account.name);
                }
                jSONObject2.put("idTokenRequested", googleSignInOptions.f54146d);
                jSONObject2.put("forceCodeForRefreshToken", googleSignInOptions.f54148f);
                jSONObject2.put("serverAuthRequested", googleSignInOptions.f54147e);
                if (!TextUtils.isEmpty(str10)) {
                    jSONObject2.put("serverClientId", str10);
                }
                if (!TextUtils.isEmpty(str9)) {
                    jSONObject2.put("hostedDomain", str9);
                }
                m11014d(strM11011f2, jSONObject2.toString());
            } catch (JSONException e10) {
                throw new RuntimeException(e10);
            }
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11014d(String str, String str2) {
        ReentrantLock reentrantLock = this.f29472a;
        reentrantLock.lock();
        try {
            this.f29473b.edit().putString(str, str2).apply();
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m11015e(String str) {
        ReentrantLock reentrantLock = this.f29472a;
        reentrantLock.lock();
        try {
            return this.f29473b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
