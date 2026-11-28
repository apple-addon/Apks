package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4744b extends com.google.android.gms.internal.play_billing.BinderC4772i {
    @Override // com.google.android.gms.internal.play_billing.BinderC4772i
    public final boolean s(int r10, android.os.Parcel r11, android.os.Parcel r12) throws android.os.RemoteException {
            r9 = this;
            r0 = 1
            if (r10 != r0) goto Lae
            android.os.Parcelable$Creator r10 = android.os.Bundle.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.play_billing.C4776j.a(r11)
            android.os.Bundle r10 = (android.os.Bundle) r10
            com.google.android.gms.internal.play_billing.BinderC4772i.A(r11)
            com.android.billingclient.api.g r9 = (com.android.billingclient.api.g) r9
            s6.f r11 = r9.f37714f
            int r1 = r9.f37716h
            r2 = 13
            s6.T r9 = r9.f37715g
            r3 = 0
            if (r10 != 0) goto L2f
            com.google.android.gms.internal.play_billing.A2 r10 = com.google.android.gms.internal.play_billing.A2.zzak
            com.android.billingclient.api.d r4 = com.android.billingclient.api.i.f37735h
            int r5 = p377s6.O.f75262a
            com.google.android.gms.internal.play_billing.F2 r5 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.u2 r10 = p377s6.O.b(r10, r2, r4, r3, r5)
            r9.b(r10, r1)
            r11.onBillingConfigResponse(r4, r3)
            goto Laa
        L2f:
            java.lang.String r4 = "BillingClient"
            int r5 = com.google.android.gms.internal.play_billing.C.a(r4, r10)
            java.lang.String r6 = com.google.android.gms.internal.play_billing.C.f(r4, r10)
            com.android.billingclient.api.d$a r7 = com.android.billingclient.api.d.a()
            r7.f37675a = r5
            r7.f37677c = r6
            r6 = 5
            if (r5 == 0) goto L61
            java.lang.String r10 = "getBillingConfig() failed. Response code: "
            Bi.e.m(r5, r10)
            android.util.Log.isLoggable(r4, r6)
            com.android.billingclient.api.d r10 = r7.a()
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzw
            int r5 = p377s6.O.f75262a
            com.google.android.gms.internal.play_billing.F2 r5 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.u2 r2 = p377s6.O.b(r4, r2, r10, r3, r5)
            r9.b(r2, r1)
            r11.onBillingConfigResponse(r10, r3)
            goto Laa
        L61:
            java.lang.String r5 = "BILLING_CONFIG"
            boolean r8 = r10.containsKey(r5)
            if (r8 != 0) goto L84
            android.util.Log.isLoggable(r4, r6)
            r10 = 6
            r7.f37675a = r10
            com.android.billingclient.api.d r10 = r7.a()
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzal
            int r5 = p377s6.O.f75262a
            com.google.android.gms.internal.play_billing.F2 r5 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.u2 r2 = p377s6.O.b(r4, r2, r10, r3, r5)
            r9.b(r2, r1)
            r11.onBillingConfigResponse(r10, r3)
            goto Laa
        L84:
            java.lang.String r10 = r10.getString(r5)
            s6.e r5 = new s6.e     // Catch: org.json.JSONException -> L95
            r5.<init>(r10)     // Catch: org.json.JSONException -> L95
            com.android.billingclient.api.d r10 = r7.a()     // Catch: org.json.JSONException -> L95
            r11.onBillingConfigResponse(r10, r5)     // Catch: org.json.JSONException -> L95
            goto Laa
        L95:
            com.google.android.gms.internal.play_billing.C.h(r4)
            com.google.android.gms.internal.play_billing.A2 r10 = com.google.android.gms.internal.play_billing.A2.zzam
            com.android.billingclient.api.d r4 = com.android.billingclient.api.i.f37735h
            int r5 = p377s6.O.f75262a
            com.google.android.gms.internal.play_billing.F2 r5 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.u2 r10 = p377s6.O.b(r10, r2, r4, r3, r5)
            r9.b(r10, r1)
            r11.onBillingConfigResponse(r4, r3)
        Laa:
            r12.writeNoException()
            return r0
        Lae:
            r9 = 0
            return r9
    }
}
