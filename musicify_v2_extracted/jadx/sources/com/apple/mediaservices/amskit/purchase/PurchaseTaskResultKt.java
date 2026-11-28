package com.apple.mediaservices.amskit.purchase;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"wrap", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PurchaseTaskResultKt {
    public static final PurchaseTaskResult wrap(com.apple.mediaservices.amskit.bindings.PurchaseTaskResult purchaseTaskResult) {
        l.g(purchaseTaskResult, "<this>");
        return new PurchaseTaskResult(purchaseTaskResult);
    }
}
