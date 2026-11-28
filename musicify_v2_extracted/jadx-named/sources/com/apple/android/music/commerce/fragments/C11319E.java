package com.apple.android.music.commerce.fragments;

import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.common.views.CustomSwitch;
import com.apple.android.music.model.InvoiceSettingsResponse;
import com.apple.android.music.settings.fragment.NotificationsSettingsFragment;
import com.apple.android.music.storeapi.model.Error;
import java.util.Objects;
import p829q8.AbstractC22230V4;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11319E implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41246a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ComponentCallbacksC9028o f41247b;

    public /* synthetic */ C11319E(ComponentCallbacksC9028o componentCallbacksC9028o, int i10) {
        this.f41246a = i10;
        this.f41247b = componentCallbacksC9028o;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        CustomSwitch customSwitch;
        ComponentCallbacksC9028o componentCallbacksC9028o = this.f41247b;
        switch (this.f41246a) {
            case 0:
                Error error = (Error) obj;
                C11320F c11320f = (C11320F) componentCallbacksC9028o;
                c11320f.toString();
                Objects.toString(error);
                if (error == Error.Success || error == null) {
                    c11320f.mo15670g1(error);
                } else {
                    c11320f.onSignInCancelled();
                }
                break;
            default:
                InvoiceSettingsResponse invoiceSettingsResponse = (InvoiceSettingsResponse) obj;
                AbstractC22230V4 abstractC22230V4 = ((NotificationsSettingsFragment) componentCallbacksC9028o).f50529a;
                if (abstractC22230V4 != null && (customSwitch = abstractC22230V4.f73024i0) != null) {
                    customSwitch.setChecked(invoiceSettingsResponse != null ? invoiceSettingsResponse.getCurrentInvoiceSetting() : false);
                    break;
                }
                break;
        }
    }
}
