package com.apple.mediaservices.amsuikit.pageview;

import com.apple.mediaservices.amsuikit.p588ui.components.AppleDialogKt;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C15997a implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53297a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f53298b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4280i f53299c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f53300d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f53301e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f53302f;

    public /* synthetic */ C15997a(Object obj, InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, int i10, int i11, int i12) {
        this.f53297a = i12;
        this.f53302f = obj;
        this.f53298b = interfaceC21222a;
        this.f53299c = interfaceC4280i;
        this.f53300d = i10;
        this.f53301e = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f53297a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                return PageViewKt.PageView$lambda$0((PageViewState) this.f53302f, this.f53298b, this.f53299c, this.f53300d, this.f53301e, interfaceC25604n, iIntValue);
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                return AppleDialogKt.AppleDialog$lambda$2((String) this.f53302f, this.f53298b, this.f53299c, this.f53300d, this.f53301e, interfaceC25604n2, iIntValue2);
        }
    }
}
