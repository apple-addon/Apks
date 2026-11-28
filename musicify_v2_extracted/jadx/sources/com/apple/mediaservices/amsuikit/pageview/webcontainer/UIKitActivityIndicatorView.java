package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import S.C2062f1;
import S.C2076l;
import com.apple.android.music.playback.BR;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amskit.webcontainers.IActivityIndicatorView;
import com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTheme;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.C6522w3;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitActivityIndicatorView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IActivityIndicatorView;", "<init>", "()V", "", "startAnimating", "stopAnimating", "Render", "(Lz0/n;I)V", "Lz0/t0;", "", "doAnimate", "Lz0/t0;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitActivityIndicatorView extends UIKitView implements IActivityIndicatorView {
    public static final int $stable = 8;
    private final InterfaceC7000t0<Boolean> doAnimate;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitActivityIndicatorView$Render$1, reason: invalid class name */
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
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            interfaceC6988n.P(-1062139159);
            if (((Boolean) UIKitActivityIndicatorView.this.doAnimate.getValue()).booleanValue()) {
                String strS = O1.q.s(interfaceC6988n, R.string.loading);
                O0.e eVar = O0.c.a.f14343e;
                O0.i.a aVar = O0.i.a.f14365a;
                interfaceC6988n.P(5004770);
                boolean zO = interfaceC6988n.O(strS);
                Object objA = interfaceC6988n.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C4317h(strS, 0);
                    interfaceC6988n.t(objA);
                }
                interfaceC6988n.J();
                O0.i iVarB = p447w1.v.b(aVar, false, (p308oi.l) objA);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
                int iHashCode = Long.hashCode(interfaceC6988n.m());
                J0 j0Q = interfaceC6988n.q();
                O0.i iVarC = O0.h.c(iVarB, interfaceC6988n);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n.G();
                if (interfaceC6988n.g()) {
                    interfaceC6988n.H(aVar2);
                } else {
                    interfaceC6988n.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
                H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
                C6522w3.a(C2062f1.n(aVar, 24), AMSUIKitTheme.INSTANCE.getColorScheme(interfaceC6988n, 6).m458getTintColor0d7_KjU(), 2, 0L, 0, 0.0f, interfaceC6988n, BR.showMoreOptionsButton, 56);
                interfaceC6988n.u();
            }
            interfaceC6988n.J();
            UIKitActivityIndicatorView.this.RenderSubViews(interfaceC6988n, 0);
        }
    }

    public UIKitActivityIndicatorView() {
        super(null, null, null, 7, null);
        this.doAnimate = C4.f.h(Boolean.FALSE);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(561247519);
        RenderFrame(null, H0.i.c(1920680330, true, new AnonymousClass1(), interfaceC6988n), interfaceC6988n, ((i10 << 6) & 896) | 48, 1);
        interfaceC6988n.J();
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
