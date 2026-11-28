package Lf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends Me.b {
    @Override // Me.b
    public final boolean s(android.os.Parcel r9, int r10) throws android.os.RemoteException {
            r8 = this;
            r0 = 0
            r1 = 1
            if (r10 == r1) goto L3a
            r2 = 2
            if (r10 == r2) goto L8
            return r0
        L8:
            android.os.Parcelable$Creator r10 = android.os.Bundle.CREATOR
            android.os.Parcelable r10 = Me.c.a(r9)
            android.os.Bundle r10 = (android.os.Bundle) r10
            Me.c.b(r9)
            Kf.n r8 = (Kf.n) r8
            Kf.p r9 = r8.f10994i
            Me.n r9 = r9.f11001c
            Ve.l r0 = r8.f10992g
            r9.c(r0)
            java.lang.String r9 = "error.code"
            int r9 = r10.getInt(r9)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            Me.d r8 = r8.f10991f
            r8.a(r10)
            Kf.c r8 = new Kf.c
            r8.<init>(r9)
            r0.c(r8)
            return r1
        L3a:
            android.os.Parcelable$Creator r10 = android.os.Bundle.CREATOR
            android.os.Parcelable r10 = Me.c.a(r9)
            android.os.Bundle r10 = (android.os.Bundle) r10
            Me.c.b(r9)
            Kf.n r8 = (Kf.n) r8
            java.lang.Object[] r9 = new java.lang.Object[r0]
            Me.d r2 = r8.f10991f
            java.lang.String r3 = "onCompleteRequestAgeSignalsAccess"
            r2.c(r3, r9)
            Kf.p r9 = r8.f10994i
            Me.n r3 = r9.f11001c
            Ve.l r4 = r8.f10992g
            r3.c(r4)
            java.lang.String r3 = "age.sharing.consent.intent"
            boolean r5 = r10.containsKey(r3)
            r6 = 0
            if (r5 != 0) goto L64
            r3 = r6
            goto L77
        L64:
            int r5 = android.os.Build.VERSION.SDK_INT
            r7 = 33
            if (r5 < r7) goto L71
            java.lang.Object r3 = Kf.m.a(r10)
            android.app.PendingIntent r3 = (android.app.PendingIntent) r3
            goto L77
        L71:
            android.os.Parcelable r3 = r10.getParcelable(r3)
            android.app.PendingIntent r3 = (android.app.PendingIntent) r3
        L77:
            if (r3 != 0) goto L92
            java.lang.String r8 = "age.signals.status"
            boolean r9 = r10.containsKey(r8)
            if (r9 == 0) goto L89
            int r8 = r10.getInt(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
        L89:
            Kf.r r8 = new Kf.r
            r8.<init>(r6)
            r4.d(r8)
            return r1
        L92:
            java.lang.Object[] r10 = new java.lang.Object[r0]
            java.lang.String r0 = "In-app age sharing consent"
            r2.c(r0, r10)
            android.content.Intent r10 = new android.content.Intent
            java.lang.Class<com.google.android.play.agesignals.AgeSharingConsentWrapperActivity> r0 = com.google.android.play.agesignals.AgeSharingConsentWrapperActivity.class
            android.app.Activity r8 = r8.f10993h
            r10.<init>(r8, r0)
            java.lang.String r0 = "confirmation_intent"
            r10.putExtra(r0, r3)
            android.os.Handler r0 = r9.f10999a
            Kf.l r2 = new Kf.l
            r2.<init>(r9, r0, r4)
            java.lang.String r9 = "result_receiver"
            r10.putExtra(r9, r2)
            r8.startActivity(r10)
            return r1
    }
}
