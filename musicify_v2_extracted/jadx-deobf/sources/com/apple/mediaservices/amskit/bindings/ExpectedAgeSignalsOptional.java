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
@Name({"AMSCore::Expected<std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAgeSignalsOptional extends NativeExpected<AgeSignalsOptional> {
    public ExpectedAgeSignalsOptional(AgeSignalsOptional ageSignalsOptional) {
        allocate(ageSignalsOptional);
    }

    @Name({"AMSCore::createSharedExpected<std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AgeSignalsOptional ageSignalsOptional);

    @Name({"AMSCore::createSharedExpectedError<std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>, AMSCore::Error>"})
    @Namespace("")
    public static native AgeSignalsOptional takeValue(@ByRef(true) ExpectedAgeSignalsOptional expectedAgeSignalsOptional);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AgeSignalsOptional value() {
        return takeValue(this);
    }

    public ExpectedAgeSignalsOptional(Error error) {
        allocate(error);
    }
}
