package com.apple.mediaservices.amskit.webcontainers;

import ai.C8541r;
import com.apple.mediaservices.amskit.bindings.AndroidViewUtils;
import com.apple.mediaservices.amskit.bindings.AndroidWebContainerView;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.GuaranteedTaskKt;
import com.apple.mediaservices.amskit.bindings.IViewBase;
import com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u001fH\u0016¢\u0006\u0004\b&\u0010$J\u000f\u0010'\u001a\u00020\u001fH\u0016¢\u0006\u0004\b'\u0010!J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b.\u0010+J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\t2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u000bJ\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010=\u001a\u00020<2\u0006\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u000202H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020<2\u0006\u0010;\u001a\u000202H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020<2\u0006\u0010:\u001a\u00020(H\u0016¢\u0006\u0004\bA\u0010BR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010F\u001a\u0004\bG\u0010H¨\u0006I"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebContainerViewAdaptor;", "Lcom/apple/mediaservices/amskit/bindings/AndroidWebContainerView;", "Lcom/apple/mediaservices/amskit/bindings/IViewBase;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "view", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;LNj/G;)V", "", "getAccessibilityIdentifier", "()Ljava/lang/String;", AMSStableIdentifier.COLUMN_IDENTIFIER, "", "setAccessibilityIdentifier", "(Ljava/lang/String;)V", "", "alpha", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;", "animationDuration", "setAlpha", "(DLcom/apple/mediaservices/amskit/bindings/Chrono$Milliseconds;)V", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/bindings/IViewColor;", TtmlNode.ATTR_TTS_COLOR, "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "getFrame", "()Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "", "getEdgesPropagatingSafeAreaInsetsToSubviews", "()B", "edges", "setEdgesPropagatingSafeAreaInsetsToSubviews", "(B)V", TtmlNode.TAG_STYLE, "setUserInterfaceStyle", "getUserInterfaceStyle", "Lcom/apple/mediaservices/amskit/bindings/IView;", "subview", "addSubview", "(Lcom/apple/mediaservices/amskit/bindings/IView;)V", "removeFromSuperview", "()V", "bringSubviewToFront", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "getJVMView", "()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;", "", "fromRoot", "getViewHierarchyString", "(Z)Ljava/lang/String;", "debugDescription", "Lcom/apple/mediaservices/amskit/bindings/IWindow;", "getWindow", "()Lcom/apple/mediaservices/amskit/bindings/IWindow;", "v", "animated", "Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "present", "(Lcom/apple/mediaservices/amskit/bindings/IView;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "dismiss", "(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "replace", "(Lcom/apple/mediaservices/amskit/bindings/IView;)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "getView", "()Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "LNj/G;", "getScope", "()LNj/G;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class WebContainerViewAdaptor extends AndroidWebContainerView implements IViewBase {
    private final InterfaceC4052G scope;
    private final IWebContainerView view;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor$replace$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.WebContainerViewAdaptor$replace$1", m24904f = "IWebContainerView.kt", m24905l = {79}, m24906m = "invokeSuspend")
    public static final class C159231 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: $t */
        final /* synthetic */ UnitGuaranteedTask.Completable f53230$t;

        /* JADX INFO: renamed from: $v */
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IView f53231$v;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159231(com.apple.mediaservices.amskit.bindings.IView iView, UnitGuaranteedTask.Completable completable, Continuation<? super C159231> continuation) {
            super(2, continuation);
            this.f53231$v = iView;
            this.f53230$t = completable;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebContainerViewAdaptor.this.new C159231(this.f53231$v, this.f53230$t, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                IWebContainerView view = WebContainerViewAdaptor.this.getView();
                IView iViewUnwrap = IViewKt.unwrap(this.f53231$v);
                this.label = 1;
                if (view.replace(iViewUnwrap, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            this.f53230$t.complete();
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C159231) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public WebContainerViewAdaptor(IWebContainerView view, InterfaceC4052G scope) {
        C19981l.m26525g(view, "view");
        C19981l.m26525g(scope, "scope");
        this.view = view;
        this.scope = scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void addSubview(com.apple.mediaservices.amskit.bindings.IView subview) {
        C19981l.m26525g(subview, "subview");
        addSubviewImpl(subview);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void bringSubviewToFront(com.apple.mediaservices.amskit.bindings.IView subview) {
        C19981l.m26525g(subview, "subview");
        bringSubviewToFrontImpl(subview);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public String debugDescription() {
        return debugDescriptionImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public UnitGuaranteedTask dismiss(boolean animated) {
        return dismissImpl(animated);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public String getAccessibilityIdentifier() {
        return getAccessibilityIdentifierImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IViewColor getBackgroundColor() {
        return getBackgroundColorImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getEdgesPropagatingSafeAreaInsetsToSubviews() {
        return getEdgesPropagatingSafeAreaInsetsToSubviewsImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.ViewRect getFrame() {
        return getFrameImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.AndroidWebContainerView
    public AndroidViewUtils.Wrapper getJVMView() {
        return getJVMViewImpl();
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public byte getUserInterfaceStyle() {
        return getUserInterfaceStyleImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public String getViewHierarchyString(boolean fromRoot) {
        return getViewHierarchyStringImpl(fromRoot);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public com.apple.mediaservices.amskit.bindings.IWindow getWindow() {
        return getWindowImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public UnitGuaranteedTask present(com.apple.mediaservices.amskit.bindings.IView v9, boolean animated) {
        C19981l.m26525g(v9, "v");
        return presentImpl(v9, animated);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void removeFromSuperview() {
        removeFromSuperviewImpl();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IWebContainerView
    public UnitGuaranteedTask replace(com.apple.mediaservices.amskit.bindings.IView v9) {
        C19981l.m26525g(v9, "v");
        UnitGuaranteedTask.Completable completableMake = UnitGuaranteedTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        GuaranteedTaskKt.launchCatching(interfaceC4052G, completableMake, new C159231(v9, completableMake, null));
        UnitGuaranteedTask unitGuaranteedTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(unitGuaranteedTaskTakeTask, "takeTask(...)");
        return unitGuaranteedTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAccessibilityIdentifier(String identifier) {
        C19981l.m26525g(identifier, "identifier");
        setAccessibilityIdentifierImpl(identifier);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setAlpha(double alpha, Chrono.Milliseconds animationDuration) {
        C19981l.m26525g(animationDuration, "animationDuration");
        setAlphaImpl(alpha, animationDuration);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setBackgroundColor(com.apple.mediaservices.amskit.bindings.IViewColor color) {
        C19981l.m26525g(color, "color");
        setBackgroundColorImpl(color);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setEdgesPropagatingSafeAreaInsetsToSubviews(byte edges) {
        setEdgesPropagatingSafeAreaInsetsToSubviewsImpl(edges);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IView
    public void setUserInterfaceStyle(byte style) {
        setUserInterfaceStyleImpl(style);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewBase
    public IWebContainerView getView() {
        return this.view;
    }
}
