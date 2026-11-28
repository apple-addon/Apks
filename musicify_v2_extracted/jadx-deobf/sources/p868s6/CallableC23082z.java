package p868s6;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.C10474b;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10481i;
import com.google.android.gms.internal.play_billing.AbstractC17311D;
import com.google.android.gms.internal.play_billing.C17299A;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17335J;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import com.google.android.gms.internal.play_billing.InterfaceC17427f;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONException;
import p149Gj.C1710a;
import p279N5.C3909w;

/* JADX INFO: renamed from: s6.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC23082z implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC23069m f77049a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f77050b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10474b f77051c;

    public CallableC23082z(C10474b c10474b, InterfaceC23069m interfaceC23069m, String str) {
        this.f77049a = interfaceC23069m;
        this.f77050b = str;
        Objects.requireNonNull(c10474b);
        this.f77051c = c10474b;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0204 */
    /* JADX WARN: Code duplicated, block: B:100:0x021d  */
    /* JADX WARN: Code duplicated, block: B:101:0x0227  */
    /* JADX WARN: Code duplicated, block: B:114:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x014a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f4 A[LOOP:0: B:111:0x007a->B:85:0x01f4, LOOP_END] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws Exception {
        Exception exc;
        C3909w c3909wM15028s;
        ArrayList arrayList;
        InterfaceC17427f interfaceC17427f;
        int i10;
        Bundle bundleMo22044w1;
        C10476d c10476dM15038a;
        EnumC17302A2 enumC17302A2;
        ArrayList<String> stringArrayList;
        ArrayList<String> stringArrayList2;
        ArrayList<String> stringArrayList3;
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        C23067k c23067k;
        int i13;
        boolean z12 = true;
        C10474b c10474b = this.f77051c;
        Exception exc2 = null;
        int i14 = 9;
        if (!c10474b.m15018I(C1710a.f5558c)) {
            EnumC17302A2 enumC17302A3 = EnumC17302A2.SERVICE_CONNECTION_NOT_READY;
            C10476d c10476d = C10481i.f38328j;
            c10474b.m15030u(9, c10476d, enumC17302A3);
            InterfaceC23069m interfaceC23069m = this.f77049a;
            C17299A c17299a = AbstractC17311D.f55388b;
            interfaceC23069m.onQueryPurchasesResponse(c10476d, C17335J.f55411e);
            return null;
        }
        String str = this.f77050b;
        int i15 = 5;
        if (TextUtils.isEmpty(str)) {
            int i16 = C17307C.f55387a;
            Log.isLoggable("BillingClient", 5);
            EnumC17302A2 enumC17302A4 = EnumC17302A2.EMPTY_PRODUCT_TYPE;
            C10476d c10476d2 = C10481i.f38323e;
            c10474b.m15030u(9, c10476d2, enumC17302A4);
            InterfaceC23069m interfaceC23069m2 = this.f77049a;
            C17299A c17299a2 = AbstractC17311D.f55388b;
            interfaceC23069m2.onQueryPurchasesResponse(c10476d2, C17335J.f55411e);
            return null;
        }
        C17307C.m21794g("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList2 = new ArrayList();
        boolean z13 = c10474b.f38237p;
        c10474b.f38217D.getClass();
        c10474b.f38217D.getClass();
        long jLongValue = c10474b.f38220G.longValue();
        Bundle bundle = new Bundle();
        C17307C.m21789b(bundle, c10474b.f38225d, jLongValue);
        if (z13) {
            bundle.putBoolean("enablePendingPurchases", true);
        }
        String string = null;
        while (true) {
            try {
                synchronized (c10474b.f38222a) {
                    try {
                        interfaceC17427f = c10474b.f38230i;
                    } catch (Throwable th2) {
                        th = th2;
                        exc = exc2;
                        while (true) {
                            try {
                                throw th;
                            } catch (DeadObjectException e10) {
                                e = e10;
                                c3909wM15028s = c10474b.m15028s(C10481i.f38328j, EnumC17302A2.GET_PURCHASE_SERVICE_CALL_EXCEPTION, e);
                                arrayList = (ArrayList) c3909wM15028s.f13287a;
                                if (arrayList != null) {
                                    this.f77049a.onQueryPurchasesResponse((C10476d) c3909wM15028s.f13288b, arrayList);
                                } else {
                                    InterfaceC23069m interfaceC23069m3 = this.f77049a;
                                    C10476d c10476d3 = (C10476d) c3909wM15028s.f13288b;
                                    C17299A c17299a3 = AbstractC17311D.f55388b;
                                    interfaceC23069m3.onQueryPurchasesResponse(c10476d3, C17335J.f55411e);
                                }
                                return exc;
                            } catch (Exception e11) {
                                e = e11;
                                c3909wM15028s = c10474b.m15028s(C10481i.f38326h, EnumC17302A2.GET_PURCHASE_SERVICE_CALL_EXCEPTION, e);
                                arrayList = (ArrayList) c3909wM15028s.f13287a;
                                if (arrayList != null) {
                                    this.f77049a.onQueryPurchasesResponse((C10476d) c3909wM15028s.f13288b, arrayList);
                                } else {
                                    InterfaceC23069m interfaceC23069m4 = this.f77049a;
                                    C10476d c10476d4 = (C10476d) c3909wM15028s.f13288b;
                                    C17299A c17299a4 = AbstractC17311D.f55388b;
                                    interfaceC23069m4.onQueryPurchasesResponse(c10476d4, C17335J.f55411e);
                                }
                                return exc;
                            }
                        }
                    }
                }
                if (interfaceC17427f == null) {
                    c3909wM15028s = c10474b.m15028s(C10481i.f38328j, EnumC17302A2.SERVICE_RESET_TO_NULL, exc2);
                } else {
                    if (c10474b.f38237p) {
                        if (c10474b.f38215B) {
                            i10 = 26;
                        } else if (c10474b.f38214A) {
                            i10 = 24;
                        } else {
                            i10 = c10474b.f38244w ? 19 : i14;
                        }
                        bundleMo22044w1 = interfaceC17427f.mo22044w1(i10, c10474b.f38228g.getPackageName(), str, string, bundle);
                    } else {
                        bundleMo22044w1 = interfaceC17427f.mo22042e2(c10474b.f38228g.getPackageName(), str, string);
                    }
                    C10476d c10476d5 = C10481i.f38326h;
                    if (bundleMo22044w1 == null) {
                        Log.isLoggable("BillingClient", i15);
                        enumC17302A2 = EnumC17302A2.NULL_OWNED_ITEMS_LIST;
                    } else {
                        int iM21788a = C17307C.m21788a("BillingClient", bundleMo22044w1);
                        String strM21793f = C17307C.m21793f("BillingClient", bundleMo22044w1);
                        C10476d.a aVarM15037a = C10476d.m15037a();
                        aVarM15037a.f38266a = iM21788a;
                        aVarM15037a.f38268c = strM21793f;
                        c10476dM15038a = aVarM15037a.m15038a();
                        if (iM21788a != 0) {
                            Log.isLoggable("BillingClient", i15);
                            enumC17302A2 = EnumC17302A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                        } else if (bundleMo22044w1.containsKey("INAPP_PURCHASE_ITEM_LIST") && bundleMo22044w1.containsKey("INAPP_PURCHASE_DATA_LIST") && bundleMo22044w1.containsKey("INAPP_DATA_SIGNATURE_LIST")) {
                            ArrayList<String> stringArrayList4 = bundleMo22044w1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                            ArrayList<String> stringArrayList5 = bundleMo22044w1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            ArrayList<String> stringArrayList6 = bundleMo22044w1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                            if (stringArrayList4 == null) {
                                Log.isLoggable("BillingClient", i15);
                                enumC17302A2 = EnumC17302A2.NULL_SKUS_LIST;
                            } else if (stringArrayList5 == null) {
                                Log.isLoggable("BillingClient", i15);
                                enumC17302A2 = EnumC17302A2.NULL_PURCHASES_LIST;
                            } else if (stringArrayList6 == null) {
                                Log.isLoggable("BillingClient", i15);
                                enumC17302A2 = EnumC17302A2.NULL_SIGNATURES_LIST;
                            } else {
                                c10476dM15038a = C10481i.f38327i;
                                enumC17302A2 = EnumC17302A2.REASON_UNSPECIFIED;
                            }
                        } else {
                            Log.isLoggable("BillingClient", i15);
                            enumC17302A2 = EnumC17302A2.MISSING_REQUIRED_PURCHASE_KEY;
                        }
                        if (c10476dM15038a != C10481i.f38327i) {
                            c3909wM15028s = c10474b.m15028s(c10476dM15038a, enumC17302A2, exc2);
                        } else {
                            stringArrayList = bundleMo22044w1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                            stringArrayList2 = bundleMo22044w1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            stringArrayList3 = bundleMo22044w1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                            i11 = 0;
                            z10 = z12;
                            z11 = false;
                            while (i11 < stringArrayList2.size()) {
                                String str2 = stringArrayList2.get(i11);
                                exc = exc2;
                                String str3 = stringArrayList3.get(i11);
                                ArrayList<String> arrayList3 = stringArrayList;
                                C17307C.m21794g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i11))));
                                try {
                                    c23067k = new C23067k(str2, str3);
                                    c10474b.f38218E.isEmpty();
                                    if (TextUtils.isEmpty(c23067k.m29391a())) {
                                        i13 = 5;
                                        Log.isLoggable("BillingClient", 5);
                                        z11 = z10;
                                    } else {
                                        i13 = 5;
                                    }
                                    arrayList2.add(c23067k);
                                    i11++;
                                    i15 = i13;
                                    exc2 = exc;
                                    stringArrayList = arrayList3;
                                } catch (JSONException e12) {
                                    c3909wM15028s = c10474b.m15028s(C10481i.f38326h, EnumC17302A2.ERROR_DECODING_PURCHASE_DATA, e12);
                                }
                            }
                            exc = exc2;
                            i12 = i15;
                            if (z11) {
                                i14 = 9;
                                c10474b.m15030u(9, c10476d5, EnumC17302A2.EMPTY_PURCHASE_TOKEN);
                            } else {
                                i14 = 9;
                            }
                            string = bundleMo22044w1.getString("INAPP_CONTINUATION_TOKEN");
                            C17307C.m21794g("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                            if (TextUtils.isEmpty(string)) {
                                c3909wM15028s = new C3909w(C10481i.f38327i, arrayList2);
                                break;
                            }
                            i15 = i12;
                            z12 = z10;
                            exc2 = exc;
                        }
                    }
                    c10476dM15038a = c10476d5;
                    if (c10476dM15038a != C10481i.f38327i) {
                        c3909wM15028s = c10474b.m15028s(c10476dM15038a, enumC17302A2, exc2);
                    } else {
                        stringArrayList = bundleMo22044w1.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                        stringArrayList2 = bundleMo22044w1.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                        stringArrayList3 = bundleMo22044w1.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                        i11 = 0;
                        z10 = z12;
                        z11 = false;
                        while (i11 < stringArrayList2.size()) {
                            String str4 = stringArrayList2.get(i11);
                            exc = exc2;
                            String str5 = stringArrayList3.get(i11);
                            ArrayList<String> arrayList4 = stringArrayList;
                            C17307C.m21794g("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i11))));
                            c23067k = new C23067k(str4, str5);
                            c10474b.f38218E.isEmpty();
                            if (TextUtils.isEmpty(c23067k.m29391a())) {
                                i13 = 5;
                                Log.isLoggable("BillingClient", 5);
                                z11 = z10;
                            } else {
                                i13 = 5;
                            }
                            arrayList2.add(c23067k);
                            i11++;
                            i15 = i13;
                            exc2 = exc;
                            stringArrayList = arrayList4;
                        }
                        exc = exc2;
                        i12 = i15;
                        if (z11) {
                            i14 = 9;
                            c10474b.m15030u(9, c10476d5, EnumC17302A2.EMPTY_PURCHASE_TOKEN);
                        } else {
                            i14 = 9;
                        }
                        string = bundleMo22044w1.getString("INAPP_CONTINUATION_TOKEN");
                        C17307C.m21794g("BillingClient", "Continuation token: ".concat(String.valueOf(string)));
                        if (TextUtils.isEmpty(string)) {
                            c3909wM15028s = new C3909w(C10481i.f38327i, arrayList2);
                            break;
                        }
                        i15 = i12;
                        z12 = z10;
                        exc2 = exc;
                    }
                }
                exc = exc2;
                break;
            } catch (DeadObjectException e13) {
                e = e13;
                exc = exc2;
            } catch (Exception e14) {
                e = e14;
                exc = exc2;
            }
        }
        arrayList = (ArrayList) c3909wM15028s.f13287a;
        if (arrayList != null) {
            this.f77049a.onQueryPurchasesResponse((C10476d) c3909wM15028s.f13288b, arrayList);
        } else {
            InterfaceC23069m interfaceC23069m5 = this.f77049a;
            C10476d c10476d6 = (C10476d) c3909wM15028s.f13288b;
            C17299A c17299a5 = AbstractC17311D.f55388b;
            interfaceC23069m5.onQueryPurchasesResponse(c10476d6, C17335J.f55411e);
        }
        return exc;
    }
}
