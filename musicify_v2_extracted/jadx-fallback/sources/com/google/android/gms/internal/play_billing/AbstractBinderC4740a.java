package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4740a extends com.google.android.gms.internal.play_billing.BinderC4772i {
    @Override // com.google.android.gms.internal.play_billing.BinderC4772i
    public final boolean s(int r10, android.os.Parcel r11, android.os.Parcel r12) throws android.os.RemoteException {
            r9 = this;
            r12 = 0
            r0 = 1
            if (r10 != r0) goto Led
            android.os.Parcelable$Creator r10 = android.os.Bundle.CREATOR
            android.os.Parcelable r10 = com.google.android.gms.internal.play_billing.C4776j.a(r11)
            android.os.Bundle r10 = (android.os.Bundle) r10
            com.google.android.gms.internal.play_billing.BinderC4772i.A(r11)
            s6.V r9 = (p377s6.V) r9
            s6.T r11 = r9.f75269g
            int r1 = r9.f75270h
            if (r10 != 0) goto L28
            com.google.android.gms.internal.play_billing.A2 r10 = com.google.android.gms.internal.play_billing.A2.zzaT
            com.android.billingclient.api.d r12 = com.android.billingclient.api.i.f37735h
            s6.Q r2 = p377s6.Q.zza
            int r2 = r2.e()
            Ji.e.j(r10, r12, r11, r2, r1)
            r9.j1(r12)
            return r0
        L28:
            s6.Q r2 = p377s6.Q.zza
            int r2 = r2.e()
            java.lang.String r3 = "BILLING_RESULT"
            boolean r4 = r10.containsKey(r3)
            java.lang.String r5 = "RESPONSE_DATA"
            java.lang.String r6 = "GetBillingConfigDelegateToBackendCallback"
            r7 = 5
            if (r4 == 0) goto L97
            byte[] r3 = r10.getByteArray(r3)     // Catch: java.lang.Exception -> L63
            if (r3 == 0) goto L79
            com.google.android.gms.internal.play_billing.C0 r3 = com.google.android.gms.internal.play_billing.C0.u(r3)     // Catch: java.lang.Exception -> L63
            com.android.billingclient.api.d$a r4 = com.android.billingclient.api.d.a()     // Catch: java.lang.Exception -> L63
            int r8 = r3.t()     // Catch: java.lang.Exception -> L63
            r4.f37675a = r8     // Catch: java.lang.Exception -> L63
            java.lang.String r3 = r3.v()     // Catch: java.lang.Exception -> L63
            r4.f37677c = r3     // Catch: java.lang.Exception -> L63
            com.android.billingclient.api.d r3 = r4.a()     // Catch: java.lang.Exception -> L63
            int r4 = r3.f37672a     // Catch: java.lang.Exception -> L63
            if (r4 == 0) goto L65
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzw     // Catch: java.lang.Exception -> L63
            Ji.e.j(r4, r3, r11, r2, r1)     // Catch: java.lang.Exception -> L63
            goto La4
        L63:
            r3 = move-exception
            goto L81
        L65:
            boolean r4 = r10.containsKey(r5)     // Catch: java.lang.Exception -> L63
            if (r4 != 0) goto La4
            int r3 = com.google.android.gms.internal.play_billing.C.f53942a     // Catch: java.lang.Exception -> L63
            android.util.Log.isLoggable(r6, r7)     // Catch: java.lang.Exception -> L63
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzaW     // Catch: java.lang.Exception -> L63
            com.android.billingclient.api.d r4 = com.android.billingclient.api.i.f37735h     // Catch: java.lang.Exception -> L63
            Ji.e.j(r3, r4, r11, r2, r1)     // Catch: java.lang.Exception -> L63
        L77:
            r3 = r4
            goto La4
        L79:
            java.lang.Exception r3 = new java.lang.Exception     // Catch: java.lang.Exception -> L63
            java.lang.String r4 = "Billing result is null"
            r3.<init>(r4)     // Catch: java.lang.Exception -> L63
            throw r3     // Catch: java.lang.Exception -> L63
        L81:
            com.google.android.gms.internal.play_billing.C.h(r6)
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzaV
            com.android.billingclient.api.d r7 = com.android.billingclient.api.i.f37735h
            java.lang.String r3 = p377s6.O.a(r3)
            com.google.android.gms.internal.play_billing.F2 r8 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.u2 r2 = p377s6.O.b(r4, r2, r7, r3, r8)
            r11.b(r2, r1)
            r3 = r7
            goto La4
        L97:
            int r3 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r6, r7)
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzaU
            com.android.billingclient.api.d r4 = com.android.billingclient.api.i.f37735h
            Ji.e.j(r3, r4, r11, r2, r1)
            goto L77
        La4:
            int r2 = r3.f37672a
            if (r2 != 0) goto Le9
            byte[] r10 = r10.getByteArray(r5)     // Catch: java.lang.Exception -> Lc1
            if (r10 == 0) goto Lc3
            com.google.android.gms.internal.play_billing.w0 r10 = com.google.android.gms.internal.play_billing.C4828w0.t(r10)     // Catch: java.lang.Exception -> Lc1
            java.lang.String r10 = r10.u()     // Catch: java.lang.Exception -> Lc1
            s6.e r2 = new s6.e     // Catch: java.lang.Exception -> Lc1
            r2.<init>(r10, r12)     // Catch: java.lang.Exception -> Lc1
            s6.f r9 = r9.f75268f
            r9.onBillingConfigResponse(r3, r2)
            goto Lec
        Lc1:
            r10 = move-exception
            goto Lcb
        Lc3:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> Lc1
            java.lang.String r12 = "Response data is null"
            r10.<init>(r12)     // Catch: java.lang.Exception -> Lc1
            throw r10     // Catch: java.lang.Exception -> Lc1
        Lcb:
            com.google.android.gms.internal.play_billing.C.h(r6)
            com.google.android.gms.internal.play_billing.A2 r12 = com.google.android.gms.internal.play_billing.A2.zzaS
            com.android.billingclient.api.d r2 = com.android.billingclient.api.i.f37735h
            s6.Q r3 = p377s6.Q.zza
            int r3 = r3.e()
            java.lang.String r10 = p377s6.O.a(r10)
            com.google.android.gms.internal.play_billing.F2 r4 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.u2 r10 = p377s6.O.b(r12, r3, r2, r10, r4)
            r11.b(r10, r1)
            r9.j1(r2)
            goto Lec
        Le9:
            r9.j1(r3)
        Lec:
            return r0
        Led:
            return r12
    }
}
