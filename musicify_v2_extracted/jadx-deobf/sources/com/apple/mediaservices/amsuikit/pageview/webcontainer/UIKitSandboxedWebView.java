package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8538o;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.ISandboxedWebHandler;
import com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.WebAppearance;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0017\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R+\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR/\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"*\u0004\b#\u0010$R+\u0010*\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(*\u0004\b)\u0010$R+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00078V@VX\u0096\u008e\u0002¢\u0006\u0012\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(*\u0004\b-\u0010$¨\u0006."}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitSandboxedWebView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;", "appearance", "", "scheme", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "data", "Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "handler", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;Lcom/apple/mediaservices/amskit/webcontainers/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)V", "", "Render", "(Lz0/n;I)V", "Lz0/t0;", "_handler", "Lz0/t0;", "_logKey", "_scheme", "", "<set-?>", "topInset$delegate", "getTopInset", "()D", "setTopInset", "(D)V", "topInset", "getHandler", "()Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;", "setHandler", "(Lcom/apple/mediaservices/amskit/webcontainers/ISandboxedWebHandler;)V", "getHandler$delegate", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitSandboxedWebView;)Ljava/lang/Object;", "getLogKey", "()Ljava/lang/String;", "setLogKey", "(Ljava/lang/String;)V", "getLogKey$delegate", "logKey", "getScheme", "setScheme", "getScheme$delegate", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class UIKitSandboxedWebView extends UIKitView implements ISandboxedWebView {
    public static final int $stable = 8;
    private final InterfaceC25623t0<ISandboxedWebHandler> _handler;
    private final InterfaceC25623t0<String> _logKey;
    private final InterfaceC25623t0<String> _scheme;

    /* JADX INFO: renamed from: topInset$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 topInset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitSandboxedWebView(IViewEvents events, WebAppearance appearance, String scheme, AMSAnyMap data, ISandboxedWebHandler handler) {
        super(null, null, events, 3, null);
        C19981l.m26525g(events, "events");
        C19981l.m26525g(appearance, "appearance");
        C19981l.m26525g(scheme, "scheme");
        C19981l.m26525g(data, "data");
        C19981l.m26525g(handler, "handler");
        this._handler = C0558f.m1093h(handler);
        this._logKey = C0558f.m1093h("");
        this._scheme = C0558f.m1093h(scheme);
        this.topInset = C0558f.m1093h(Double.valueOf(0.0d));
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(797114011);
        throw new C8538o("An operation is not implemented: Implement UIKitSandboxedWebView");
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public ISandboxedWebHandler getHandler() {
        return this._handler.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public String getLogKey() {
        return this._logKey.getValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public String getScheme() {
        return this._scheme.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public double getTopInset() {
        return ((Number) this.topInset.getValue()).doubleValue();
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public void setHandler(ISandboxedWebHandler iSandboxedWebHandler) {
        this._handler.setValue(iSandboxedWebHandler);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public void setLogKey(String str) {
        C19981l.m26525g(str, "<set-?>");
        this._logKey.setValue(str);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public void setScheme(String str) {
        C19981l.m26525g(str, "<set-?>");
        this._scheme.setValue(str);
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.ISandboxedWebView
    public void setTopInset(double d10) {
        this.topInset.setValue(Double.valueOf(d10));
    }
}
