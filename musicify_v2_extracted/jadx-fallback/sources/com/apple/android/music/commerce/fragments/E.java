package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f40067b;

    public /* synthetic */ E(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f40066a = r2
            r0.f40067b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r2) {
            r1 = this;
            androidx.fragment.app.o r0 = r1.f40067b
            int r1 = r1.f40066a
            switch(r1) {
                case 0: goto L1f;
                default: goto L7;
            }
        L7:
            com.apple.android.music.model.InvoiceSettingsResponse r2 = (com.apple.android.music.model.InvoiceSettingsResponse) r2
            com.apple.android.music.settings.fragment.NotificationsSettingsFragment r0 = (com.apple.android.music.settings.fragment.NotificationsSettingsFragment) r0
            q8.V4 r1 = r0.f49162a
            if (r1 == 0) goto L1e
            com.apple.android.music.common.views.CustomSwitch r1 = r1.f71316i0
            if (r1 == 0) goto L1e
            if (r2 == 0) goto L1a
            boolean r2 = r2.getCurrentInvoiceSetting()
            goto L1b
        L1a:
            r2 = 0
        L1b:
            r1.setChecked(r2)
        L1e:
            return
        L1f:
            com.apple.android.music.storeapi.model.Error r2 = (com.apple.android.music.storeapi.model.Error) r2
            com.apple.android.music.commerce.fragments.F r0 = (com.apple.android.music.commerce.fragments.F) r0
            r0.toString()
            java.util.Objects.toString(r2)
            com.apple.android.music.storeapi.model.Error r1 = com.apple.android.music.storeapi.model.Error.Success
            if (r2 == r1) goto L34
            if (r2 != 0) goto L30
            goto L34
        L30:
            r0.onSignInCancelled()
            goto L37
        L34:
            r0.g1(r2)
        L37:
            return
    }
}
