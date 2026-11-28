package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import p478X0.InterfaceC7566c;
import p498Y0.C7880e;
import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16184h implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53592a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f53593b;

    public /* synthetic */ C16184h(Object obj, int i10) {
        this.f53592a = i10;
        this.f53593b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = this.f53592a;
        Object obj2 = this.f53593b;
        switch (i10) {
            case 0:
                return UIKitActivityIndicatorView.C161241.invoke$lambda$1$lambda$0((String) obj2, (InterfaceC24253L) obj);
            default:
                return UIKitWebView.C161532.invoke$lambda$3$lambda$2((C7880e) obj2, (InterfaceC7566c) obj);
        }
    }
}
