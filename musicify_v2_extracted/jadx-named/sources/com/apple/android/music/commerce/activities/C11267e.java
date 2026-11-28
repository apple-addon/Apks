package com.apple.android.music.commerce.activities;

import android.content.Intent;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import p137G7.C1573a;
import p262M9.C3671p;
import p363R6.C5033b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.commerce.activities.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11267e implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ StoreBaseActivity f41170a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent[] f41171b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f41172c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f41173d;

    public /* synthetic */ C11267e(StoreBaseActivity storeBaseActivity, Intent[] intentArr, int i10, boolean z10) {
        this.f41170a = storeBaseActivity;
        this.f41171b = intentArr;
        this.f41172c = i10;
        this.f41173d = z10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = StoreBaseActivity.f41152n0;
        StoreBaseActivity storeBaseActivity = this.f41170a;
        storeBaseActivity.getClass();
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb2 = new StringBuilder("isConsumptionModeOnly");
        sb2.append(zBooleanValue);
        sb2.append(", requestCode = ");
        int i11 = this.f41172c;
        sb2.append(i11);
        sb2.append(": ");
        sb2.append(storeBaseActivity);
        C5033b.m7330f("StoreBaseActivity", sb2.toString(), false);
        if (storeBaseActivity.isFinishing() || storeBaseActivity.isDestroyed()) {
            return null;
        }
        if (zBooleanValue) {
            storeBaseActivity.finish();
            return null;
        }
        Intent[] intentArr = this.f41171b;
        if (intentArr.length > 1) {
            storeBaseActivity.startActivities(intentArr);
            return null;
        }
        Intent intent = intentArr[0];
        if (intent == null) {
            return null;
        }
        if (intent.hasExtra("isExternalUrl")) {
            C5033b.m7330f("StoreBaseActivity", "start external url " + intentArr[0].getStringExtra("original_url") + ": " + storeBaseActivity, false);
            SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
            StoreListener.m19378b(new C1573a(intentArr[0].getStringExtra("original_url"), true));
            return null;
        }
        if (storeBaseActivity.m12337M().m12166Q()) {
            return null;
        }
        if (!intentArr[0].getBooleanExtra("is_store_page_intent", false)) {
            if (i11 > 0) {
                intentArr[0].toString();
                storeBaseActivity.startActivityForResult(intentArr[0], i11);
                return null;
            }
            intentArr[0].toString();
            storeBaseActivity.startActivity(intentArr[0]);
            return null;
        }
        String string = intentArr[0].getExtras().getString("bag_key");
        if (C15502J0.m19364h(storeBaseActivity, string)) {
            storeBaseActivity.m15658W(new C15504K0(string));
            return null;
        }
        Bundle extras = intentArr[0].getExtras() != null ? intentArr[0].getExtras() : new Bundle();
        if (i11 > 0) {
            extras.putInt("fragment_requestcode", i11);
        }
        extras.putBoolean("fragment_cancelable", this.f41173d);
        C3671p.m5685b(storeBaseActivity, R.id.store_page_fragment_dialog, extras);
        return null;
    }
}
