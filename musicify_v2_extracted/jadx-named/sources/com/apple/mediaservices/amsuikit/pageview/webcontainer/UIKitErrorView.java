package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.mediaservices.amskit.webcontainers.IErrorView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.ViewRect;
import com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p151H0.C1853i;
import p368Rb.C5065k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R?\u0010\u001d\u001a\f\u0012\u0004\u0012\u00020\u000b0\u000fj\u0002`\u00152\u0010\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u000b0\u000fj\u0002`\u00158V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a*\u0004\b\u001b\u0010\u001cR+\u0010#\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!*\u0004\b\"\u0010\u001cR+\u0010'\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!*\u0004\b&\u0010\u001cR+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!*\u0004\b*\u0010\u001c¨\u0006+"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "", "title", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "Lkotlin/Function0;", "_buttonAction", "Lz0/t0;", "_buttonTitle", "_message", "_title", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "<set-?>", "getButtonAction", "()Loi/a;", "setButtonAction", "(Loi/a;)V", "getButtonAction$delegate", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)Ljava/lang/Object;", "buttonAction", "getButtonTitle", "()Ljava/lang/String;", "setButtonTitle", "(Ljava/lang/String;)V", "getButtonTitle$delegate", "buttonTitle", "getMessage", "setMessage", "getMessage$delegate", "message", "getTitle", "setTitle", "getTitle$delegate", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class UIKitErrorView extends UIKitView implements IErrorView {
    public static final int $stable = 8;
    private final InterfaceC25623t0<InterfaceC21222a<Unit>> _buttonAction;
    private final InterfaceC25623t0<String> _buttonTitle;
    private final InterfaceC25623t0<String> _message;
    private final InterfaceC25623t0<String> _title;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView$Render$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class C161281 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C161281() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(UIKitErrorView uIKitErrorView) {
            ((InterfaceC21222a) uIKitErrorView._buttonAction.getValue()).invoke();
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
            String str = (String) UIKitErrorView.this._message.getValue();
            String str2 = (String) UIKitErrorView.this._buttonTitle.getValue();
            interfaceC25604n.mo31810P(5004770);
            boolean zMo31797C = interfaceC25604n.mo31797C(UIKitErrorView.this);
            final UIKitErrorView uIKitErrorView = UIKitErrorView.this;
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.r
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return UIKitErrorView.C161281.invoke$lambda$1$lambda$0(uIKitErrorView);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            ErrorViewKt.ErrorViewContents(str, str2, null, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0, 4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitErrorView(IViewEvents events, ViewRect frame, String title) {
        super(null, frame, events, 1, null);
        C19981l.m26525g(events, "events");
        C19981l.m26525g(frame, "frame");
        C19981l.m26525g(title, "title");
        this._buttonAction = C0558f.m1093h(new C5065k(6));
        this._buttonTitle = C0558f.m1093h("");
        this._message = C0558f.m1093h("");
        this._title = C0558f.m1093h(title);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-406477025);
        RenderFrame(null, C1853i.m3073c(2044970122, true, new C161281(), interfaceC25604n), interfaceC25604n, ((i10 << 6) & 896) | 48, 1);
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public InterfaceC21222a<Unit> getButtonAction() {
        return this._buttonAction.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public String getButtonTitle() {
        return this._buttonTitle.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public String getMessage() {
        return this._message.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public String getTitle() {
        return this._title.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setButtonAction(InterfaceC21222a<Unit> interfaceC21222a) {
        C19981l.m26525g(interfaceC21222a, "<set-?>");
        this._buttonAction.setValue(interfaceC21222a);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setButtonTitle(String str) {
        C19981l.m26525g(str, "<set-?>");
        this._buttonTitle.setValue(str);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setMessage(String str) {
        C19981l.m26525g(str, "<set-?>");
        this._message.setValue(str);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setTitle(String str) {
        C19981l.m26525g(str, "<set-?>");
        this._title.setValue(str);
    }
}
