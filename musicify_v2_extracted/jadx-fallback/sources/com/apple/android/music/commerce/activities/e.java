package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.activities.StoreBaseActivity f39990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Intent[] f39991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f39993d;

    public /* synthetic */ e(com.apple.android.music.commerce.activities.StoreBaseActivity r1, android.content.Intent[] r2, int r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f39990a = r1
            r0.f39991b = r2
            r0.f39992c = r3
            r0.f39993d = r4
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            int r0 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            com.apple.android.music.commerce.activities.StoreBaseActivity r0 = r8.f39990a
            r0.getClass()
            boolean r9 = r9.booleanValue()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isConsumptionModeOnly"
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r2 = ", requestCode = "
            r1.append(r2)
            int r2 = r8.f39992c
            r1.append(r2)
            java.lang.String r3 = ": "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "StoreBaseActivity"
            r5 = 0
            R6.b.f(r4, r1, r5)
            boolean r1 = r0.isFinishing()
            if (r1 != 0) goto Lff
            boolean r1 = r0.isDestroyed()
            if (r1 == 0) goto L41
            goto Lff
        L41:
            if (r9 == 0) goto L48
            r0.finish()
            goto Lff
        L48:
            android.content.Intent[] r9 = r8.f39991b
            int r1 = r9.length
            r6 = 1
            if (r1 <= r6) goto L53
            r0.startActivities(r9)
            goto Lff
        L53:
            r1 = r9[r5]
            if (r1 == 0) goto Lff
            java.lang.String r7 = "isExternalUrl"
            boolean r1 = r1.hasExtra(r7)
            if (r1 == 0) goto L90
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r1 = "start external url "
            r8.<init>(r1)
            r1 = r9[r5]
            java.lang.String r2 = "original_url"
            java.lang.String r1 = r1.getStringExtra(r2)
            r8.append(r1)
            r8.append(r3)
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            R6.b.f(r4, r8, r5)
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r8 = com.apple.android.music.utils.StoreListener.f51171a
            G7.a r8 = new G7.a
            r9 = r9[r5]
            java.lang.String r9 = r9.getStringExtra(r2)
            r8.<init>(r9, r6)
            com.apple.android.music.utils.StoreListener.b(r8)
            goto Lff
        L90:
            androidx.fragment.app.H r1 = r0.M()
            boolean r1 = r1.Q()
            if (r1 != 0) goto Lff
            r1 = r9[r5]
            java.lang.String r3 = "is_store_page_intent"
            boolean r1 = r1.getBooleanExtra(r3, r5)
            if (r1 == 0) goto Le8
            r1 = r9[r5]
            android.os.Bundle r1 = r1.getExtras()
            java.lang.String r3 = "bag_key"
            java.lang.String r1 = r1.getString(r3)
            boolean r3 = com.apple.android.music.utils.J0.h(r0, r1)
            if (r3 == 0) goto Lbf
            com.apple.android.music.utils.K0 r8 = new com.apple.android.music.utils.K0
            r8.<init>(r1)
            r0.W(r8)
            goto Lff
        Lbf:
            r1 = r9[r5]
            android.os.Bundle r1 = r1.getExtras()
            if (r1 == 0) goto Lce
            r9 = r9[r5]
            android.os.Bundle r9 = r9.getExtras()
            goto Ld3
        Lce:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
        Ld3:
            if (r2 <= 0) goto Lda
            java.lang.String r1 = "fragment_requestcode"
            r9.putInt(r1, r2)
        Lda:
            java.lang.String r1 = "fragment_cancelable"
            boolean r8 = r8.f39993d
            r9.putBoolean(r1, r8)
            r8 = 2131364443(0x7f0a0a5b, float:1.8348723E38)
            M9.p.b(r0, r8, r9)
            goto Lff
        Le8:
            if (r2 <= 0) goto Lf5
            r8 = r9[r5]
            r8.toString()
            r8 = r9[r5]
            r0.startActivityForResult(r8, r2)
            goto Lff
        Lf5:
            r8 = r9[r5]
            r8.toString()
            r8 = r9[r5]
            r0.startActivity(r8)
        Lff:
            r8 = 0
            return r8
    }
}
