package com.apple.mediaservices.amskit.bindings;

import kotlin.Unit;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<void, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedUnit extends NativeExpected<Unit> {
    public ExpectedUnit() {
        allocate();
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<void, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<void, AMSCore::Error>"})
    @Namespace("")
    public static native Unit takeValue(@ByRef(true) ExpectedUnit expectedUnit);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    public ExpectedUnit(Unit unit) {
        allocate();
    }

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public Unit value() {
        return takeValue(this);
    }

    public ExpectedUnit(Error error) {
        allocate(error);
    }
}
