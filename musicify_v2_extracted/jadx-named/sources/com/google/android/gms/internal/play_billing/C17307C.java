package com.google.android.gms.internal.play_billing;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10478f;
import java.util.ArrayList;
import java.util.Set;
import org.json.JSONException;
import p118F9.C1357c;
import p279N5.C3874b0;
import p868s6.C23067k;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17307C {

    /* JADX INFO: renamed from: a */
    public static final int f55387a = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: a */
    public static int m21788a(String str, Bundle bundle) {
        if (bundle == null) {
            Log.isLoggable(str, 5);
            return 6;
        }
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            m21794g(str, "getResponseCodeFromBundle() got null response code, assuming OK");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        "Unexpected type for bundle response code: ".concat(obj.getClass().getName());
        Log.isLoggable(str, 5);
        return 6;
    }

    /* JADX INFO: renamed from: b */
    public static void m21789b(Bundle bundle, String str, long j10) {
        bundle.putString("playBillingLibraryVersion", "9.1.0");
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putLong("billingClientSessionId", j10);
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m21790c(C10476d c10476d, EnumC17302A2 enumC17302A2) {
        Bundle bundle = new Bundle();
        bundle.putInt("RESPONSE_CODE", c10476d.f38263a);
        bundle.putString("DEBUG_MESSAGE", c10476d.f38265c);
        bundle.putInt("LOG_REASON", enumC17302A2.mo21775a());
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public static Bundle m21791d(String str, ArrayList arrayList, C3874b0 c3874b0, long j10) {
        Bundle bundle = new Bundle();
        m21789b(bundle, str, j10);
        bundle.putBoolean("enablePendingPurchases", true);
        bundle.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
        C17299A c17299a = AbstractC17311D.f55388b;
        Object[] objArr = {"subs", "inapp"};
        for (int i10 = 0; i10 < 2; i10++) {
            if (objArr[i10] == null) {
                throw new NullPointerException(C1357c.m2282a(i10, "at index "));
            }
        }
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_MULTIPLE_OFFERS", new ArrayList<>(AbstractC17311D.m21800u(2, objArr)));
        Object[] objArr2 = {"inapp"};
        for (int i11 = 0; i11 < 1; i11++) {
            if (objArr2[i11] == null) {
                throw new NullPointerException(C1357c.m2282a(i11, "at index "));
            }
        }
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_PREORDER_OFFERS", new ArrayList<>(AbstractC17311D.m21800u(1, objArr2)));
        Object[] objArr3 = {"inapp"};
        for (int i12 = 0; i12 < 1; i12++) {
            if (objArr3[i12] == null) {
                throw new NullPointerException(C1357c.m2282a(i12, "at index "));
            }
        }
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_RENT_OFFERS", new ArrayList<>(AbstractC17311D.m21800u(1, objArr3)));
        bundle.putBoolean("SHOULD_RETURN_UNFETCHED_PRODUCTS", true);
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList<String> arrayList4 = new ArrayList<>();
        int size = arrayList.size();
        boolean z10 = false;
        boolean z11 = false;
        for (int i13 = 0; i13 < size; i13++) {
            C10478f.b bVar = (C10478f.b) arrayList.get(i13);
            arrayList2.add(null);
            z10 |= !TextUtils.isEmpty(null);
            bVar.getClass();
            arrayList4.add(null);
            z11 |= !TextUtils.isEmpty(null);
            if (bVar.f38302b.equals("first_party")) {
                throw new NullPointerException("Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
            }
        }
        if (z10) {
            bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList3);
        }
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("accountName", null);
        }
        if (z11) {
            bundle.putStringArrayList("SKU_DYNAMIC_PRODUCT_TOKEN_LIST", arrayList4);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: e */
    public static C10476d m21792e(String str, Intent intent) {
        if (intent != null) {
            C10476d.a aVarM15037a = C10476d.m15037a();
            aVarM15037a.f38266a = m21788a(str, intent.getExtras());
            aVarM15037a.f38268c = m21793f(str, intent.getExtras());
            return aVarM15037a.m15038a();
        }
        Log.isLoggable("BillingHelper", 5);
        C10476d.a aVarM15037a2 = C10476d.m15037a();
        aVarM15037a2.f38266a = 6;
        aVarM15037a2.f38268c = "An internal error occurred.";
        return aVarM15037a2.m15038a();
    }

    /* JADX INFO: renamed from: f */
    public static String m21793f(String str, Bundle bundle) {
        if (bundle == null) {
            Log.isLoggable(str, 5);
            return "";
        }
        Object obj = bundle.get("DEBUG_MESSAGE");
        if (obj == null) {
            m21794g(str, "getDebugMessageFromBundle() got null response code, assuming OK");
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        "Unexpected type for debug message: ".concat(obj.getClass().getName());
        Log.isLoggable(str, 5);
        return "";
    }

    /* JADX INFO: renamed from: g */
    public static void m21794g(String str, String str2) {
        if (!Log.isLoggable(str, 2) || str2.isEmpty()) {
            return;
        }
        int i10 = 40000;
        while (!str2.isEmpty() && i10 > 0) {
            int iMin = Math.min(str2.length(), Math.min(4000, i10));
            str2.substring(0, iMin);
            str2 = str2.substring(iMin);
            i10 -= iMin;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m21795h(String str) {
        try {
            Log.isLoggable(str, 5);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static C23067k m21796i(String str, String str2, Set set) {
        C23067k c23067k = null;
        if (str == null || str2 == null) {
            m21794g("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            C23067k c23067k2 = new C23067k(str, str2);
            try {
                set.isEmpty();
                return c23067k2;
            } catch (JSONException e10) {
                e = e10;
                c23067k = c23067k2;
                "Got JSONException while parsing purchase data: ".concat(e.toString());
                Log.isLoggable("BillingHelper", 5);
                return c23067k;
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }
}
