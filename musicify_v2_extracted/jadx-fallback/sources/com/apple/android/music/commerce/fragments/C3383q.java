package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3383q implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f40276b;

    public /* synthetic */ C3383q(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f40275a = r2
            r0.f40276b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r3) {
            r2 = this;
            androidx.fragment.app.o r0 = r2.f40276b
            int r2 = r2.f40275a
            switch(r2) {
                case 0: goto L1a;
                default: goto L7;
            }
        L7:
            java.util.List r3 = (java.util.List) r3
            int r2 = com.apple.android.music.library2.C3647e.f44243e
            java.lang.String r2 = "headerSectionsList"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.library2.e r0 = (com.apple.android.music.library2.C3647e) r0
            com.apple.android.music.library2.LibraryEditEpoxyController r2 = r0.f44246c
            if (r2 == 0) goto L19
            r2.setData(r3)
        L19:
            return
        L1a:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            com.apple.android.music.commerce.fragments.OffersFragment r0 = (com.apple.android.music.commerce.fragments.OffersFragment) r0
            java.lang.String r2 = r0.f40102f
            boolean r2 = r3.booleanValue()
            r3 = 1
            r1 = 0
            if (r2 == 0) goto L3a
            r0.showLoader(r1, r1)
            com.apple.android.music.common.views.CustomTextButton r2 = r0.f40104h
            if (r2 == 0) goto L32
            r2.setEnabled(r3)
        L32:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r2 = r0.n1()
            r2.getOffersToDisplay()
            goto L4b
        L3a:
            com.apple.android.music.common.views.CustomTextButton r2 = r0.f40104h
            if (r2 == 0) goto L41
            r2.setEnabled(r1)
        L41:
            r0.showLoader(r3, r1)
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r2 = r0.n1()
            r2.restartService()
        L4b:
            return
    }
}
