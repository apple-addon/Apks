package com.apple.mediaservices.amskit.bindings.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/ExternalAgeSignalsHelpers.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\u0013\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0087 J\u001d\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\bH\u0087 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ageassurance/ExternalAgeSignalsHelpers;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "none", "Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;", "make", "ageLower", "", "ageUpper", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExternalAgeSignalsHelpers extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.ageassurance.ExternalAgeSignalsHelpers INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.bindings.ageassurance.ExternalAgeSignalsHelpers r0 = new com.apple.mediaservices.amskit.bindings.ageassurance.ExternalAgeSignalsHelpers
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.ageassurance.ExternalAgeSignalsHelpers.INSTANCE = r0
            return
    }

    private ExternalAgeSignalsHelpers() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"makeExternalAgeSignals"})
    @org.bytedeco.javacpp.annotation.NoException(true)
    public static final native com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional make(@org.bytedeco.javacpp.annotation.Cast({"std::uint8_t"}) byte r0);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"makeExternalAgeSignals"})
    @org.bytedeco.javacpp.annotation.NoException(true)
    public static final native com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional make(@org.bytedeco.javacpp.annotation.Cast({"std::uint8_t"}) byte r0, @org.bytedeco.javacpp.annotation.Cast({"std::uint8_t"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"noExternalAgeSignals"})
    @org.bytedeco.javacpp.annotation.NoException(true)
    public static final native com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional none();
}
