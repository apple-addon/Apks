package com.apple.mediaservices.amskit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a>\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001aI\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000f*\n\u0010\u0011\"\u00020\u00102\u00020\u0010\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "errorMessage", "errorChain", "", "cause", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "userInfo", "Lcom/apple/mediaservices/amskit/AMSException;", "makeException", "(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amskit/AMSException;", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapBuilder;", "", "userInfoBuilder", "(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Loi/l;)Lcom/apple/mediaservices/amskit/AMSException;", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSErrorCategory", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSErrorCodeKt {
    public static final com.apple.mediaservices.amskit.AMSException makeException(com.apple.mediaservices.amskit.AMSErrorCode r7, java.lang.String r8, java.lang.String r9, java.lang.Throwable r10, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r11) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "errorChain"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    public static final com.apple.mediaservices.amskit.AMSException makeException(com.apple.mediaservices.amskit.AMSErrorCode r7, java.lang.String r8, java.lang.String r9, java.lang.Throwable r10, p308oi.l<? super com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder, kotlin.Unit> r11) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "errorChain"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "userInfoBuilder"
            kotlin.jvm.internal.l.g(r11, r0)
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r0 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder
            r0.<init>()
            r11.invoke(r0)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r6 = r0.build()
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.AMSException makeException$default(com.apple.mediaservices.amskit.AMSErrorCode r6, java.lang.String r7, java.lang.String r8, java.lang.Throwable r9, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r10, int r11, java.lang.Object r12) {
            r12 = r11 & 2
            if (r12 == 0) goto L6
            java.lang.String r8 = ""
        L6:
            r3 = r8
            r8 = r11 & 4
            r12 = 0
            if (r8 == 0) goto Le
            r4 = r12
            goto Lf
        Le:
            r4 = r9
        Lf:
            r8 = r11 & 8
            if (r8 == 0) goto L15
            r5 = r12
            goto L16
        L15:
            r5 = r10
        L16:
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.l.g(r6, r8)
            java.lang.String r8 = "errorMessage"
            kotlin.jvm.internal.l.g(r7, r8)
            java.lang.String r8 = "errorChain"
            kotlin.jvm.internal.l.g(r3, r8)
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            r1 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.AMSException makeException$default(com.apple.mediaservices.amskit.AMSErrorCode r6, java.lang.String r7, java.lang.String r8, java.lang.Throwable r9, p308oi.l r10, int r11, java.lang.Object r12) {
            r12 = r11 & 2
            if (r12 == 0) goto L6
            java.lang.String r8 = ""
        L6:
            r3 = r8
            r8 = r11 & 4
            if (r8 == 0) goto Lc
            r9 = 0
        Lc:
            r4 = r9
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.l.g(r6, r8)
            java.lang.String r8 = "errorMessage"
            kotlin.jvm.internal.l.g(r7, r8)
            java.lang.String r8 = "errorChain"
            kotlin.jvm.internal.l.g(r3, r8)
            java.lang.String r8 = "userInfoBuilder"
            kotlin.jvm.internal.l.g(r10, r8)
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder r8 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapBuilder
            r8.<init>()
            r10.invoke(r8)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5 = r8.build()
            r1 = r6
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
