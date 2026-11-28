package com.apple.android.music.commerce.fragments;

import J4.K0;
import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.d0;
import com.apple.android.music.commerce.WebViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C extends StorePageFragment {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f40057U = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public String f40058M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f40059Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public String f40060T;

    public final void Q1() {
        M1("javascript:" + this.f40060T + "('success');");
        M1("javascript:Android.accountChanged()");
    }

    public final void R1(String str) {
        d0 d0Var = this.f40144k;
        String str2 = ((WebViewModel) d0Var.getValue()).referrerPackage;
        ActivityC2871t activity = getActivity();
        Bundle arguments = getArguments();
        if (arguments == null || activity == null) {
            return;
        }
        arguments.putString("buyParams", str);
        arguments.putString("sdk_app_package", ((WebViewModel) d0Var.getValue()).referrerPackage);
        com.apple.android.music.navigation.deeplink.A.e(activity, arguments, "sdk_auth_request_key");
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final void handleMessage(int i10, Bundle bundle) {
        if (i10 == 3) {
            this.f40058M = bundle.getString("key_buy_params");
            this.f40059Q = bundle.getString("key_string_callback");
            R1(this.f40058M);
        } else if (i10 != 10) {
            super.handleMessage(i10, bundle);
        } else {
            this.f40060T = bundle.getString("key_string_callback");
            R1(null);
        }
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requireActivity().M().h0("sdk_auth_request_key", this, new K0(this));
    }
}
