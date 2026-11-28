package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.StringView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p279N5.C3874b0;
import p292Nj.InterfaceC4052G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B3\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0004\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "", "Lcom/apple/mediaservices/amskit/bindings/WebAppearance;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebAppearance;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "viewFactory", "", "clientHandlesDismissability", "(Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Z)V", "", "name", "", "updateBackgroundColor", "(Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/bindings/WebAppearance;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebAppearance;", "value", "getBackgroundColor", "()Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;", "setBackgroundColor", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewColor;)V", "getClientHandlesDismissability", "()Z", "setClientHandlesDismissability", "(Z)V", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebAppearance {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.WebAppearance internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "viewFactory", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "makeDefault", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "makeTableView", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final WebAppearance makeDefault(IViewFactory viewFactory, AMSKit amsKit, InterfaceC4052G scope) {
            C19981l.m26525g(viewFactory, "viewFactory");
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(scope, "scope");
            com.apple.mediaservices.amskit.bindings.WebAppearance webAppearanceMakeDefault = com.apple.mediaservices.amskit.bindings.WebAppearance.makeDefault(IViewFactoryKt.nativeWrapper(viewFactory, amsKit, scope));
            C19981l.m26524f(webAppearanceMakeDefault, "makeDefault(...)");
            return WebAppearanceKt.wrap(webAppearanceMakeDefault);
        }

        public final WebAppearance makeTableView(IViewFactory viewFactory, AMSKit amsKit, InterfaceC4052G scope) {
            C19981l.m26525g(viewFactory, "viewFactory");
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(scope, "scope");
            com.apple.mediaservices.amskit.bindings.WebAppearance webAppearanceMakeTableView = com.apple.mediaservices.amskit.bindings.WebAppearance.makeTableView(IViewFactoryKt.nativeWrapper(viewFactory, amsKit, scope));
            C19981l.m26524f(webAppearanceMakeTableView, "makeTableView(...)");
            return WebAppearanceKt.wrap(webAppearanceMakeTableView);
        }

        private Companion() {
        }
    }

    public WebAppearance(com.apple.mediaservices.amskit.bindings.WebAppearance internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final IViewColor getBackgroundColor() {
        com.apple.mediaservices.amskit.bindings.IViewColor backgroundColor = this.internal.getBackgroundColor();
        C19981l.m26524f(backgroundColor, "getBackgroundColor(...)");
        return IViewColorKt.unwrap(backgroundColor);
    }

    public final boolean getClientHandlesDismissability() {
        return this.internal.getClientHandlesDismissability();
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.WebAppearance getInternal() {
        return this.internal;
    }

    public final void setBackgroundColor(IViewColor value) {
        C19981l.m26525g(value, "value");
        this.internal.setBackgroundColor(IViewColorKt.nativeWrapper(value));
    }

    public final void setClientHandlesDismissability(boolean z10) {
        this.internal.setClientHandlesDismissability(z10);
    }

    public final void updateBackgroundColor(String name) throws Exception {
        C19981l.m26525g(name, "name");
        StringView.Companion companion = StringView.INSTANCE;
        BytePointer bytePointer = new BytePointer(name);
        try {
            StringView stringView = new StringView(bytePointer, name.length(), null);
            try {
                this.internal.updateBackgroundColor(stringView);
                Unit unit = Unit.f64582a;
                stringView.close();
                bytePointer.close();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(stringView, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C3874b0.m5957b(bytePointer, th4);
                throw th5;
            }
        }
    }

    public /* synthetic */ WebAppearance(AMSKit aMSKit, InterfaceC4052G interfaceC4052G, IViewColor iViewColor, IViewFactory iViewFactory, boolean z10, int i10, C19976g c19976g) {
        this(aMSKit, interfaceC4052G, iViewColor, iViewFactory, (i10 & 16) != 0 ? false : z10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WebAppearance(AMSKit amsKit, InterfaceC4052G scope, IViewColor backgroundColor, IViewFactory viewFactory, boolean z10) {
        this(new com.apple.mediaservices.amskit.bindings.WebAppearance(IViewColorKt.nativeWrapper(backgroundColor), IViewFactoryKt.nativeWrapper(viewFactory, amsKit, scope), z10));
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(backgroundColor, "backgroundColor");
        C19981l.m26525g(viewFactory, "viewFactory");
    }
}
