package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.mediaservices.amskit.webcontainers.IButton;
import com.apple.mediaservices.amskit.webcontainers.ILabel;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p089E1.C0953M;
import p195J3.C2533x;
import p212K.C3058w;
import p214K1.C3076h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p438V0.C6981a0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006!"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;", "_bottomLink", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;", "_primaryLabel", "_secondaryLabel", "Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "value", "getBottomLink", "()Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "setBottomLink", "(Lcom/apple/mediaservices/amskit/webcontainers/IButton;)V", "bottomLink", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "getPrimaryLabel", "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "setPrimaryLabel", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel;)V", "primaryLabel", "getSecondaryLabel", "setSecondaryLabel", "secondaryLabel", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitWebCameraReaderInfoView extends UIKitView implements IWebCameraReaderInfoView {
    public static final int $stable = 8;
    private final InterfaceC25623t0<UIKitButton> _bottomLink;
    private final InterfaceC25623t0<UIKitLabel> _primaryLabel;
    private final InterfaceC25623t0<UIKitLabel> _secondaryLabel;

    /* JADX WARN: Multi-variable type inference failed */
    public UIKitWebCameraReaderInfoView() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$2(UIKitWebCameraReaderInfoView uIKitWebCameraReaderInfoView, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitWebCameraReaderInfoView.Render(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-793229473);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31797C(this) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            TrackLifecycle(c25613qMo31819i, i11 & 14);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            float f10 = 16;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C3058w.m4886b(interfaceC4280iM8193d, aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32808getSystemBackgroundPrimary0d7_KjU(), C6981a0.f23513a), f10, 0.0f, 2);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, 25, 0.0f, 0.0f, 13);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            UIKitLabelKt.m32716UIKitLabelControlNvy7gAk(this._primaryLabel.getValue(), null, aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 2, false, 1, 0, null, aMSUIKitTheme.getTypography(c25613qMo31819i, 6).getLargeTitle(), c25613qMo31819i, 0, 24960, 109562);
            C0953M.m1662c(C5589f1.m8195f(aVar, f10), c25613qMo31819i);
            UIKitLabelKt.m32716UIKitLabelControlNvy7gAk(this._secondaryLabel.getValue(), null, aMSUIKitTheme.getColorScheme(c25613qMo31819i, 6).getAppleColorScheme().m32803getLabelPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c25613qMo31819i, 6).getBody(), c25613qMo31819i, 0, 0, 130042);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
            UIKitButtonKt.UIKitButtonControl(this._bottomLink.getValue(), null, null, false, null, null, this._bottomLink.getValue().getOnClick(), c25613qMo31819i, 0, 62);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.Z
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitWebCameraReaderInfoView.Render$lambda$2(this.f53571a, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public IButton getBottomLink() {
        return this._bottomLink.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public ILabel getPrimaryLabel() {
        return this._primaryLabel.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public ILabel getSecondaryLabel() {
        return this._secondaryLabel.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public void setBottomLink(IButton value) {
        C19981l.m26525g(value, "value");
        if (!(value instanceof UIKitButton)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._bottomLink.setValue(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public void setPrimaryLabel(ILabel value) {
        C19981l.m26525g(value, "value");
        if (!(value instanceof UIKitLabel)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._primaryLabel.setValue(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public void setSecondaryLabel(ILabel value) {
        C19981l.m26525g(value, "value");
        if (!(value instanceof UIKitLabel)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._secondaryLabel.setValue(value);
    }

    public /* synthetic */ UIKitWebCameraReaderInfoView(IViewEvents iViewEvents, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? IViewEvents.INSTANCE : iViewEvents);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebCameraReaderInfoView(IViewEvents events) {
        super(null, null, events, 3, null);
        C19981l.m26525g(events, "events");
        this._bottomLink = C0558f.m1093h(new UIKitButton());
        this._primaryLabel = C0558f.m1093h(new UIKitLabel());
        this._secondaryLabel = C0558f.m1093h(new UIKitLabel());
    }
}
