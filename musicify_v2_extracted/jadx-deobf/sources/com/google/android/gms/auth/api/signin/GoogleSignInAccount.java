package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.HashSet;
import ne.C20856m;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p531Zd.C8275c;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractC21206a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C8275c();

    /* JADX INFO: renamed from: a */
    public final String f54126a;

    /* JADX INFO: renamed from: b */
    public final String f54127b;

    /* JADX INFO: renamed from: c */
    public final String f54128c;

    /* JADX INFO: renamed from: d */
    public final String f54129d;

    /* JADX INFO: renamed from: e */
    public final Uri f54130e;

    /* JADX INFO: renamed from: f */
    public String f54131f;

    /* JADX INFO: renamed from: g */
    public final long f54132g;

    /* JADX INFO: renamed from: h */
    public final String f54133h;

    /* JADX INFO: renamed from: j */
    public final ArrayList f54134j;

    /* JADX INFO: renamed from: k */
    public final String f54135k;

    /* JADX INFO: renamed from: l */
    public final String f54136l;

    /* JADX INFO: renamed from: x */
    public final HashSet f54137x = new HashSet();

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, ArrayList arrayList, String str7, String str8) {
        this.f54126a = str;
        this.f54127b = str2;
        this.f54128c = str3;
        this.f54129d = str4;
        this.f54130e = uri;
        this.f54131f = str5;
        this.f54132g = j10;
        this.f54133h = str6;
        this.f54134j = arrayList;
        this.f54135k = str7;
        this.f54136l = str8;
    }

    /* JADX INFO: renamed from: b0 */
    public static GoogleSignInAccount m20327b0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j10 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(1, jSONArray.getString(i10)));
        }
        String strOptString2 = jSONObject.optString("id");
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has(PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME) ? jSONObject.optString(PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME) : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        C20856m.m27424e(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j10, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f54131f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    /* JADX INFO: renamed from: a0 */
    public final HashSet m20328a0() {
        HashSet hashSet = new HashSet(this.f54134j);
        hashSet.addAll(this.f54137x);
        return hashSet;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f54133h.equals(this.f54133h) && googleSignInAccount.m20328a0().equals(m20328a0());
    }

    public final int hashCode() {
        return ((this.f54133h.hashCode() + 527) * 31) + m20328a0().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21491s(parcel, 2, this.f54126a);
        C17167h0.m21491s(parcel, 3, this.f54127b);
        C17167h0.m21491s(parcel, 4, this.f54128c);
        C17167h0.m21491s(parcel, 5, this.f54129d);
        C17167h0.m21490r(parcel, 6, this.f54130e, i10);
        C17167h0.m21491s(parcel, 7, this.f54131f);
        C17167h0.m21495w(parcel, 8, 8);
        parcel.writeLong(this.f54132g);
        C17167h0.m21491s(parcel, 9, this.f54133h);
        C17167h0.m21494v(parcel, 10, this.f54134j);
        C17167h0.m21491s(parcel, 11, this.f54135k);
        C17167h0.m21491s(parcel, 12, this.f54136l);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
