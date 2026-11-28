package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Metrics/MetricsIdentifierKey.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 ¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "buildKey", "", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"MetricsIdentifierKey"})
public final class MetricsIdentifierKeyBinding extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u00020\u00052\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\tH\u0087 J1\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\r\u001a\u00020\t2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\tH\u0087 ¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;", "bag", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bagNamespace", "", "accountIdentity", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "clientDomain", "bagDomain", "resetInterval", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", "dsid", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public final com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding make(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r3, @org.bytedeco.javacpp.annotation.StdString @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r4) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding r0 = com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding.make(r1, r2, r3, r4)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public final com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.Seconds r2, long r3, @org.bytedeco.javacpp.annotation.StdString @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r5) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding r0 = com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding.make(r1, r2, r3, r5)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding$Companion r0 = new com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding.Companion = r0
            return
    }

    public MetricsIdentifierKeyBinding() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding make(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2, @org.bytedeco.javacpp.annotation.StdString @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r3);

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.MetricsIdentifierKeyBinding make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.Seconds r1, long r2, @org.bytedeco.javacpp.annotation.StdString @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r4);

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String buildKey();
}
