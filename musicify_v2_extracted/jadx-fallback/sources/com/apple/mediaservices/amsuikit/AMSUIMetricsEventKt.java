package com.apple.mediaservices.amsuikit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "type", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "overlay", "Lkotlin/Function1;", "Lgk/z;", "", "builderAction", "buildPayload", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSUIMetricsEventKt {
    public static final /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap access$buildPayload(java.lang.String r0, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, p308oi.l r2) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = buildPayload(r0, r1, r2)
            return r0
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap buildPayload(java.lang.String r3, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4, p308oi.l<? super gk.z, kotlin.Unit> r5) {
            gk.z r0 = new gk.z
            r0.<init>()
            r5.invoke(r0)
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys r5 = com.apple.mediaservices.amskit.metrics.MetricsEventKeys.INSTANCE
            java.lang.String r5 = r5.getType()
            E1.M.q(r0, r5, r3)
            gk.y r3 = r0.a()
            if (r4 == 0) goto L31
            gk.y r5 = new gk.y
            gk.c$a r0 = gk.AbstractC5005c.f58899d
            r1 = 1
            r2 = 0
            java.lang.String r4 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.toJson$default(r4, r2, r1, r2)
            gk.l r4 = r0.e(r4)
            gk.y r4 = gk.m.k(r4)
            java.util.LinkedHashMap r3 = p042bi.H.v(r3, r4)
            r5.<init>(r3)
            r3 = r5
        L31:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap$Companion r4 = com.apple.mediaservices.amskit.datastorage.AMSAnyMap.Companion
            java.lang.String r3 = r3.toString()
            com.apple.mediaservices.amskit.bindings.Expected r3 = r4.fromJson(r3)
            java.lang.Object r3 = r3.getOrThrow()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r3
            return r3
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap buildPayload$default(java.lang.String r0, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, p308oi.l r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = buildPayload(r0, r1, r2)
            return r0
    }
}
