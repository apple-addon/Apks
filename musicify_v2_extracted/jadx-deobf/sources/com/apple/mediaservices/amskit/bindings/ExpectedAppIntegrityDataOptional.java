package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAppIntegrityDataOptional extends NativeExpected<AppIntegrityDataOptional> {
    public ExpectedAppIntegrityDataOptional(AppIntegrityDataOptional appIntegrityDataOptional) {
        allocate(appIntegrityDataOptional);
    }

    @Name({"AMSCore::createSharedExpected<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AppIntegrityDataOptional appIntegrityDataOptional);

    @Name({"AMSCore::createSharedExpectedError<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>, AMSCore::Error>"})
    @Namespace("")
    public static native AppIntegrityDataOptional takeValue(@ByRef(true) ExpectedAppIntegrityDataOptional expectedAppIntegrityDataOptional);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AppIntegrityDataOptional value() {
        return takeValue(this);
    }

    public ExpectedAppIntegrityDataOptional(Error error) {
        allocate(error);
    }
}
