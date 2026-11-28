package com.apple.android.music.library.fragments;

import com.apple.android.music.profiles2.GenericProfileViewModel;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3624g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44006a;

    public /* synthetic */ C3624g(int i10) {
        this.f44006a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f44006a) {
            case 0:
                return new ArrayList();
            case 1:
                return AMSUIKitThemeKt.LocalAMSUIKitColorScheme$lambda$2();
            case 2:
                return gk.x.f58942b;
            default:
                return GenericProfileViewModel.invalidateMenuOptions_delegate$lambda$2();
        }
    }
}
