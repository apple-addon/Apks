package p868s6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.android.billingclient.api.C10476d;
import com.android.billingclient.api.C10481i;
import com.google.android.gms.internal.play_billing.AbstractC17311D;
import com.google.android.gms.internal.play_billing.AbstractC17327H;
import com.google.android.gms.internal.play_billing.C17299A;
import com.google.android.gms.internal.play_billing.C17307C;
import com.google.android.gms.internal.play_billing.C17335J;
import com.google.android.gms.internal.play_billing.C17342K2;
import com.google.android.gms.internal.play_billing.C17346L2;
import com.google.android.gms.internal.play_billing.C17369R2;
import com.google.android.gms.internal.play_billing.C17385V2;
import com.google.android.gms.internal.play_billing.C17503u2;
import com.google.android.gms.internal.play_billing.C17511w2;
import com.google.android.gms.internal.play_billing.C17515x2;
import com.google.android.gms.internal.play_billing.EnumC17302A2;
import com.google.android.gms.internal.play_billing.EnumC17322F2;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: renamed from: s6.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23055Z extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public boolean f76999a;

    /* JADX INFO: renamed from: b */
    public final boolean f77000b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23057a0 f77001c;

    public C23055Z(C23057a0 c23057a0, boolean z10) {
        Objects.requireNonNull(c23057a0);
        this.f77001c = c23057a0;
        this.f77000b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m29388a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f76999a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f77000b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f76999a = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m29389b(Context context) {
        if (this.f76999a) {
            context.unregisterReceiver(this);
            this.f76999a = false;
        } else {
            int i10 = C17307C.f55387a;
            Log.isLoggable("BillingBroadcastManager", 5);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29390c(Bundle bundle, C10476d c10476d, int i10, EnumC17322F2 enumC17322F2, long j10, boolean z10) {
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            C23057a0 c23057a0 = this.f77001c;
            if (byteArray != null) {
                c23057a0.f77006c.m29379d(C17503u2.m22165x(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j10, z10);
            } else {
                c23057a0.f77006c.m29379d(C23045O.m29370b(EnumC17302A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i10, c10476d, null, enumC17322F2), j10, z10);
            }
        } catch (Throwable unused) {
            int i11 = C17307C.f55387a;
            Log.isLoggable("BillingBroadcastManager", 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:93:0x020d A[Catch: all -> 0x0225, TryCatch #0 {all -> 0x0225, blocks: (B:91:0x01d9, B:93:0x020d, B:95:0x0221, B:94:0x0210), top: B:101:0x01d9 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0210 A[Catch: all -> 0x0225, TryCatch #0 {all -> 0x0225, blocks: (B:91:0x01d9, B:93:0x020d, B:95:0x0221, B:94:0x0210), top: B:101:0x01d9 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x022b  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b10;
        EnumC17322F2 enumC17322F2;
        C10476d c10476dM21792e;
        long j10;
        ArrayList arrayList;
        C23049T c23049t;
        C17346L2 c17346l2;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            enumC17322F2 = EnumC17322F2.PURCHASES_UPDATED_ACTION;
        } else if (b10 != 1) {
            enumC17322F2 = b10 != 2 ? EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED : EnumC17322F2.ALTERNATIVE_BILLING_ACTION;
        } else {
            enumC17322F2 = EnumC17322F2.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        EnumC17322F2 enumC17322F3 = enumC17322F2;
        EnumC17322F2 enumC17322F4 = EnumC17322F2.LOCAL_PURCHASES_UPDATED_ACTION;
        int i10 = (enumC17322F3.equals(enumC17322F4) || enumC17322F3.equals(EnumC17322F2.ALTERNATIVE_BILLING_ACTION)) ? 2 : enumC17322F3.equals(EnumC17322F2.PURCHASES_UPDATED_ACTION) ? 32 : 1;
        Bundle extras = intent.getExtras();
        C23057a0 c23057a0 = this.f77001c;
        if (extras == null) {
            int i11 = C17307C.f55387a;
            Log.isLoggable("BillingBroadcastManager", 5);
            C23049T c23049t2 = c23057a0.f77006c;
            EnumC17302A2 enumC17302A2 = EnumC17302A2.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            C10476d c10476d = C10481i.f38326h;
            c23049t2.m29376a(C23045O.m29370b(enumC17302A2, i10, c10476d, null, enumC17322F3));
            InterfaceC23070n interfaceC23070n = c23057a0.f77005b;
            if (interfaceC23070n != null) {
                interfaceC23070n.onPurchasesUpdated(c10476d, null);
                return;
            }
            return;
        }
        if (i10 == 2) {
            int i12 = C17307C.f55387a;
            C10476d.a aVarM15037a = C10476d.m15037a();
            aVarM15037a.f38266a = C17307C.m21788a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                Log.isLoggable("BillingBroadcastManager", 5);
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    C17307C.m21794g("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                } else {
                    if (obj instanceof Integer) {
                        iIntValue = ((Integer) obj).intValue();
                    } else {
                        "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName());
                        Log.isLoggable("BillingBroadcastManager", 5);
                    }
                    aVarM15037a.f38267b = iIntValue;
                    aVarM15037a.f38268c = C17307C.m21793f("BillingBroadcastManager", intent.getExtras());
                    c10476dM21792e = aVarM15037a.m15038a();
                }
            }
            iIntValue = 0;
            aVarM15037a.f38267b = iIntValue;
            aVarM15037a.f38268c = C17307C.m21793f("BillingBroadcastManager", intent.getExtras());
            c10476dM21792e = aVarM15037a.m15038a();
        } else {
            c10476dM21792e = C17307C.m21792e("BillingBroadcastManager", intent);
        }
        C10476d c10476d2 = c10476dM21792e;
        long j11 = extras.getLong("billingClientTransactionId", 0L);
        boolean z10 = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!enumC17322F3.equals(EnumC17322F2.PURCHASES_UPDATED_ACTION) && !enumC17322F3.equals(enumC17322F4)) {
            if (enumC17322F3.equals(EnumC17322F2.ALTERNATIVE_BILLING_ACTION)) {
                if (c10476d2.f38263a != 0) {
                    m29390c(extras, c10476d2, i10, enumC17322F3, j11, z10);
                    InterfaceC23070n interfaceC23070n2 = c23057a0.f77005b;
                    C17299A c17299a = AbstractC17311D.f55388b;
                    interfaceC23070n2.onPurchasesUpdated(c10476d2, C17335J.f55411e);
                    return;
                }
                c23057a0.getClass();
                Log.isLoggable("BillingBroadcastManager", 5);
                EnumC17302A2 enumC17302A3 = EnumC17302A2.NULL_DEVELOPER_MANAGED_BILLING_LISTENER;
                C10476d c10476d3 = C10481i.f38326h;
                c23057a0.f77006c.m29379d(C23045O.m29370b(enumC17302A3, i10, c10476d3, null, enumC17322F3), j11, z10);
                C17299A c17299a2 = AbstractC17311D.f55388b;
                c23057a0.f77005b.onPurchasesUpdated(c10476d3, C17335J.f55411e);
                return;
            }
            return;
        }
        AbstractC17327H abstractC17327H = c23057a0.f77010g;
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j10 = 0;
            C23067k c23067kM21796i = C17307C.m21796i(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"), abstractC17327H);
            if (c23067kM21796i == null) {
                C17307C.m21794g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
            } else {
                arrayList2.add(c23067kM21796i);
            }
            if (c10476d2.f38263a == 0) {
                C17515x2 c17515x2M29371c = C23045O.m29371c(i10, enumC17322F3);
                c23049t = c23057a0.f77006c;
                c23049t.getClass();
                try {
                    C17511w2 c17511w2 = (C17511w2) c17515x2M29371c.m22136l();
                    C17369R2 c17369r2 = (C17369R2) c17515x2M29371c.m22177v().m22136l();
                    c17369r2.m22112e();
                    C17385V2.m21964u((C17385V2) c17369r2.f55572b, z10);
                    c17511w2.m22112e();
                    C17515x2.m22175y((C17515x2) c17511w2.f55572b, (C17385V2) c17369r2.m22110b());
                    C17515x2 c17515x2 = (C17515x2) c17511w2.m22110b();
                    if (j11 == j10) {
                        c17346l2 = c23049t.f76992b;
                    } else {
                        C17342K2 c17342k2 = (C17342K2) c23049t.f76992b.m22136l();
                        c17342k2.m21840i(j11);
                        c17346l2 = (C17346L2) c17342k2.m22110b();
                    }
                    c23049t.m29385j(c17515x2, c17346l2);
                } catch (Throwable unused) {
                    C17307C.m21795h("BillingLogger");
                }
            } else {
                m29390c(extras, c10476d2, i10, enumC17322F3, j11, z10);
            }
            c23057a0.f77005b.onPurchasesUpdated(c10476d2, arrayList);
        }
        j10 = 0;
        C17307C.m21794g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
        for (int i13 = 0; i13 < stringArrayList.size() && i13 < stringArrayList2.size(); i13++) {
            C23067k c23067kM21796i2 = C17307C.m21796i(stringArrayList.get(i13), stringArrayList2.get(i13), abstractC17327H);
            if (c23067kM21796i2 != null) {
                arrayList2.add(c23067kM21796i2);
            }
        }
        arrayList = arrayList2;
        if (c10476d2.f38263a == 0) {
            C17515x2 c17515x2M29371c2 = C23045O.m29371c(i10, enumC17322F3);
            c23049t = c23057a0.f77006c;
            c23049t.getClass();
            C17511w2 c17511w3 = (C17511w2) c17515x2M29371c2.m22136l();
            C17369R2 c17369r3 = (C17369R2) c17515x2M29371c2.m22177v().m22136l();
            c17369r3.m22112e();
            C17385V2.m21964u((C17385V2) c17369r3.f55572b, z10);
            c17511w3.m22112e();
            C17515x2.m22175y((C17515x2) c17511w3.f55572b, (C17385V2) c17369r3.m22110b());
            C17515x2 c17515x3 = (C17515x2) c17511w3.m22110b();
            if (j11 == j10) {
                c17346l2 = c23049t.f76992b;
            } else {
                C17342K2 c17342k3 = (C17342K2) c23049t.f76992b.m22136l();
                c17342k3.m21840i(j11);
                c17346l2 = (C17346L2) c17342k3.m22110b();
            }
            c23049t.m29385j(c17515x3, c17346l2);
        } else {
            m29390c(extras, c10476d2, i10, enumC17322F3, j11, z10);
        }
        c23057a0.f77005b.onPurchasesUpdated(c10476d2, arrayList);
    }
}
