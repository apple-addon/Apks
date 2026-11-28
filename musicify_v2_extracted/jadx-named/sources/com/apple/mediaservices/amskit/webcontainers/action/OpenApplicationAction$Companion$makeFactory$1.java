package com.apple.mediaservices.amskit.webcontainers.action;

import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.IWebAction;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import kotlin.Metadata;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public /* synthetic */ class OpenApplicationAction$Companion$makeFactory$1 extends C19980k implements InterfaceC21237p<AMSAnyMap, WebClientContext, Expected<IWebAction>> {
    public OpenApplicationAction$Companion$makeFactory$1(Object obj) {
        super(2, obj, OpenApplicationAction.Companion.Factory.class, "run", "run(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/Expected;", 0);
    }

    @Override // p803oi.InterfaceC21237p
    public final Expected<IWebAction> invoke(AMSAnyMap p8, WebClientContext p10) {
        C19981l.m26525g(p8, "p0");
        C19981l.m26525g(p10, "p1");
        return ((OpenApplicationAction.Companion.Factory) this.receiver).run(p8, p10);
    }
}
