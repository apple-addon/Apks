package com.apple.mediaservices.amskit.privacy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B5\b\u0016\u0012*\u0010\n\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t0\b\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u0006\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/privacy/PrivacyProvider;", "", "", "Lcom/apple/mediaservices/amskit/privacy/AcceptPrivacyTask$PrivacyIdentifier;", "Lai/z;", "privacyIdentifierToVersion", "<init>", "(Ljava/util/Map;)V", "", "Lkotlin/Pair;", "pairs", "([Lkotlin/Pair;)V", "Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;", "toBinding$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/privacy/AndroidPrivacyProviderBindings;", "toBinding", "Ljava/util/Map;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrivacyProvider {
    private final java.util.Map<com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier, p020ai.z> privacyIdentifierToVersion;

    public PrivacyProvider(java.util.Map<com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier, p020ai.z> r2) {
            r1 = this;
            java.lang.String r0 = "privacyIdentifierToVersion"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.privacyIdentifierToVersion = r2
            return
    }

    public PrivacyProvider(kotlin.Pair<? extends com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier, p020ai.z>... r2) {
            r1 = this;
            java.lang.String r0 = "pairs"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
            kotlin.Pair[] r2 = (kotlin.Pair[]) r2
            java.util.Map r2 = p042bi.H.s(r2)
            r1.<init>(r2)
            return
    }

    public final com.apple.mediaservices.amskit.bindings.privacy.AndroidPrivacyProviderBindings toBinding$AMSKit_fullRelease() {
            r4 = this;
            java.util.Map<com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$PrivacyIdentifier, ai.z> r4 = r4.privacyIdentifierToVersion
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r4.size()
            r0.<init>(r1)
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L13:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L36
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask$PrivacyIdentifier r2 = (com.apple.mediaservices.amskit.privacy.AcceptPrivacyTask.PrivacyIdentifier) r2
            java.lang.String r2 = r2.getIdentifier$AMSKit_fullRelease()
            java.lang.Object r1 = r1.getValue()
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r1)
            r0.add(r3)
            goto L13
        L36:
            java.util.Map r4 = p042bi.H.y(r0)
            com.apple.mediaservices.amskit.bindings.privacy.AndroidPrivacyProviderBindings r0 = new com.apple.mediaservices.amskit.bindings.privacy.AndroidPrivacyProviderBindings
            r0.<init>(r4)
            return r0
    }
}
