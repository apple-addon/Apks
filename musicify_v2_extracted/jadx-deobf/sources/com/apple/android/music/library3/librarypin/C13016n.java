package com.apple.android.music.library3.librarypin;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitButton;
import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13016n implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45952a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f45953b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f45954c;

    public /* synthetic */ C13016n(int i10, int i11, Object obj) {
        this.f45952a = i11;
        this.f45954c = obj;
        this.f45953b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f45952a) {
            case 0:
                num.intValue();
                LibraryPinKt.m16711a((MediaEntity) this.f45954c, interfaceC25604n, C13017o.m16738m(this.f45953b | 1));
                return Unit.f64582a;
            default:
                return UIKitButton.Render$lambda$1((UIKitButton) this.f45954c, this.f45953b, interfaceC25604n, num.intValue());
        }
    }
}
