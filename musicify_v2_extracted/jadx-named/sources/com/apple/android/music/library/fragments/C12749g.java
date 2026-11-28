package com.apple.android.music.library.fragments;

import com.apple.android.music.profiles2.GenericProfileViewModel;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitThemeKt;
import java.util.ArrayList;
import p660gk.C18829x;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12749g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45232a;

    public /* synthetic */ C12749g(int i10) {
        this.f45232a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f45232a) {
            case 0:
                return new ArrayList();
            case 1:
                return AMSUIKitThemeKt.LocalAMSUIKitColorScheme$lambda$2();
            case 2:
                return C18829x.f60502b;
            default:
                return GenericProfileViewModel.invalidateMenuOptions_delegate$lambda$2();
        }
    }
}
