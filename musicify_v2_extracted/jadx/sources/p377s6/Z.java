package p377s6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.android.billingclient.api.d;
import com.android.billingclient.api.i;
import com.google.android.gms.internal.play_billing.A;
import com.google.android.gms.internal.play_billing.A2;
import com.google.android.gms.internal.play_billing.C;
import com.google.android.gms.internal.play_billing.C4822u2;
import com.google.android.gms.internal.play_billing.C4830w2;
import com.google.android.gms.internal.play_billing.C4834x2;
import com.google.android.gms.internal.play_billing.D;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.H;
import com.google.android.gms.internal.play_billing.J;
import com.google.android.gms.internal.play_billing.K2;
import com.google.android.gms.internal.play_billing.L2;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.V2;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f75271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f75272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f75273c;

    public Z(a0 a0Var, boolean z10) {
        Objects.requireNonNull(a0Var);
        this.f75273c = a0Var;
        this.f75272b = z10;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f75271a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f75272b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f75271a = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(Context context) {
        if (this.f75271a) {
            context.unregisterReceiver(this);
            this.f75271a = false;
        } else {
            int i10 = C.f53942a;
            Log.isLoggable("BillingBroadcastManager", 5);
        }
    }

    public final void c(Bundle bundle, d dVar, int i10, F2 f10, long j10, boolean z10) {
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            a0 a0Var = this.f75273c;
            if (byteArray != null) {
                a0Var.f75278c.d(C4822u2.x(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j10, z10);
            } else {
                a0Var.f75278c.d(O.b(A2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i10, dVar, null, f10), j10, z10);
            }
        } catch (Throwable unused) {
            int i11 = C.f53942a;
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
        F2 f10;
        d dVarE;
        long j10;
        ArrayList arrayList;
        T t9;
        L2 l10;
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
            f10 = F2.PURCHASES_UPDATED_ACTION;
        } else if (b10 != 1) {
            f10 = b10 != 2 ? F2.BROADCAST_ACTION_UNSPECIFIED : F2.ALTERNATIVE_BILLING_ACTION;
        } else {
            f10 = F2.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        F2 f11 = f10;
        F2 f12 = F2.LOCAL_PURCHASES_UPDATED_ACTION;
        int i10 = (f11.equals(f12) || f11.equals(F2.ALTERNATIVE_BILLING_ACTION)) ? 2 : f11.equals(F2.PURCHASES_UPDATED_ACTION) ? 32 : 1;
        Bundle extras = intent.getExtras();
        a0 a0Var = this.f75273c;
        if (extras == null) {
            int i11 = C.f53942a;
            Log.isLoggable("BillingBroadcastManager", 5);
            T t10 = a0Var.f75278c;
            A2 a10 = A2.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            d dVar = i.f37735h;
            t10.a(O.b(a10, i10, dVar, null, f11));
            InterfaceC6270n interfaceC6270n = a0Var.f75277b;
            if (interfaceC6270n != null) {
                interfaceC6270n.onPurchasesUpdated(dVar, null);
                return;
            }
            return;
        }
        if (i10 == 2) {
            int i12 = C.f53942a;
            d.a aVarA = d.a();
            aVarA.f37675a = C.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                Log.isLoggable("BillingBroadcastManager", 5);
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    C.g("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                } else {
                    if (obj instanceof Integer) {
                        iIntValue = ((Integer) obj).intValue();
                    } else {
                        "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName());
                        Log.isLoggable("BillingBroadcastManager", 5);
                    }
                    aVarA.f37676b = iIntValue;
                    aVarA.f37677c = C.f("BillingBroadcastManager", intent.getExtras());
                    dVarE = aVarA.a();
                }
            }
            iIntValue = 0;
            aVarA.f37676b = iIntValue;
            aVarA.f37677c = C.f("BillingBroadcastManager", intent.getExtras());
            dVarE = aVarA.a();
        } else {
            dVarE = C.e("BillingBroadcastManager", intent);
        }
        d dVar2 = dVarE;
        long j11 = extras.getLong("billingClientTransactionId", 0L);
        boolean z10 = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!f11.equals(F2.PURCHASES_UPDATED_ACTION) && !f11.equals(f12)) {
            if (f11.equals(F2.ALTERNATIVE_BILLING_ACTION)) {
                if (dVar2.f37672a != 0) {
                    c(extras, dVar2, i10, f11, j11, z10);
                    InterfaceC6270n interfaceC6270n2 = a0Var.f75277b;
                    A a11 = D.f53943b;
                    interfaceC6270n2.onPurchasesUpdated(dVar2, J.f53966e);
                    return;
                }
                a0Var.getClass();
                Log.isLoggable("BillingBroadcastManager", 5);
                A2 a12 = A2.NULL_DEVELOPER_MANAGED_BILLING_LISTENER;
                d dVar3 = i.f37735h;
                a0Var.f75278c.d(O.b(a12, i10, dVar3, null, f11), j11, z10);
                A a13 = D.f53943b;
                a0Var.f75277b.onPurchasesUpdated(dVar3, J.f53966e);
                return;
            }
            return;
        }
        H h3 = a0Var.f75282g;
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j10 = 0;
            C6267k c6267kI = C.i(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"), h3);
            if (c6267kI == null) {
                C.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
            } else {
                arrayList2.add(c6267kI);
            }
            if (dVar2.f37672a == 0) {
                C4834x2 c4834x2C = O.c(i10, f11);
                t9 = a0Var.f75278c;
                t9.getClass();
                try {
                    C4830w2 c4830w2 = (C4830w2) c4834x2C.l();
                    R2 r10 = (R2) c4834x2C.v().l();
                    r10.e();
                    V2.u((V2) r10.f54127b, z10);
                    c4830w2.e();
                    C4834x2.y((C4834x2) c4830w2.f54127b, (V2) r10.b());
                    C4834x2 c4834x2 = (C4834x2) c4830w2.b();
                    if (j11 == j10) {
                        l10 = t9.f75264b;
                    } else {
                        K2 k10 = (K2) t9.f75264b.l();
                        k10.i(j11);
                        l10 = (L2) k10.b();
                    }
                    t9.j(c4834x2, l10);
                } catch (Throwable unused) {
                    C.h("BillingLogger");
                }
            } else {
                c(extras, dVar2, i10, f11, j11, z10);
            }
            a0Var.f75277b.onPurchasesUpdated(dVar2, arrayList);
        }
        j10 = 0;
        C.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
        for (int i13 = 0; i13 < stringArrayList.size() && i13 < stringArrayList2.size(); i13++) {
            C6267k c6267kI2 = C.i(stringArrayList.get(i13), stringArrayList2.get(i13), h3);
            if (c6267kI2 != null) {
                arrayList2.add(c6267kI2);
            }
        }
        arrayList = arrayList2;
        if (dVar2.f37672a == 0) {
            C4834x2 c4834x2C2 = O.c(i10, f11);
            t9 = a0Var.f75278c;
            t9.getClass();
            C4830w2 c4830w3 = (C4830w2) c4834x2C2.l();
            R2 r11 = (R2) c4834x2C2.v().l();
            r11.e();
            V2.u((V2) r11.f54127b, z10);
            c4830w3.e();
            C4834x2.y((C4834x2) c4830w3.f54127b, (V2) r11.b());
            C4834x2 c4834x3 = (C4834x2) c4830w3.b();
            if (j11 == j10) {
                l10 = t9.f75264b;
            } else {
                K2 k11 = (K2) t9.f75264b.l();
                k11.i(j11);
                l10 = (L2) k11.b();
            }
            t9.j(c4834x3, l10);
        } else {
            c(extras, dVar2, i10, f11, j11, z10);
        }
        a0Var.f75277b.onPurchasesUpdated(dVar2, arrayList);
    }
}
