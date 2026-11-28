package com.apple.android.music.commerce.fragments;

import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9163d0;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.navigation.deeplink.C13383A;
import p196J4.C2590K0;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C11317C extends StorePageFragment {

    /* JADX INFO: renamed from: U */
    public static final /* synthetic */ int f41237U = 0;

    /* JADX INFO: renamed from: M */
    public String f41238M;

    /* JADX INFO: renamed from: Q */
    public String f41239Q;

    /* JADX INFO: renamed from: T */
    public String f41240T;

    /* JADX INFO: renamed from: Q1 */
    public final void m15676Q1() {
        m15707M1("javascript:" + this.f41240T + "('success');");
        m15707M1("javascript:Android.accountChanged()");
    }

    /* JADX INFO: renamed from: R1 */
    public final void m15677R1(String str) {
        C9163d0 c9163d0 = this.f41325k;
        String str2 = ((WebViewModel) c9163d0.getValue()).referrerPackage;
        ActivityC9033t activity = getActivity();
        Bundle arguments = getArguments();
        if (arguments == null || activity == null) {
            return;
        }
        arguments.putString("buyParams", str);
        arguments.putString("sdk_app_package", ((WebViewModel) c9163d0.getValue()).referrerPackage);
        C13383A.m16981e(activity, arguments, "sdk_auth_request_key");
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final void handleMessage(int i10, Bundle bundle) {
        if (i10 == 3) {
            this.f41238M = bundle.getString("key_buy_params");
            this.f41239Q = bundle.getString("key_string_callback");
            m15677R1(this.f41238M);
        } else if (i10 != 10) {
            super.handleMessage(i10, bundle);
        } else {
            this.f41240T = bundle.getString("key_string_callback");
            m15677R1(null);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.C11320F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requireActivity().m12337M().m12191h0("sdk_auth_request_key", this, new C2590K0(this));
    }
}
