package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f40006b;

    public /* synthetic */ j(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f40005a = r2
            r0.f40006b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f40006b
            int r1 = r1.f40005a
            switch(r1) {
                case 0: goto L16;
                default: goto L7;
            }
        L7:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            int r1 = com.apple.android.music.profiles.GenericProfileFragment.f47608y
            java.lang.String r1 = "throwable"
            kotlin.jvm.internal.l.g(r2, r1)
            com.apple.android.music.profiles.GenericProfileFragment r0 = (com.apple.android.music.profiles.GenericProfileFragment) r0
            r0.onResponseError(r2)
            return
        L16:
            com.apple.android.music.storeapi.model.Error r2 = (com.apple.android.music.storeapi.model.Error) r2
            int r1 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            com.apple.android.music.commerce.activities.StoreBaseActivity r0 = (com.apple.android.music.commerce.activities.StoreBaseActivity) r0
            r0.toString()
            com.apple.android.music.storeapi.model.Error r1 = com.apple.android.music.storeapi.model.Error.Success
            if (r2 != r1) goto L27
            r0.g0(r2)
            goto L2a
        L27:
            r0.f0()
        L2a:
            return
    }
}
