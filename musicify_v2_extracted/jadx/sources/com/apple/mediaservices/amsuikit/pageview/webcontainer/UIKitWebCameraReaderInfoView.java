package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import J3.C1366x;
import K.C1565w;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.mediaservices.amskit.webcontainers.IButton;
import com.apple.mediaservices.amskit.webcontainers.ILabel;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5263g;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\rR$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;", "_bottomLink", "Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitLabel;", "_primaryLabel", "_secondaryLabel", "Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "value", "getBottomLink", "()Lcom/apple/mediaservices/amskit/webcontainers/IButton;", "setBottomLink", "(Lcom/apple/mediaservices/amskit/webcontainers/IButton;)V", "bottomLink", "Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "getPrimaryLabel", "()Lcom/apple/mediaservices/amskit/webcontainers/ILabel;", "setPrimaryLabel", "(Lcom/apple/mediaservices/amskit/webcontainers/ILabel;)V", "primaryLabel", "getSecondaryLabel", "setSecondaryLabel", "secondaryLabel", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitWebCameraReaderInfoView extends UIKitView implements IWebCameraReaderInfoView {
    public static final int $stable = 8;
    private final InterfaceC7000t0<UIKitButton> _bottomLink;
    private final InterfaceC7000t0<UIKitLabel> _primaryLabel;
    private final InterfaceC7000t0<UIKitLabel> _secondaryLabel;

    /* JADX WARN: Multi-variable type inference failed */
    public UIKitWebCameraReaderInfoView() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$2(UIKitWebCameraReaderInfoView uIKitWebCameraReaderInfoView, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        uIKitWebCameraReaderInfoView.Render(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-793229473);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c6994qI.C(this) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            TrackLifecycle(c6994qI, i11 & 14);
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            AMSUIKitTheme aMSUIKitTheme = AMSUIKitTheme.INSTANCE;
            float f10 = 16;
            O0.i iVarH = O0.h(C1565w.b(iVarD, aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme().m503getSystemBackgroundPrimary0d7_KjU(), V0.a0.f23213a), f10, 0.0f, 2);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            O0.i iVarJ = O0.j(C2062f1.e(aVar, 1.0f), 0.0f, 25, 0.0f, 0.0f, 13);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, c6994qI, 48);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarJ, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            UIKitLabelKt.m411UIKitLabelControlNvy7gAk(this._primaryLabel.getValue(), null, aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 2, false, 1, 0, null, aMSUIKitTheme.getTypography(c6994qI, 6).getLargeTitle(), c6994qI, 0, 24960, 109562);
            E1.M.c(C2062f1.f(aVar, f10), c6994qI);
            UIKitLabelKt.m411UIKitLabelControlNvy7gAk(this._secondaryLabel.getValue(), null, aMSUIKitTheme.getColorScheme(c6994qI, 6).getAppleColorScheme().m498getLabelPrimary0d7_KjU(), null, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, aMSUIKitTheme.getTypography(c6994qI, 6).getBody(), c6994qI, 0, 0, 130042);
            c6994qI = c6994qI;
            c6994qI.Y(true);
            UIKitButtonKt.UIKitButtonControl(this._bottomLink.getValue(), null, null, false, null, null, this._bottomLink.getValue().getOnClick(), c6994qI, 0, 62);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.Z
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitWebCameraReaderInfoView.Render$lambda$2(this.f52158a, i10, (InterfaceC6988n) obj, iIntValue);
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
        kotlin.jvm.internal.l.g(value, "value");
        if (!(value instanceof UIKitButton)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._bottomLink.setValue(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public void setPrimaryLabel(ILabel value) {
        kotlin.jvm.internal.l.g(value, "value");
        if (!(value instanceof UIKitLabel)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._primaryLabel.setValue(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebCameraReaderInfoView
    public void setSecondaryLabel(ILabel value) {
        kotlin.jvm.internal.l.g(value, "value");
        if (!(value instanceof UIKitLabel)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._secondaryLabel.setValue(value);
    }

    public /* synthetic */ UIKitWebCameraReaderInfoView(IViewEvents iViewEvents, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? IViewEvents.INSTANCE : iViewEvents);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebCameraReaderInfoView(IViewEvents events) {
        super(null, null, events, 3, null);
        kotlin.jvm.internal.l.g(events, "events");
        this._bottomLink = C4.f.h(new UIKitButton());
        this._primaryLabel = C4.f.h(new UIKitLabel());
        this._secondaryLabel = C4.f.h(new UIKitLabel());
    }
}
