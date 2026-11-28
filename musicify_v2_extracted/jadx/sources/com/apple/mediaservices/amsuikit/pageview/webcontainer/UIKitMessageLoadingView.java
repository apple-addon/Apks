package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import S.C2057e;
import S.C2099x;
import S.C2103z;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R$\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitMessageLoadingView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IMessageLoadingView;", "<init>", "()V", "", "startAnimating", "stopAnimating", "Render", "(Lz0/n;I)V", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;", "activityIndicatorView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;", "Lz0/t0;", "", "doAnimate", "Lz0/t0;", "", "_message", "value", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "message", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitMessageLoadingView extends UIKitView implements IMessageLoadingView {
    public static final int $stable = 8;
    private final InterfaceC7000t0<String> _message;
    private final UIKitActivityIndicatorView activityIndicatorView;
    private final InterfaceC7000t0<Boolean> doAnimate;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitMessageLoadingView$Render$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(String str, p447w1.L semantics) {
            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
            p447w1.H.h(str, semantics);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((i10 & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
                return;
            }
            interfaceC6988n2.P(596755399);
            if (((Boolean) UIKitMessageLoadingView.this.doAnimate.getValue()).booleanValue()) {
                final String strS = O1.q.s(interfaceC6988n2, R.string.loading);
                O0.e.a aVar = O0.c.a.f14351n;
                C2057e.c cVar = C2057e.f18735e;
                O0.i.a aVar2 = O0.i.a.f14365a;
                interfaceC6988n2.P(5004770);
                boolean zO = interfaceC6988n2.O(strS);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.x
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            return UIKitMessageLoadingView.AnonymousClass1.invoke$lambda$1$lambda$0(strS, (p447w1.L) obj);
                        }
                    };
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                O0.i iVarB = p447w1.v.b(aVar2, false, (p308oi.l) objA);
                UIKitMessageLoadingView uIKitMessageLoadingView = UIKitMessageLoadingView.this;
                C2103z c2103zA = C2099x.a(cVar, aVar, interfaceC6988n2, 54);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarB, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar3);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                uIKitMessageLoadingView.activityIndicatorView.Render(interfaceC6988n2, 0);
                String str = (String) uIKitMessageLoadingView._message.getValue();
                interfaceC6988n2.P(1089579039);
                if (str.length() > 0) {
                    S5.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 262142);
                    interfaceC6988n2 = interfaceC6988n;
                }
                interfaceC6988n2.J();
                interfaceC6988n2.u();
            }
            interfaceC6988n2.J();
            UIKitMessageLoadingView.this.RenderSubViews(interfaceC6988n2, 0);
        }
    }

    public UIKitMessageLoadingView() {
        super(null, null, null, 7, null);
        this.activityIndicatorView = new UIKitActivityIndicatorView();
        this.doAnimate = C4.f.h(Boolean.FALSE);
        this._message = C4.f.h("");
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(470193421);
        RenderFrame(null, H0.i.c(-437367368, true, new AnonymousClass1(), interfaceC6988n), interfaceC6988n, ((i10 << 6) & 896) | 48, 1);
        interfaceC6988n.J();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView
    public String getMessage() {
        return this._message.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IMessageLoadingView
    public void setMessage(String value) {
        kotlin.jvm.internal.l.g(value, "value");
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
