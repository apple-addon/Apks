package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23915H1;
import p920w0.C23957N1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16116M implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53544a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53545b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53546c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f53547d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f53548e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21237p f53549f;

    public /* synthetic */ C16116M(UIKitView.Companion companion, UIKitView uIKitView, InterfaceC4280i interfaceC4280i, InterfaceC21237p interfaceC21237p, int i10) {
        this.f53546c = companion;
        this.f53547d = uIKitView;
        this.f53548e = interfaceC4280i;
        this.f53549f = interfaceC21237p;
        this.f53545b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f53544a) {
            case 0:
                return UIKitView.Companion.RenderFrame$lambda$0((UIKitView.Companion) this.f53546c, (UIKitView) this.f53547d, (InterfaceC4280i) this.f53548e, this.f53549f, this.f53545b, interfaceC25604n, num.intValue());
            default:
                num.getClass();
                int iM16738m = C13017o.m16738m(this.f53545b | 1);
                C23957N1.m30302d((InterfaceC21222a) this.f53546c, (InterfaceC6991f0) this.f53547d, (C23915H1) this.f53548e, (C1852h) this.f53549f, interfaceC25604n, iM16738m);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C16116M(InterfaceC21222a interfaceC21222a, InterfaceC6991f0 interfaceC6991f0, C23915H1 c23915h1, C1852h c1852h, int i10) {
        this.f53546c = interfaceC21222a;
        this.f53547d = interfaceC6991f0;
        this.f53548e = c23915h1;
        this.f53549f = c1852h;
        this.f53545b = i10;
    }
}
