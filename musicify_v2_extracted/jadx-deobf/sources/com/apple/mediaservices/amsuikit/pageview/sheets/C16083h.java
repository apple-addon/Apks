package com.apple.mediaservices.amsuikit.pageview.sheets;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C24116i6;
import p941x0.C24784K;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.sheets.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16083h implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53440a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53441b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53442c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f53443d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC8529f f53444e;

    public /* synthetic */ C16083h(String str, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i10) {
        this.f53442c = str;
        this.f53443d = interfaceC21222a;
        this.f53444e = interfaceC21222a2;
        this.f53441b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f53440a) {
            case 0:
                return ErrorViewKt.ErrorView$lambda$3((String) this.f53442c, (InterfaceC21222a) this.f53443d, (InterfaceC21222a) this.f53444e, this.f53441b, (InterfaceC25604n) obj, ((Integer) obj2).intValue());
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f53441b | 1);
                C1852h c1852h = (C1852h) this.f53444e;
                C24784K.m30862c((C24116i6) this.f53442c, (InterfaceC25623t0) this.f53443d, c1852h, (InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C16083h(C24116i6 c24116i6, InterfaceC25623t0 interfaceC25623t0, C1852h c1852h, int i10) {
        this.f53442c = c24116i6;
        this.f53443d = interfaceC25623t0;
        this.f53444e = c1852h;
        this.f53441b = i10;
    }
}
