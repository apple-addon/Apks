package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3624g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44006a;

    public /* synthetic */ C3624g(int r1) {
            r0 = this;
            r0.f44006a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f44006a
            switch(r0) {
                case 0: goto L12;
                case 1: goto Ld;
                case 2: goto La;
                default: goto L5;
            }
        L5:
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.profiles2.GenericProfileViewModel.b()
            return r0
        La:
            dk.f r0 = gk.x.f58942b
            return r0
        Ld:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUiKitColorScheme r0 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.d()
            return r0
        L12:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }
}
