package com.apple.android.music.player2;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorViewPreviewKt;
import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13993u implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48756a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f48757b;

    public /* synthetic */ C13993u(int i10) {
        this.f48757b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f48756a) {
            case 0:
                num.getClass();
                C13995v.m17558a(this.f48757b, interfaceC25604n, C13017o.m16738m(1));
                return Unit.f64582a;
            default:
                return UIKitActivityIndicatorViewPreviewKt.ActivityIndicatorStatesPreview$lambda$0(this.f48757b, interfaceC25604n, num.intValue());
        }
    }
}
