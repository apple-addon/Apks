package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.playback.C13449BR;
import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorView;
import com.apple.mediaservices.amsuikit.p588ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p151H0.C1853i;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5589f1;
import p377S.C5605l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C24218w3;
import p921w1.C24249H;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;", "<init>", "()V", "", "startAnimating", "stopAnimating", "Render", "(Lz0/n;I)V", "Lz0/t0;", "", "doAnimate", "Lz0/t0;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class UIKitActivityIndicatorView extends UIKitView implements IActivityIndicatorView {
    public static final int $stable = 8;
    private final InterfaceC25623t0<Boolean> doAnimate;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView$Render$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C161241 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C161241() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(String str, InterfaceC24253L semantics) {
            C19981l.m26525g(semantics, "$this$semantics");
            C24249H.m30468h(str, semantics);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            interfaceC25604n.mo31810P(-1062139159);
            if (((Boolean) UIKitActivityIndicatorView.this.doAnimate.getValue()).booleanValue()) {
                String strM6520s = C4303q.m6520s(interfaceC25604n, C15686R.string.loading);
                C4276e c4276e = InterfaceC4274c.a.f14524e;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                interfaceC25604n.mo31810P(5004770);
                boolean zMo31809O = interfaceC25604n.mo31809O(strM6520s);
                Object objMo31795A = interfaceC25604n.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C16184h(strM6520s, 0);
                    interfaceC25604n.mo31830t(objMo31795A);
                }
                interfaceC25604n.mo31804J();
                InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
                int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM30493b, interfaceC25604n);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n.mo31801G();
                if (interfaceC25604n.mo31817g()) {
                    interfaceC25604n.mo31802H(aVar2);
                } else {
                    interfaceC25604n.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
                C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
                C24218w3.m30442a(C5589f1.m8203n(aVar, 24), AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC25604n, 6).m32763getTintColor0d7_KjU(), 2, 0L, 0, 0.0f, interfaceC25604n, C13449BR.showMoreOptionsButton, 56);
                interfaceC25604n.mo31831u();
            }
            interfaceC25604n.mo31804J();
            UIKitActivityIndicatorView.this.RenderSubViews(interfaceC25604n, 0);
        }
    }

    public UIKitActivityIndicatorView() {
        super(null, null, null, 7, null);
        this.doAnimate = C0558f.m1093h(Boolean.FALSE);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(561247519);
        RenderFrame(null, C1853i.m3073c(1920680330, true, new C161241(), interfaceC25604n), interfaceC25604n, ((i10 << 6) & 896) | 48, 1);
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorView
    public void startAnimating() {
        this.doAnimate.setValue(Boolean.TRUE);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorView
    public void stopAnimating() {
        this.doAnimate.setValue(Boolean.FALSE);
    }
}
