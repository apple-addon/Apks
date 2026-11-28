package com.google.android.gms.auth.api.signin;

import Zd.d;
import Zd.e;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class GoogleSignInOptions extends p304oe.a implements ke.a.d, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Scope f52707H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final d f52708L;
    public static final GoogleSignInOptions l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Scope f52709x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Scope f52710y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f52712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Account f52713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f52714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f52715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f52716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f52718h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f52719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f52720k;

    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HashSet f52721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f52722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f52723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f52724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f52725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Account f52726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f52727g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public HashMap f52728h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f52729i;
    }

    static {
        Scope scope = new Scope(1, "profile");
        new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        f52709x = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        f52710y = scope3;
        f52707H = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(f52707H)) {
            Scope scope4 = f52710y;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        l = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, map, null);
        HashSet hashSet2 = new HashSet();
        HashMap map2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(f52707H)) {
            Scope scope5 = f52710y;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, map2, null);
        CREATOR = new e();
        f52708L = new d();
    }

    public GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, HashMap map, String str3) {
        this.f52711a = i10;
        this.f52712b = arrayList;
        this.f52713c = account;
        this.f52714d = z10;
        this.f52715e = z11;
        this.f52716f = z12;
        this.f52717g = str;
        this.f52718h = str2;
        this.f52719j = new ArrayList(map.values());
        this.f52720k = str3;
    }

    public static GoogleSignInOptions a0(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(1, jSONArray.getString(i10)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), null);
    }

    public static HashMap b0(ArrayList arrayList) {
        HashMap map = new HashMap();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                p016ae.a aVar = (p016ae.a) it.next();
                map.put(Integer.valueOf(aVar.f29054b), aVar);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        String str = this.f52717g;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            ArrayList arrayList = googleSignInOptions.f52712b;
            String str2 = googleSignInOptions.f52717g;
            Account account = googleSignInOptions.f52713c;
            if (this.f52719j.isEmpty() && googleSignInOptions.f52719j.isEmpty()) {
                ArrayList arrayList2 = this.f52712b;
                if (arrayList2.size() == new ArrayList(arrayList).size() && arrayList2.containsAll(new ArrayList(arrayList))) {
                    Account account2 = this.f52713c;
                    if (account2 == null) {
                        if (account != null) {
                            return false;
                        }
                    } else if (!account2.equals(account)) {
                        return false;
                    }
                    if (TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            return false;
                        }
                    } else if (!str.equals(str2)) {
                        return false;
                    }
                    return this.f52716f == googleSignInOptions.f52716f && this.f52714d == googleSignInOptions.f52714d && this.f52715e == googleSignInOptions.f52715e && TextUtils.equals(this.f52720k, googleSignInOptions.f52720k);
                }
                return false;
            }
            return false;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f52712b;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((Scope) arrayList2.get(i10)).f52821b);
        }
        Collections.sort(arrayList);
        int iHashCode = arrayList.hashCode() + (1 * 31);
        Account account = this.f52713c;
        int iHashCode2 = (iHashCode * 31) + (account == null ? 0 : account.hashCode());
        String str = this.f52717g;
        int iHashCode3 = (((((((iHashCode2 * 31) + (str == null ? 0 : str.hashCode())) * 31) + (this.f52716f ? 1 : 0)) * 31) + (this.f52714d ? 1 : 0)) * 31) + (this.f52715e ? 1 : 0);
        String str2 = this.f52720k;
        return (iHashCode3 * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iX = C4609h0.x(parcel, 20293);
        C4609h0.w(parcel, 1, 4);
        parcel.writeInt(this.f52711a);
        C4609h0.v(parcel, 2, new ArrayList(this.f52712b));
        C4609h0.r(parcel, 3, this.f52713c, i10);
        C4609h0.w(parcel, 4, 4);
        parcel.writeInt(this.f52714d ? 1 : 0);
        C4609h0.w(parcel, 5, 4);
        parcel.writeInt(this.f52715e ? 1 : 0);
        C4609h0.w(parcel, 6, 4);
        parcel.writeInt(this.f52716f ? 1 : 0);
        C4609h0.s(parcel, 7, this.f52717g);
        C4609h0.s(parcel, 8, this.f52718h);
        C4609h0.v(parcel, 9, this.f52719j);
        C4609h0.s(parcel, 10, this.f52720k);
        C4609h0.y(parcel, iX);
    }
}
