package com.apple.android.music.commerce.activities;

import android.content.Intent;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.K0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StoreBaseActivity f39990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent[] f39991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f39992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f39993d;

    public /* synthetic */ e(StoreBaseActivity storeBaseActivity, Intent[] intentArr, int i10, boolean z10) {
        this.f39990a = storeBaseActivity;
        this.f39991b = intentArr;
        this.f39992c = i10;
        this.f39993d = z10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = StoreBaseActivity.f39972n0;
        StoreBaseActivity storeBaseActivity = this.f39990a;
        storeBaseActivity.getClass();
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb2 = new StringBuilder("isConsumptionModeOnly");
        sb2.append(zBooleanValue);
        sb2.append(", requestCode = ");
        int i11 = this.f39992c;
        sb2.append(i11);
        sb2.append(": ");
        sb2.append(storeBaseActivity);
        R6.b.f("StoreBaseActivity", sb2.toString(), false);
        if (storeBaseActivity.isFinishing() || storeBaseActivity.isDestroyed()) {
            return null;
        }
        if (zBooleanValue) {
            storeBaseActivity.finish();
            return null;
        }
        Intent[] intentArr = this.f39991b;
        if (intentArr.length > 1) {
            storeBaseActivity.startActivities(intentArr);
            return null;
        }
        Intent intent = intentArr[0];
        if (intent == null) {
            return null;
        }
        if (intent.hasExtra("isExternalUrl")) {
            R6.b.f("StoreBaseActivity", "start external url " + intentArr[0].getStringExtra("original_url") + ": " + storeBaseActivity, false);
            SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
            StoreListener.b(new G7.a(intentArr[0].getStringExtra("original_url"), true));
            return null;
        }
        if (storeBaseActivity.M().Q()) {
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
        if (J0.h(storeBaseActivity, string)) {
            storeBaseActivity.W(new K0(string));
            return null;
        }
        Bundle extras = intentArr[0].getExtras() != null ? intentArr[0].getExtras() : new Bundle();
        if (i11 > 0) {
            extras.putInt("fragment_requestcode", i11);
        }
        extras.putBoolean("fragment_cancelable", this.f39993d);
        M9.p.b(storeBaseActivity, R.id.store_page_fragment_dialog, extras);
        return null;
    }
}
