package com.google.android.gms.auth.api.signin;

import Zd.c;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p283ne.C5538m;
import p304oe.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class GoogleSignInAccount extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f52697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f52698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f52700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f52701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f52702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f52703h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f52704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f52705k;
    public final String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final HashSet f52706x = new HashSet();

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, ArrayList arrayList, String str7, String str8) {
        this.f52696a = str;
        this.f52697b = str2;
        this.f52698c = str3;
        this.f52699d = str4;
        this.f52700e = uri;
        this.f52701f = str5;
        this.f52702g = j10;
        this.f52703h = str6;
        this.f52704j = arrayList;
        this.f52705k = str7;
        this.l = str8;
    }

    public static GoogleSignInAccount b0(String str) throws JSONException {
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
        C5538m.e(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(strOptString2, strOptString3, strOptString4, strOptString5, uri, null, j10, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f52701f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final HashSet a0() {
        HashSet hashSet = new HashSet(this.f52704j);
        hashSet.addAll(this.f52706x);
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
        return googleSignInAccount.f52703h.equals(this.f52703h) && googleSignInAccount.a0().equals(a0());
    }

    public final int hashCode() {
        return ((this.f52703h.hashCode() + 527) * 31) + a0().hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.s(parcel, 2, this.f52696a);
        C4609h0.s(parcel, 3, this.f52697b);
        C4609h0.s(parcel, 4, this.f52698c);
        C4609h0.s(parcel, 5, this.f52699d);
        C4609h0.r(parcel, 6, this.f52700e, i10);
        C4609h0.s(parcel, 7, this.f52701f);
        C4609h0.w(parcel, 8, 8);
        parcel.writeLong(this.f52702g);
        C4609h0.s(parcel, 9, this.f52703h);
        C4609h0.v(parcel, 10, this.f52704j);
        C4609h0.s(parcel, 11, this.f52705k);
        C4609h0.s(parcel, 12, this.l);
        C4609h0.y(parcel, iX);
    }
}
