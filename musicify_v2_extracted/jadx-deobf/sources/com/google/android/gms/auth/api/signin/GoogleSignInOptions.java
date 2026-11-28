package com.google.android.gms.auth.api.signin;

import ae.C8491a;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import ke.C19920a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p531Zd.C8276d;
import p531Zd.C8277e;
import p799oe.AbstractC21206a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class GoogleSignInOptions extends AbstractC21206a implements C19920a.d, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: H */
    public static final Scope f54138H;

    /* JADX INFO: renamed from: L */
    public static final C8276d f54139L;

    /* JADX INFO: renamed from: l */
    public static final GoogleSignInOptions f54140l;

    /* JADX INFO: renamed from: x */
    public static final Scope f54141x;

    /* JADX INFO: renamed from: y */
    public static final Scope f54142y;

    /* JADX INFO: renamed from: a */
    public final int f54143a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f54144b;

    /* JADX INFO: renamed from: c */
    public final Account f54145c;

    /* JADX INFO: renamed from: d */
    public final boolean f54146d;

    /* JADX INFO: renamed from: e */
    public final boolean f54147e;

    /* JADX INFO: renamed from: f */
    public final boolean f54148f;

    /* JADX INFO: renamed from: g */
    public final String f54149g;

    /* JADX INFO: renamed from: h */
    public final String f54150h;

    /* JADX INFO: renamed from: j */
    public final ArrayList f54151j;

    /* JADX INFO: renamed from: k */
    public final String f54152k;

    /* JADX INFO: renamed from: com.google.android.gms.auth.api.signin.GoogleSignInOptions$a */
    /* JADX INFO: compiled from: MusicApp */
    @Deprecated
    public static final class C16478a {

        /* JADX INFO: renamed from: a */
        public HashSet f54153a;

        /* JADX INFO: renamed from: b */
        public boolean f54154b;

        /* JADX INFO: renamed from: c */
        public boolean f54155c;

        /* JADX INFO: renamed from: d */
        public boolean f54156d;

        /* JADX INFO: renamed from: e */
        public String f54157e;

        /* JADX INFO: renamed from: f */
        public Account f54158f;

        /* JADX INFO: renamed from: g */
        public String f54159g;

        /* JADX INFO: renamed from: h */
        public HashMap f54160h;

        /* JADX INFO: renamed from: i */
        public String f54161i;
    }

    static {
        Scope scope = new Scope(1, "profile");
        new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        f54141x = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        f54142y = scope3;
        f54138H = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(f54138H)) {
            Scope scope4 = f54142y;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        f54140l = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, map, null);
        HashSet hashSet2 = new HashSet();
        HashMap map2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(f54138H)) {
            Scope scope5 = f54142y;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, map2, null);
        CREATOR = new C8277e();
        f54139L = new C8276d();
    }

    public GoogleSignInOptions(int i10, ArrayList arrayList, Account account, boolean z10, boolean z11, boolean z12, String str, String str2, HashMap map, String str3) {
        this.f54143a = i10;
        this.f54144b = arrayList;
        this.f54145c = account;
        this.f54146d = z10;
        this.f54147e = z11;
        this.f54148f = z12;
        this.f54149g = str;
        this.f54150h = str2;
        this.f54151j = new ArrayList(map.values());
        this.f54152k = str3;
    }

    /* JADX INFO: renamed from: a0 */
    public static GoogleSignInOptions m20329a0(String str) throws JSONException {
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

    /* JADX INFO: renamed from: b0 */
    public static HashMap m20330b0(ArrayList arrayList) {
        HashMap map = new HashMap();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C8491a c8491a = (C8491a) it.next();
                map.put(Integer.valueOf(c8491a.f29468b), c8491a);
            }
        }
        return map;
    }

    public final boolean equals(Object obj) {
        String str = this.f54149g;
        if (obj == null) {
            return false;
        }
        try {
            GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
            ArrayList arrayList = googleSignInOptions.f54144b;
            String str2 = googleSignInOptions.f54149g;
            Account account = googleSignInOptions.f54145c;
            if (this.f54151j.isEmpty() && googleSignInOptions.f54151j.isEmpty()) {
                ArrayList arrayList2 = this.f54144b;
                if (arrayList2.size() == new ArrayList(arrayList).size() && arrayList2.containsAll(new ArrayList(arrayList))) {
                    Account account2 = this.f54145c;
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
                    return this.f54148f == googleSignInOptions.f54148f && this.f54146d == googleSignInOptions.f54146d && this.f54147e == googleSignInOptions.f54147e && TextUtils.equals(this.f54152k, googleSignInOptions.f54152k);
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
        ArrayList arrayList2 = this.f54144b;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(((Scope) arrayList2.get(i10)).f54255b);
        }
        Collections.sort(arrayList);
        int iHashCode = arrayList.hashCode() + (1 * 31);
        Account account = this.f54145c;
        int iHashCode2 = (iHashCode * 31) + (account == null ? 0 : account.hashCode());
        String str = this.f54149g;
        int iHashCode3 = (((((((iHashCode2 * 31) + (str == null ? 0 : str.hashCode())) * 31) + (this.f54148f ? 1 : 0)) * 31) + (this.f54146d ? 1 : 0)) * 31) + (this.f54147e ? 1 : 0);
        String str2 = this.f54152k;
        return (iHashCode3 * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21495w(parcel, 1, 4);
        parcel.writeInt(this.f54143a);
        C17167h0.m21494v(parcel, 2, new ArrayList(this.f54144b));
        C17167h0.m21490r(parcel, 3, this.f54145c, i10);
        C17167h0.m21495w(parcel, 4, 4);
        parcel.writeInt(this.f54146d ? 1 : 0);
        C17167h0.m21495w(parcel, 5, 4);
        parcel.writeInt(this.f54147e ? 1 : 0);
        C17167h0.m21495w(parcel, 6, 4);
        parcel.writeInt(this.f54148f ? 1 : 0);
        C17167h0.m21491s(parcel, 7, this.f54149g);
        C17167h0.m21491s(parcel, 8, this.f54150h);
        C17167h0.m21494v(parcel, 9, this.f54151j);
        C17167h0.m21491s(parcel, 10, this.f54152k);
        C17167h0.m21497y(parcel, iM21496x);
    }
}
