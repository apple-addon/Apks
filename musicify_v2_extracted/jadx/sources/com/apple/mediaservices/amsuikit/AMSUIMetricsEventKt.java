package com.apple.mediaservices.amsuikit;

import E1.M;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.metrics.MetricsEventKeys;
import gk.AbstractC5005c;
import gk.m;
import gk.y;
import gk.z;
import kotlin.Metadata;
import kotlin.Unit;
import p042bi.H;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "type", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "overlay", "Lkotlin/Function1;", "Lgk/z;", "", "builderAction", "buildPayload", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSUIMetricsEventKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final AMSAnyMap buildPayload(String str, AMSAnyMap aMSAnyMap, l<? super z, Unit> lVar) {
        z zVar = new z();
        lVar.invoke(zVar);
        M.q(zVar, MetricsEventKeys.INSTANCE.getType(), str);
        y yVarA = zVar.a();
        if (aMSAnyMap != null) {
            yVarA = new y(H.v(yVarA, m.k(AbstractC5005c.f58899d.e(AMSAnyMap.toJson$default(aMSAnyMap, null, 1, null)))));
        }
        return AMSAnyMap.INSTANCE.fromJson(yVarA.toString()).getOrThrow();
    }

    public static /* synthetic */ AMSAnyMap buildPayload$default(String str, AMSAnyMap aMSAnyMap, l lVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aMSAnyMap = null;
        }
        return buildPayload(str, aMSAnyMap, lVar);
    }
}
