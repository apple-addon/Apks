package com.apple.mediaservices.amsuikit.p588ui.components;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amskit.dialoghandling.DialogAction;
import kotlin.Unit;
import la.C20223c;
import la.C20274p0;
import mh.C20704w;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16236a implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53676a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53677b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53678c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f53679d;

    public /* synthetic */ C16236a(int i10, int i11, Object obj, Object obj2) {
        this.f53676a = i11;
        this.f53678c = obj;
        this.f53679d = obj2;
        this.f53677b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f53676a) {
            case 0:
                int iIntValue = num.intValue();
                return AppleDialogKt.DialogActionButton$lambda$14((DialogAction) this.f53678c, (InterfaceC21222a) this.f53679d, this.f53677b, interfaceC25604n, iIntValue);
            default:
                num.intValue();
                C20274p0.m26759b((C20704w) this.f53678c, (C20223c) this.f53679d, interfaceC25604n, C13017o.m16738m(this.f53677b | 1));
                return Unit.f64582a;
        }
    }
}
