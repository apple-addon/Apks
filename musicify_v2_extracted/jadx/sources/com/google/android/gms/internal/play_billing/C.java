package com.google.android.gms.internal.play_billing;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Set;
import org.json.JSONException;
import p377s6.C6267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f53942a = Runtime.getRuntime().availableProcessors();

    public static int a(String str, Bundle bundle) {
        if (bundle == null) {
            Log.isLoggable(str, 5);
            return 6;
        }
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            g(str, "getResponseCodeFromBundle() got null response code, assuming OK");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        "Unexpected type for bundle response code: ".concat(obj.getClass().getName());
        Log.isLoggable(str, 5);
        return 6;
    }

    public static void b(Bundle bundle, String str, long j10) {
        bundle.putString("playBillingLibraryVersion", "9.1.0");
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putLong("billingClientSessionId", j10);
    }

    public static Bundle c(com.android.billingclient.api.d dVar, A2 a10) {
        Bundle bundle = new Bundle();
        bundle.putInt("RESPONSE_CODE", dVar.f37672a);
        bundle.putString("DEBUG_MESSAGE", dVar.f37674c);
        bundle.putInt("LOG_REASON", a10.a());
        return bundle;
    }

    public static Bundle d(String str, ArrayList arrayList, N5.b0 b0Var, long j10) {
        Bundle bundle = new Bundle();
        b(bundle, str, j10);
        bundle.putBoolean("enablePendingPurchases", true);
        bundle.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
        A a10 = D.f53943b;
        Object[] objArr = {"subs", "inapp"};
        for (int i10 = 0; i10 < 2; i10++) {
            if (objArr[i10] == null) {
                throw new NullPointerException(F9.c.a(i10, "at index "));
            }
        }
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_MULTIPLE_OFFERS", new ArrayList<>(D.u(2, objArr)));
        Object[] objArr2 = {"inapp"};
        for (int i11 = 0; i11 < 1; i11++) {
            if (objArr2[i11] == null) {
                throw new NullPointerException(F9.c.a(i11, "at index "));
            }
        }
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_PREORDER_OFFERS", new ArrayList<>(D.u(1, objArr2)));
        Object[] objArr3 = {"inapp"};
        for (int i12 = 0; i12 < 1; i12++) {
            if (objArr3[i12] == null) {
                throw new NullPointerException(F9.c.a(i12, "at index "));
            }
        }
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_RENT_OFFERS", new ArrayList<>(D.u(1, objArr3)));
        bundle.putBoolean("SHOULD_RETURN_UNFETCHED_PRODUCTS", true);
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList<String> arrayList4 = new ArrayList<>();
        int size = arrayList.size();
        boolean z10 = false;
        boolean z11 = false;
        for (int i13 = 0; i13 < size; i13++) {
            com.android.billingclient.api.f.b bVar = (com.android.billingclient.api.f.b) arrayList.get(i13);
            arrayList2.add(null);
            z10 |= !TextUtils.isEmpty(null);
            bVar.getClass();
            arrayList4.add(null);
            z11 |= !TextUtils.isEmpty(null);
            if (bVar.f37711b.equals("first_party")) {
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

    public static com.android.billingclient.api.d e(String str, Intent intent) {
        if (intent != null) {
            com.android.billingclient.api.d.a aVarA = com.android.billingclient.api.d.a();
            aVarA.f37675a = a(str, intent.getExtras());
            aVarA.f37677c = f(str, intent.getExtras());
            return aVarA.a();
        }
        Log.isLoggable("BillingHelper", 5);
        com.android.billingclient.api.d.a aVarA2 = com.android.billingclient.api.d.a();
        aVarA2.f37675a = 6;
        aVarA2.f37677c = "An internal error occurred.";
        return aVarA2.a();
    }

    public static String f(String str, Bundle bundle) {
        if (bundle == null) {
            Log.isLoggable(str, 5);
            return "";
        }
        Object obj = bundle.get("DEBUG_MESSAGE");
        if (obj == null) {
            g(str, "getDebugMessageFromBundle() got null response code, assuming OK");
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        "Unexpected type for debug message: ".concat(obj.getClass().getName());
        Log.isLoggable(str, 5);
        return "";
    }

    public static void g(String str, String str2) {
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

    public static void h(String str) {
        try {
            Log.isLoggable(str, 5);
        } catch (Throwable unused) {
        }
    }

    public static C6267k i(String str, String str2, Set set) {
        C6267k c6267k = null;
        if (str == null || str2 == null) {
            g("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            C6267k c6267k2 = new C6267k(str, str2);
            try {
                set.isEmpty();
                return c6267k2;
            } catch (JSONException e10) {
                e = e10;
                c6267k = c6267k2;
                "Got JSONException while parsing purchase data: ".concat(e.toString());
                Log.isLoggable("BillingHelper", 5);
                return c6267k;
            }
        } catch (JSONException e11) {
            e = e11;
        }
    }
}
