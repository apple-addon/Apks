package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView;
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
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p921w1.C24249H;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R$\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;", "<init>", "()V", "", "startAnimating", "stopAnimating", "Render", "(Lz0/n;I)V", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;", "activityIndicatorView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;", "Lz0/t0;", "", "doAnimate", "Lz0/t0;", "", "_message", "value", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "message", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class UIKitMessageLoadingView extends UIKitView implements IMessageLoadingView {
    public static final int $stable = 8;
    private final InterfaceC25623t0<String> _message;
    private final UIKitActivityIndicatorView activityIndicatorView;
    private final InterfaceC25623t0<Boolean> doAnimate;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView$Render$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C161321 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C161321() {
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
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((i10 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
                return;
            }
            interfaceC25604n2.mo31810P(596755399);
            if (((Boolean) UIKitMessageLoadingView.this.doAnimate.getValue()).booleanValue()) {
                final String strM6520s = C4303q.m6520s(interfaceC25604n2, C15686R.string.loading);
                C4276e.a aVar = InterfaceC4274c.a.f14533n;
                C5584e.c cVar = C5584e.f18976e;
                InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                interfaceC25604n2.mo31810P(5004770);
                boolean zMo31809O = interfaceC25604n2.mo31809O(strM6520s);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.x
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            return UIKitMessageLoadingView.C161321.invoke$lambda$1$lambda$0(strM6520s, (InterfaceC24253L) obj);
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(aVar2, false, (InterfaceC21233l) objMo31795A);
                UIKitMessageLoadingView uIKitMessageLoadingView = UIKitMessageLoadingView.this;
                C5647z c5647zM8244a = C5641x.m8244a(cVar, aVar, interfaceC25604n2, 54);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM30493b, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar3);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                uIKitMessageLoadingView.activityIndicatorView.Render(interfaceC25604n2, 0);
                String str = (String) uIKitMessageLoadingView._message.getValue();
                interfaceC25604n2.mo31810P(1089579039);
                if (str.length() > 0) {
                    C23995S5.m30325b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 262142);
                    interfaceC25604n2 = interfaceC25604n;
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31831u();
            }
            interfaceC25604n2.mo31804J();
            UIKitMessageLoadingView.this.RenderSubViews(interfaceC25604n2, 0);
        }
    }

    public UIKitMessageLoadingView() {
        super(null, null, null, 7, null);
        this.activityIndicatorView = new UIKitActivityIndicatorView();
        this.doAnimate = C0558f.m1093h(Boolean.FALSE);
        this._message = C0558f.m1093h("");
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(470193421);
        RenderFrame(null, C1853i.m3073c(-437367368, true, new C161321(), interfaceC25604n), interfaceC25604n, ((i10 << 6) & 896) | 48, 1);
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView
    public String getMessage() {
        return this._message.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView
    public void setMessage(String value) {
        C19981l.m26525g(value, "value");
        this._message.setValue(value);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView
    public void startAnimating() {
        this.doAnimate.setValue(Boolean.TRUE);
        this.activityIndicatorView.startAnimating();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView
    public void stopAnimating() {
        this.doAnimate.setValue(Boolean.FALSE);
        this.activityIndicatorView.stopAnimating();
    }
}
