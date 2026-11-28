package com.apple.mediaservices.amskit.channellinking;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B9\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r¢\u0006\u0004\b\u0004\u0010\u000eJ\b\u0010\u0019\u001a\u00020\u0007H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;)V", "channelCustomerId", "", "linkParams", "productCode", "response", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "supplementaryFields", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/util/Set;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/ChannelLinkResult;", "getChannelCustomerId", "()Ljava/lang/String;", "getLinkParams", "getProductCode", "getResponse", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getSupplementaryFields", "()Ljava/util/Set;", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelLinkResult {
    private final com.apple.mediaservices.amskit.bindings.ChannelLinkResult internal;

    public ChannelLinkResult(com.apple.mediaservices.amskit.bindings.ChannelLinkResult r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public ChannelLinkResult(java.lang.String r7, java.lang.String r8, java.lang.String r9, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r10, java.util.Set<java.lang.String> r11) {
            r6 = this;
            java.lang.String r0 = "linkParams"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "productCode"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "response"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "supplementaryFields"
            kotlin.jvm.internal.l.g(r11, r0)
            com.apple.mediaservices.amskit.bindings.ExpectedChannelLinkParams r8 = com.apple.mediaservices.amskit.bindings.ChannelLinkParams.make(r8)
            com.apple.mediaservices.amskit.bindings.Expected r8 = r8.toExpected()
            java.lang.Object r8 = r8.getOrThrow()
            r2 = r8
            com.apple.mediaservices.amskit.bindings.ChannelLinkParams r2 = (com.apple.mediaservices.amskit.bindings.ChannelLinkParams) r2
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r4 = r10.getInternal$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.StringSet r5 = new com.apple.mediaservices.amskit.bindings.StringSet
            r5.<init>()
            java.util.Iterator r8 = r11.iterator()
        L30:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L53
            java.lang.Object r10 = r8.next()
            java.lang.String r10 = (java.lang.String) r10
            org.bytedeco.javacpp.BytePointer r11 = new org.bytedeco.javacpp.BytePointer
            r11.<init>(r10)
            r5.insert(r11)     // Catch: java.lang.Throwable -> L4a
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4a
            r11.close()
            goto L30
        L4a:
            r0 = move-exception
            r6 = r0
            throw r6     // Catch: java.lang.Throwable -> L4d
        L4d:
            r0 = move-exception
            r7 = r0
            N5.b0.b(r11, r6)
            throw r7
        L53:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            com.apple.mediaservices.amskit.bindings.ChannelLinkResult r0 = new com.apple.mediaservices.amskit.bindings.ChannelLinkResult
            r1 = r7
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.<init>(r0)
            return
    }

    public final java.lang.String getChannelCustomerId() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ChannelLinkResult r0 = r0.internal
            java.lang.String r0 = r0.getChannelCustomerId()
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.ChannelLinkResult getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ChannelLinkResult r0 = r0.internal
            return r0
    }

    public final java.lang.String getLinkParams() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ChannelLinkResult r0 = r0.internal
            com.apple.mediaservices.amskit.bindings.ChannelLinkParams r0 = r0.getLinkParams()
            org.bytedeco.javacpp.BytePointer r0 = r0.getLinkParamsString()
            if (r0 == 0) goto L14
            java.lang.String r0 = r0.getString()
            if (r0 != 0) goto L13
            goto L14
        L13:
            return r0
        L14:
            java.lang.String r0 = ""
            return r0
    }

    public final java.lang.String getProductCode() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ChannelLinkResult r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getProductCode()
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getString()
            if (r0 != 0) goto Lf
            goto L10
        Lf:
            return r0
        L10:
            java.lang.String r0 = ""
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getResponse() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ChannelLinkResult r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getResponse()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final java.util.Set<java.lang.String> getSupplementaryFields() {
            r2 = this;
            com.apple.mediaservices.amskit.channellinking.ChannelLinkResult$supplementaryFields$it$1 r0 = new com.apple.mediaservices.amskit.channellinking.ChannelLinkResult$supplementaryFields$it$1
            r1 = 0
            r0.<init>(r2, r1)
            Fj.l r2 = new Fj.l
            r2.<init>(r0)
            java.util.Set r2 = Fj.t.N(r2)
            return r2
    }

    public java.lang.String toString() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ChannelLinkResult r0 = r0.internal
            java.lang.String r0 = com.apple.mediaservices.amskit.bindings.ToStringAdaptorChannelLink.toString(r0)
            return r0
    }
}
