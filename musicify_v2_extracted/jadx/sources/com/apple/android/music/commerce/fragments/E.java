package com.apple.android.music.commerce.fragments;

import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.common.views.CustomSwitch;
import com.apple.android.music.model.InvoiceSettingsResponse;
import com.apple.android.music.settings.fragment.NotificationsSettingsFragment;
import com.apple.android.music.storeapi.model.Error;
import java.util.Objects;
import p338q8.V4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacksC2867o f40067b;

    public /* synthetic */ E(ComponentCallbacksC2867o componentCallbacksC2867o, int i10) {
        this.f40066a = i10;
        this.f40067b = componentCallbacksC2867o;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        CustomSwitch customSwitch;
        ComponentCallbacksC2867o componentCallbacksC2867o = this.f40067b;
        switch (this.f40066a) {
            case 0:
                Error error = (Error) obj;
                F f10 = (F) componentCallbacksC2867o;
                f10.toString();
                Objects.toString(error);
                if (error == Error.Success || error == null) {
                    f10.g1(error);
                } else {
                    f10.onSignInCancelled();
                }
                break;
            default:
                InvoiceSettingsResponse invoiceSettingsResponse = (InvoiceSettingsResponse) obj;
                V4 v9 = ((NotificationsSettingsFragment) componentCallbacksC2867o).f49162a;
                if (v9 != null && (customSwitch = v9.f71316i0) != null) {
                    customSwitch.setChecked(invoiceSettingsResponse != null ? invoiceSettingsResponse.getCurrentInvoiceSetting() : false);
                    break;
                }
                break;
        }
    }
}
