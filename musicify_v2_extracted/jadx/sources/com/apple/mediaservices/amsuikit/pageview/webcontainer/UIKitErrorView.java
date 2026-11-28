package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.mediaservices.amskit.webcontainers.IErrorView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.ViewRect;
import com.apple.mediaservices.amsuikit.pageview.sheets.ErrorViewKt;
import kotlin.Metadata;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R?\u0010\u001d\u001a\f\u0012\u0004\u0012\u00020\u000b0\u000fj\u0002`\u00152\u0010\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u000b0\u000fj\u0002`\u00158V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a*\u0004\b\u001b\u0010\u001cR+\u0010#\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!*\u0004\b\"\u0010\u001cR+\u0010'\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!*\u0004\b&\u0010\u001cR+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!*\u0004\b*\u0010\u001c¨\u0006+"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IErrorView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "frame", "", "title", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;Ljava/lang/String;)V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "Lkotlin/Function0;", "_buttonAction", "Lz0/t0;", "_buttonTitle", "_message", "_title", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAction;", "<set-?>", "getButtonAction", "()Loi/a;", "setButtonAction", "(Loi/a;)V", "getButtonAction$delegate", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitErrorView;)Ljava/lang/Object;", "buttonAction", "getButtonTitle", "()Ljava/lang/String;", "setButtonTitle", "(Ljava/lang/String;)V", "getButtonTitle$delegate", "buttonTitle", "getMessage", "setMessage", "getMessage$delegate", "message", "getTitle", "setTitle", "getTitle$delegate", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitErrorView extends UIKitView implements IErrorView {
    public static final int $stable = 8;
    private final InterfaceC7000t0<p308oi.a<Unit>> _buttonAction;
    private final InterfaceC7000t0<String> _buttonTitle;
    private final InterfaceC7000t0<String> _message;
    private final InterfaceC7000t0<String> _title;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitErrorView$Render$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(UIKitErrorView uIKitErrorView) {
            ((p308oi.a) uIKitErrorView._buttonAction.getValue()).invoke();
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
            String str = (String) UIKitErrorView.this._message.getValue();
            String str2 = (String) UIKitErrorView.this._buttonTitle.getValue();
            interfaceC6988n.P(5004770);
            boolean zC = interfaceC6988n.C(UIKitErrorView.this);
            final UIKitErrorView uIKitErrorView = UIKitErrorView.this;
            Object objA = interfaceC6988n.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.r
                    @Override // p308oi.a
                    public final Object invoke() {
                        return UIKitErrorView.AnonymousClass1.invoke$lambda$1$lambda$0(uIKitErrorView);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            ErrorViewKt.ErrorViewContents(str, str2, null, (p308oi.a) objA, interfaceC6988n, 0, 4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitErrorView(IViewEvents events, ViewRect frame, String title) {
        super(null, frame, events, 1, null);
        kotlin.jvm.internal.l.g(events, "events");
        kotlin.jvm.internal.l.g(frame, "frame");
        kotlin.jvm.internal.l.g(title, "title");
        this._buttonAction = C4.f.h(new Rb.k(6));
        this._buttonTitle = C4.f.h("");
        this._message = C4.f.h("");
        this._title = C4.f.h(title);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-406477025);
        RenderFrame(null, H0.i.c(2044970122, true, new AnonymousClass1(), interfaceC6988n), interfaceC6988n, ((i10 << 6) & 896) | 48, 1);
        interfaceC6988n.J();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public p308oi.a<Unit> getButtonAction() {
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
    public void setButtonAction(p308oi.a<Unit> aVar) {
        kotlin.jvm.internal.l.g(aVar, "<set-?>");
        this._buttonAction.setValue(aVar);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setButtonTitle(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this._buttonTitle.setValue(str);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setMessage(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this._message.setValue(str);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IErrorView
    public void setTitle(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this._title.setValue(str);
    }
}
