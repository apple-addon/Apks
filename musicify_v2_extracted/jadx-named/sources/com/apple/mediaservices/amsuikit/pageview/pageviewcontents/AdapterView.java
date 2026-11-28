package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/AdapterView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lkotlin/Function1;", "", "", "onClose", "<init>", "(Loi/l;)V", "animated", "dismiss", "(Z)V", "Render", "(Lz0/n;I)V", "Loi/l;", "getOnClose", "()Loi/l;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class AdapterView extends UIKitView {
    private final InterfaceC21233l<Boolean, Unit> onClose;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdapterView(InterfaceC21233l<? super Boolean, Unit> onClose) {
        super(null, null, null, 7, null);
        C19981l.m26525g(onClose, "onClose");
        this.onClose = onClose;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$0(AdapterView adapterView, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        adapterView.Render(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1222317381);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            UIKitView.PresentedView value = getPresentedView$AMSUIKit_release().getValue();
            UIKitView view = value != null ? value.getView() : null;
            if (view != null) {
                view.Render(c25613qMo31819i, 0);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.a
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return AdapterView.Render$lambda$0(this.f53374a, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView, com.apple.mediaservices.amskit.webcontainers.IView
    public void dismiss(boolean animated) {
        this.onClose.invoke(Boolean.valueOf(animated));
    }

    public final InterfaceC21233l<Boolean, Unit> getOnClose() {
        return this.onClose;
    }
}
