package com.apple.mediaservices.amskit.webcontainers;

import ai.C8537n;
import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AndroidNavigationView;
import com.apple.mediaservices.amskit.bindings.AndroidSandboxedWebHandler;
import com.apple.mediaservices.amskit.bindings.AndroidView;
import com.apple.mediaservices.amskit.bindings.AndroidViewEvents;
import com.apple.mediaservices.amskit.bindings.AndroidViewFactory;
import com.apple.mediaservices.amskit.bindings.AndroidWebView;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedIWebSnapshotView;
import com.apple.mediaservices.amskit.bindings.IWebSnapshotViewTask;
import com.apple.mediaservices.amskit.bindings.StringSpan;
import com.apple.mediaservices.amskit.bindings.StringView;
import com.apple.mediaservices.amskit.bindings.TaskKt;
import com.apple.mediaservices.amskit.bindings.ViewAction;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1471t;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010 \u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J'\u0010.\u001a\u00020%2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J'\u00105\u001a\u0002042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020=2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010?J7\u0010H\u001a\u00020G2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u0002022\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020J2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020M2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010S\u001a\u00020R2\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bS\u0010TR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010U\u001a\u0004\bV\u0010WR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010[\u001a\u0004\b\\\u0010]¨\u0006^"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewFactoryWrapper;", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "viewFactory", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;)V", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;", RadioStation.Relationship.EVENTS, "Lcom/apple/mediaservices/amskit/bindings/AndroidView;", "makeView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/AndroidView;", "Lcom/apple/mediaservices/amskit/bindings/WebClientContext;", "webClientContext", "Lcom/apple/mediaservices/amskit/bindings/StringSpan;", "scripts", "Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;", "makeWebView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;Lcom/apple/mediaservices/amskit/bindings/StringSpan;)Lcom/apple/mediaservices/amskit/bindings/AndroidWebView;", "", "name", "Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "makeColorFromName", "(I)Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "", "r", "g", "b", CarrierLinkQueryParameters.ADAM_ID, "makeColorFromRGBA", "(BBBB)Lcom/apple/mediaservices/amskit/bindings/IViewColor;", "Lcom/apple/mediaservices/amskit/bindings/IActivityIndicatorView;", "makeActivityIndicatorView", "()Lcom/apple/mediaservices/amskit/bindings/IActivityIndicatorView;", "Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;", "makeBackBarButtonItem", "()Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;", EnumC13331b.ACTION_CONTEXT_BUTTON, "Lcom/apple/mediaservices/amskit/bindings/WebNavigationBarModel;", "navigationBar", "Lcom/apple/mediaservices/amskit/bindings/ViewAction;", "action", "makeBarButtonItem", "(Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;Lcom/apple/mediaservices/amskit/bindings/WebNavigationBarModel;Lcom/apple/mediaservices/amskit/bindings/ViewAction;)Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;", "Lcom/apple/mediaservices/amskit/bindings/ViewRect;", "frame", "", "title", "Lcom/apple/mediaservices/amskit/bindings/IErrorView;", "makeErrorView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;Lcom/apple/mediaservices/amskit/bindings/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IErrorView;", "Lcom/apple/mediaservices/amskit/bindings/IMessageLoadingView;", "makeMessageLoadingView", "()Lcom/apple/mediaservices/amskit/bindings/IMessageLoadingView;", "Lcom/apple/mediaservices/amskit/bindings/INavigationBar;", "makeNavigationBar", "()Lcom/apple/mediaservices/amskit/bindings/INavigationBar;", "Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationView;", "makeNavigationView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/AndroidNavigationView;", "Lcom/apple/mediaservices/amskit/bindings/WebAppearance;", "appearance", "scheme", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "data", "Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;", "handler", "Lcom/apple/mediaservices/amskit/bindings/ISandboxedWebView;", "makeSandboxedWebView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;Lcom/apple/mediaservices/amskit/bindings/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;)Lcom/apple/mediaservices/amskit/bindings/ISandboxedWebView;", "Lcom/apple/mediaservices/amskit/bindings/IWebCameraReaderInfoView;", "makeWebCameraReaderInfoView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/IWebCameraReaderInfoView;", "Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;", "makeWebContainerView", "(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;", "Lcom/apple/mediaservices/amskit/bindings/IWebView;", "view", "Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask;", "makeWebSnapshotView", "(Lcom/apple/mediaservices/amskit/bindings/IWebView;)Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask;", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "()Lcom/apple/mediaservices/amskit/AMSKit;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "getViewFactory", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final class ViewFactoryWrapper extends AndroidViewFactory {
    private final AMSKit amsKit;
    private final InterfaceC4052G scope;
    private final IViewFactory viewFactory;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeBarButtonItem$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class C159201 extends C19980k implements InterfaceC21222a<Unit> {
        public C159201(Object obj) {
            super(0, obj, ViewAction.class, "run", "run()V", 0);
        }

        @Override // p803oi.InterfaceC21222a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f64582a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ViewAction) this.receiver).run();
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeWebSnapshotView$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.webcontainers.ViewFactoryWrapper$makeWebSnapshotView$1", m24904f = "IViewFactory.kt", m24905l = {C13449BR.inLibrary}, m24906m = "invokeSuspend")
    public static final class C159211 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IWebSnapshotViewTask.Completable $task;
        final /* synthetic */ com.apple.mediaservices.amskit.bindings.IWebView $view;
        Object L$0;
        int label;
        final /* synthetic */ ViewFactoryWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159211(IWebSnapshotViewTask.Completable completable, ViewFactoryWrapper viewFactoryWrapper, com.apple.mediaservices.amskit.bindings.IWebView iWebView, Continuation<? super C159211> continuation) {
            super(2, continuation);
            this.$task = completable;
            this.this$0 = viewFactoryWrapper;
            this.$view = iWebView;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C159211(this.$task, this.this$0, this.$view, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            ExpectedIWebSnapshotView expectedIWebSnapshotView;
            Expected.Companion companion;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Expected.Companion companion2 = Expected.INSTANCE;
                    ViewFactoryWrapper viewFactoryWrapper = this.this$0;
                    com.apple.mediaservices.amskit.bindings.IWebView iWebView = this.$view;
                    Expected.Companion companion3 = Expected.INSTANCE;
                    IViewFactory viewFactory = viewFactoryWrapper.getViewFactory();
                    IWebView iWebViewUnwrap = IWebViewKt.unwrap(iWebView);
                    this.L$0 = companion3;
                    this.label = 1;
                    obj = viewFactory.makeWebSnapshotView(iWebViewUnwrap, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                    companion = companion3;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    companion = (Expected.Companion) this.L$0;
                    C8541r.m11034b(obj);
                }
                Expected expectedSuccess = companion.success(IWebSnapshotViewKt.nativeWrapper((IWebSnapshotView) obj));
                if (expectedSuccess instanceof Expected.Failure) {
                    expectedIWebSnapshotView = new ExpectedIWebSnapshotView(Error.INSTANCE.exceptionToError(((Expected.Failure) expectedSuccess).getException()));
                } else {
                    if (!(expectedSuccess instanceof Expected.Success)) {
                        throw new C8537n();
                    }
                    expectedIWebSnapshotView = new ExpectedIWebSnapshotView((com.apple.mediaservices.amskit.bindings.IWebSnapshotView) ((Expected.Success) expectedSuccess).getValue());
                }
            } catch (Throwable th2) {
                expectedIWebSnapshotView = new ExpectedIWebSnapshotView(Error.INSTANCE.exceptionToError(th2));
            }
            this.$task.complete(expectedIWebSnapshotView);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C159211) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public ViewFactoryWrapper(AMSKit amsKit, InterfaceC4052G scope, IViewFactory viewFactory) {
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(viewFactory, "viewFactory");
        this.amsKit = amsKit;
        this.scope = scope;
        this.viewFactory = viewFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String makeWebView$lambda$0(StringView it) {
        C19981l.m26525g(it, "it");
        return it.getString();
    }

    public final AMSKit getAmsKit() {
        return this.amsKit;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    public final IViewFactory getViewFactory() {
        return this.viewFactory;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IActivityIndicatorView makeActivityIndicatorView() {
        return IActivityIndicatorViewKt.nativeWrapper(this.viewFactory.makeActivityIndicatorView());
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IBarButtonItem makeBackBarButtonItem() {
        return IBarButtonItemKt.nativeWrapper(this.viewFactory.makeBackBarButtonItem());
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IBarButtonItem makeBarButtonItem(com.apple.mediaservices.amskit.bindings.WebButtonModel button, com.apple.mediaservices.amskit.bindings.WebNavigationBarModel navigationBar, ViewAction action) {
        C19981l.m26525g(button, "button");
        C19981l.m26525g(navigationBar, "navigationBar");
        C19981l.m26525g(action, "action");
        return IBarButtonItemKt.nativeWrapper(this.viewFactory.makeBarButtonItem(WebButtonModelKt.wrap(button), WebNavigationBarModelKt.wrap(navigationBar), new C159201(action)));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IViewColor makeColorFromName(int name) {
        IViewFactory iViewFactory = this.viewFactory;
        for (IViewColor.ColorName colorName : IViewColor.ColorName.getEntries()) {
            if (colorName.getInternal() == name) {
                return IViewColorKt.nativeWrapper(iViewFactory.makeColorFromName(colorName));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IViewColor makeColorFromRGBA(byte r10, byte g10, byte b10, byte a10) {
        return IViewColorKt.nativeWrapper(this.viewFactory.mo32671makeColorFromRGBAbW95L_I(r10, g10, b10, a10));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IErrorView makeErrorView(AndroidViewEvents events, com.apple.mediaservices.amskit.bindings.ViewRect frame, String title) {
        C19981l.m26525g(events, "events");
        C19981l.m26525g(frame, "frame");
        C19981l.m26525g(title, "title");
        return IErrorViewKt.nativeWrapper(this.viewFactory.makeErrorView(IViewEventsKt.wrap(events), ViewUnitsKt.unwrap(frame), title));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IMessageLoadingView makeMessageLoadingView() {
        return IMessageLoadingViewKt.nativeWrapper(this.viewFactory.makeMessageLoadingView());
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.INavigationBar makeNavigationBar() {
        return INavigationBarKt.nativeWrapper(this.viewFactory.makeNavigationBar());
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.ISandboxedWebView makeSandboxedWebView(AndroidViewEvents events, com.apple.mediaservices.amskit.bindings.WebAppearance appearance, String scheme, AMSAnyMapImpl data, AndroidSandboxedWebHandler handler) {
        C19981l.m26525g(events, "events");
        C19981l.m26525g(appearance, "appearance");
        C19981l.m26525g(scheme, "scheme");
        C19981l.m26525g(data, "data");
        C19981l.m26525g(handler, "handler");
        ISandboxedWebHandler iSandboxedWebHandler = new ISandboxedWebHandler(handler);
        return ISandboxedWebViewKt.nativeWrapper(this.viewFactory.makeSandboxedWebView(IViewEventsKt.wrap(events), new WebAppearance(appearance), scheme, data.wrap(), iSandboxedWebHandler));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IWebCameraReaderInfoView makeWebCameraReaderInfoView(AndroidViewEvents events) {
        C19981l.m26525g(events, "events");
        return IWebCameraReaderInfoViewKt.nativeWrapper(this.viewFactory.makeWebCameraReaderInfoView(IViewEventsKt.wrap(events)));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public com.apple.mediaservices.amskit.bindings.IWebContainerView makeWebContainerView(AndroidViewEvents events) {
        C19981l.m26525g(events, "events");
        return IWebContainerViewKt.nativeWrapper(this.viewFactory.makeWebContainerView(IViewEventsKt.wrap(events)), this.scope);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public IWebSnapshotViewTask makeWebSnapshotView(com.apple.mediaservices.amskit.bindings.IWebView view) {
        C19981l.m26525g(view, "view");
        IWebSnapshotViewTask.Completable completableMake = IWebSnapshotViewTask.Completable.make();
        InterfaceC4052G interfaceC4052G = this.scope;
        C19981l.m26522d(completableMake);
        TaskKt.launchCatching(interfaceC4052G, completableMake, new C159211(completableMake, this, view, null));
        IWebSnapshotViewTask iWebSnapshotViewTaskTakeTask = completableMake.takeTask();
        C19981l.m26524f(iWebSnapshotViewTaskTakeTask, "takeTask(...)");
        return iWebSnapshotViewTaskTakeTask;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public AndroidNavigationView makeNavigationView(AndroidViewEvents events) {
        C19981l.m26525g(events, "events");
        return INavigationViewKt.nativeWrapper(this.viewFactory.makeNavigationView(IViewEventsKt.wrap(events)), this.scope);
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public AndroidView makeView(AndroidViewEvents events) {
        C19981l.m26525g(events, "events");
        return IViewKt.viewNativeWrapper(this.viewFactory.makeView(IViewEventsKt.wrap(events)));
    }

    @Override // com.apple.mediaservices.amskit.bindings.IViewFactory
    public AndroidWebView makeWebView(AndroidViewEvents events, com.apple.mediaservices.amskit.bindings.WebClientContext webClientContext, StringSpan scripts) {
        C19981l.m26525g(events, "events");
        C19981l.m26525g(webClientContext, "webClientContext");
        C19981l.m26525g(scripts, "scripts");
        return IWebViewKt.nativeWrapper(this.viewFactory.makeWebView(IViewEventsKt.wrap(events), new WebClientContext(this.amsKit, this.scope, webClientContext), C1471t.m2521M(C1471t.m2516H(C10083v.m14430Q(scripts), new C15940a()))), this.scope);
    }
}
