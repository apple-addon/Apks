package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p610e0.InterfaceC18222g;
import p648g0.C18609o;
import p682i0.InterfaceC19036h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25557W;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16213y implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53651a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53652b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53653c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f53654d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC8529f f53655e;

    public /* synthetic */ C16213y(Object obj, Object obj2, InterfaceC8529f interfaceC8529f, int i10, int i11) {
        this.f53651a = i11;
        this.f53653c = obj;
        this.f53654d = obj2;
        this.f53655e = interfaceC8529f;
        this.f53652b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f53651a) {
            case 0:
                return UIKitNavigationBar.Render$lambda$6((UIKitNavigationBar) this.f53653c, (InterfaceC25557W) this.f53654d, (InterfaceC21233l) this.f53655e, this.f53652b, (InterfaceC25604n) obj, ((Integer) obj2).intValue());
            default:
                ((Integer) obj2).intValue();
                int iM16738m = C13017o.m16738m(this.f53652b | 1);
                C18609o.m24738c((InterfaceC18222g) this.f53653c, (InterfaceC19036h) this.f53654d, (InterfaceC21222a) this.f53655e, (InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
        }
    }
}
