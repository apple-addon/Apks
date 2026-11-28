package com.apple.android.music.settings2.fragment;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4070a implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f49537b;

    public /* synthetic */ C4070a(Sa.d0 r1, int r2) {
            r0 = this;
            r2 = 0
            r0.f49536a = r2
            r0.<init>()
            r0.f49537b = r1
            return
    }

    public /* synthetic */ C4070a(android.view.textclassifier.TextClassification r2) {
            r1 = this;
            r0 = 1
            r1.f49536a = r0
            r1.<init>()
            r1.f49537b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f49536a
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            switch(r0) {
                case 0: goto L22;
                default: goto Lc;
            }
        Lc:
            r3 = 950061013(0x38a0c7d5, float:7.666616E-5)
            r2.P(r3)
            java.lang.Object r1 = r1.f49537b
            android.view.textclassifier.TextClassification r1 = (android.view.textclassifier.TextClassification) r1
            java.lang.CharSequence r1 = r1.getLabel()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r2.J()
            return r1
        L22:
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f49537b
            Sa.d0 r1 = (Sa.d0) r1
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.h(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
