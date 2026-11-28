package com.apple.mediaservices.amskit.bindings.ageassurance;

import com.apple.mediaservices.amskit.bindings.ExternalAgeSignalsOptional;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Android/library/src/main/cpp/ExternalAgeSignalsHelpers.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\u0013\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0087 J\u001d\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\bH\u0087 ¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ageassurance/ExternalAgeSignalsHelpers;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "none", "Lcom/apple/mediaservices/amskit/bindings/ExternalAgeSignalsOptional;", "make", "ageLower", "", "ageUpper", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ExternalAgeSignalsHelpers extends Pointer {
    public static final ExternalAgeSignalsHelpers INSTANCE = new ExternalAgeSignalsHelpers();

    private ExternalAgeSignalsHelpers() {
    }

    @ByVal
    @Name({"makeExternalAgeSignals"})
    @NoException(true)
    public static final native ExternalAgeSignalsOptional make(@Cast({"std::uint8_t"}) byte ageLower);

    @ByVal
    @Name({"makeExternalAgeSignals"})
    @NoException(true)
    public static final native ExternalAgeSignalsOptional make(@Cast({"std::uint8_t"}) byte ageLower, @Cast({"std::uint8_t"}) byte ageUpper);

    @ByVal
    @Name({"noExternalAgeSignals"})
    @NoException(true)
    public static final native ExternalAgeSignalsOptional none();
}
