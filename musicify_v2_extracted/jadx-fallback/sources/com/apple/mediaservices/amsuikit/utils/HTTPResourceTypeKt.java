package com.apple.mediaservices.amsuikit.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"extractResourceType", "Lcom/apple/mediaservices/amsuikit/utils/HTTPResourceType;", "response", "Lcom/apple/mediaservices/amskit/network/HTTPResponse;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HTTPResourceTypeKt {
    public static /* synthetic */ kotlin.Pair a(java.lang.String r0) {
            kotlin.Pair r0 = extractResourceType$lambda$2(r0)
            return r0
    }

    public static final com.apple.mediaservices.amsuikit.utils.HTTPResourceType extractResourceType(com.apple.mediaservices.amskit.network.HTTPResponse r5) {
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "content-type"
            Fj.i r5 = r5.getHeader(r0)
            java.lang.Object r5 = Fj.t.E(r5)
            java.lang.String r5 = (java.lang.String) r5
            r0 = 0
            if (r5 != 0) goto L1a
            com.apple.mediaservices.amsuikit.utils.HTTPResourceType r5 = new com.apple.mediaservices.amsuikit.utils.HTTPResourceType
            r5.<init>(r0, r0)
            return r5
        L1a:
            java.lang.String r1 = ";"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 6
            java.util.List r5 = Gj.A.a0(r5, r1, r2)
            r1 = 0
            java.lang.Object r1 = p042bi.v.e0(r1, r5)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            bi.u r5 = p042bi.v.Q(r5)
            r2 = 1
            Fj.i r5 = Fj.t.A(r5, r2)
            S.z1 r2 = new S.z1
            r3 = 5
            r2.<init>(r3)
            Fj.e r5 = Fj.t.I(r5, r2)
            Fj.e$a r2 = new Fj.e$a
            r2.<init>(r5)
        L46:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L60
            java.lang.Object r5 = r2.next()
            r3 = r5
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r3 = r3.getFirst()
            java.lang.String r4 = "charset"
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L46
            goto L61
        L60:
            r5 = r0
        L61:
            kotlin.Pair r5 = (kotlin.Pair) r5
            if (r5 == 0) goto L6c
            java.lang.Object r5 = r5.getSecond()
            r0 = r5
            java.lang.String r0 = (java.lang.String) r0
        L6c:
            com.apple.mediaservices.amsuikit.utils.HTTPResourceType r5 = new com.apple.mediaservices.amsuikit.utils.HTTPResourceType
            r5.<init>(r1, r0)
            return r5
    }

    private static final kotlin.Pair extractResourceType$lambda$2(java.lang.String r3) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "="
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 6
            java.util.List r3 = Gj.A.a0(r3, r0, r1)
            int r0 = r3.size()
            if (r0 <= 0) goto L40
            r0 = 0
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.CharSequence r0 = Gj.A.k0(r0)
            java.lang.String r0 = r0.toString()
            int r1 = r3.size()
            r2 = 1
            if (r2 >= r1) goto L40
            java.lang.Object r3 = r3.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.CharSequence r3 = Gj.A.k0(r3)
            java.lang.String r3 = r3.toString()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r3)
            return r1
        L40:
            r3 = 0
            return r3
    }
}
