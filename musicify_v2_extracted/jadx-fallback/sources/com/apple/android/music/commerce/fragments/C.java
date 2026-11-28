package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C extends com.apple.android.music.commerce.fragments.StorePageFragment {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ int f40057U = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.String f40058M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.lang.String f40059Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public java.lang.String f40060T;

    public C() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void Q1() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "javascript:"
            r0.<init>(r1)
            java.lang.String r1 = r2.f40060T
            r0.append(r1)
            java.lang.String r1 = "('success');"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2.M1(r0)
            java.lang.String r0 = "javascript:Android.accountChanged()"
            r2.M1(r0)
            return
    }

    public final void R1(java.lang.String r4) {
            r3 = this;
            androidx.lifecycle.d0 r0 = r3.f40144k
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.commerce.WebViewModel r1 = (com.apple.android.music.commerce.WebViewModel) r1
            java.lang.String r1 = r1.referrerPackage
            androidx.fragment.app.t r1 = r3.getActivity()
            android.os.Bundle r3 = r3.getArguments()
            if (r3 == 0) goto L2d
            if (r1 == 0) goto L2d
            java.lang.String r2 = "buyParams"
            r3.putString(r2, r4)
            java.lang.Object r4 = r0.getValue()
            com.apple.android.music.commerce.WebViewModel r4 = (com.apple.android.music.commerce.WebViewModel) r4
            java.lang.String r4 = r4.referrerPackage
            java.lang.String r0 = "sdk_app_package"
            r3.putString(r0, r4)
            java.lang.String r4 = "sdk_auth_request_key"
            com.apple.android.music.navigation.deeplink.A.e(r1, r3, r4)
        L2d:
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener
    public final void handleMessage(int r3, android.os.Bundle r4) {
            r2 = this;
            r0 = 3
            java.lang.String r1 = "key_string_callback"
            if (r3 == r0) goto L18
            r0 = 10
            if (r3 == r0) goto Ld
            super.handleMessage(r3, r4)
            return
        Ld:
            java.lang.String r3 = r4.getString(r1)
            r2.f40060T = r3
            r3 = 0
            r2.R1(r3)
            return
        L18:
            java.lang.String r3 = "key_buy_params"
            java.lang.String r3 = r4.getString(r3)
            r2.f40058M = r3
            java.lang.String r3 = r4.getString(r1)
            r2.f40059Q = r3
            java.lang.String r3 = r2.f40058M
            r2.R1(r3)
            return
    }

    @Override // com.apple.android.music.commerce.fragments.StorePageFragment, com.apple.android.music.commerce.fragments.F, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            androidx.fragment.app.t r3 = r2.requireActivity()
            androidx.fragment.app.H r3 = r3.M()
            J4.K0 r0 = new J4.K0
            r0.<init>(r2)
            java.lang.String r1 = "sdk_auth_request_key"
            r3.h0(r1, r2, r0)
            return
    }
}
