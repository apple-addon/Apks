package com.apple.mediaservices.amsuikit;

import bi.C10056H;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import kotlin.Metadata;
import kotlin.Unit;
import p089E1.C0953M;
import p660gk.AbstractC18808c;
import p660gk.C18818m;
import p660gk.C18830y;
import p660gk.C18831z;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"", "type", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "overlay", "Lkotlin/Function1;", "Lgk/z;", "", "builderAction", "buildPayload", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AMSUIMetricsEventKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSAnyMap buildPayload(String str, AMSAnyMap aMSAnyMap, InterfaceC21233l<? super C18831z, Unit> interfaceC21233l) {
        C18831z c18831z = new C18831z();
        interfaceC21233l.invoke(c18831z);
        C0953M.m1676q(c18831z, MetricsEventKeys.INSTANCE.getType(), str);
        C18830y c18830yM25079a = c18831z.m25079a();
        if (aMSAnyMap != null) {
            c18830yM25079a = new C18830y(C10056H.m14327v(c18830yM25079a, C18818m.m25069k(AbstractC18808c.f60459d.m25054e(AMSAnyMap.toJson$default(aMSAnyMap, null, 1, null)))));
        }
        return AMSAnyMap.INSTANCE.fromJson(c18830yM25079a.toString()).getOrThrow();
    }

    public static /* synthetic */ AMSAnyMap buildPayload$default(String str, AMSAnyMap aMSAnyMap, InterfaceC21233l interfaceC21233l, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aMSAnyMap = null;
        }
        return buildPayload(str, aMSAnyMap, interfaceC21233l);
    }
}
