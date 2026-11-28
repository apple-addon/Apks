package com.apple.android.music.commerce.fragments;

/* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3370d implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f40238b;

    public /* synthetic */ C3370d(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
            r0 = this;
            r0.f40237a = r2
            r0.f40238b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r3) {
            r2 = this;
            androidx.fragment.app.o r0 = r2.f40238b
            int r2 = r2.f40237a
            switch(r2) {
                case 0: goto L2e;
                default: goto L7;
            }
        L7:
            kotlin.Unit r3 = (kotlin.Unit) r3
            int r2 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            r3 = 2132018911(0x7f1406df, float:1.9676142E38)
            java.lang.String r2 = r2.getString(r3)
            com.apple.android.music.library3.LibraryComposeContentFragment$o r3 = new com.apple.android.music.library3.LibraryComposeContentFragment$o
            r3.<init>(r2)
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = (com.apple.android.music.library3.LibraryComposeContentFragment) r0
            com.apple.android.music.common.t0 r2 = r0.f44384M
            if (r2 == 0) goto L2d
            r0 = 0
            r1 = 0
            r2.s(r1, r0, r3)
        L2d:
            return
        L2e:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r0 = (com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment) r0
            java.lang.String r2 = r0.f40071M
            boolean r2 = r3.booleanValue()
            if (r2 == 0) goto L46
            r0.r1()
            com.apple.android.music.common.views.CustomTextButton r2 = r0.f40072Q
            if (r2 == 0) goto L4a
            r3 = 1
            r2.setEnabled(r3)
            goto L4a
        L46:
            r2 = 3
            com.apple.android.music.commerce.fragments.AbstractC3382p.d1(r0, r2)
        L4a:
            return
    }
}
