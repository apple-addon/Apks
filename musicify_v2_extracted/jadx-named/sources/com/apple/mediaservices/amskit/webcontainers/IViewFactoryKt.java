package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AndroidViewFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;", "nativeWrapper", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewFactory;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/bindings/AndroidViewFactory;", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class IViewFactoryKt {
    public static final AndroidViewFactory nativeWrapper(IViewFactory iViewFactory, AMSKit amsKit, InterfaceC4052G scope) {
        C19981l.m26525g(iViewFactory, "<this>");
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(scope, "scope");
        return new ViewFactoryWrapper(amsKit, scope, iViewFactory);
    }
}
