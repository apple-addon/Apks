package com.apple.mediaservices.amsuikit.p588ui.components;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amskit.dialoghandling.DialogAction;
import java.util.List;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p930wa.C24572J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.ui.components.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C16239d implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f53687a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f53688b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f53689c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f53690d;

    public /* synthetic */ C16239d(InterfaceC4280i interfaceC4280i, int i10, List list, int i11) {
        this.f53689c = interfaceC4280i;
        this.f53688b = i10;
        this.f53690d = list;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f53687a) {
            case 0:
                int iIntValue = num.intValue();
                return AppleDialogKt.DialogActionButton$lambda$17((DialogAction) this.f53689c, (InterfaceC21222a) this.f53690d, this.f53688b, interfaceC25604n, iIntValue);
            default:
                num.getClass();
                int iM16738m = C13017o.m16738m(7);
                C24572J0.m30657a((InterfaceC4280i) this.f53689c, this.f53688b, (List) this.f53690d, interfaceC25604n, iM16738m);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C16239d(DialogAction dialogAction, InterfaceC21222a interfaceC21222a, int i10) {
        this.f53689c = dialogAction;
        this.f53690d = interfaceC21222a;
        this.f53688b = i10;
    }
}
