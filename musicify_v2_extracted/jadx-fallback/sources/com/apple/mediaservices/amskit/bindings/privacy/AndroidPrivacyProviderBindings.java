package com.apple.mediaservices.amskit.bindings.privacy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;", "", "", "Lai/z;", "contentVersion", "<init>", "(Ljava/util/Map;)V", "identifier", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "getBundle", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "Ljava/util/Map;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidPrivacyProviderBindings extends com.apple.mediaservices.amskit.bindings.privacy.IPrivacyProviderBindings {
    private final java.util.Map<java.lang.String, p020ai.z> contentVersion;

    public AndroidPrivacyProviderBindings(java.util.Map<java.lang.String, p020ai.z> r2) {
            r1 = this;
            java.lang.String r0 = "contentVersion"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.contentVersion = r2
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.privacy.IPrivacyProviderBindings
    public com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle getBundle(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.Map<java.lang.String, ai.z> r4 = r4.contentVersion
            java.lang.Object r4 = r4.get(r5)
            ai.z r4 = (p020ai.z) r4
            r0 = 0
            if (r4 == 0) goto L18
            com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle r1 = new com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle
            long r2 = r4.f29130a
            r1.<init>(r5, r2, r0)
            return r1
        L18:
            return r0
    }
}
