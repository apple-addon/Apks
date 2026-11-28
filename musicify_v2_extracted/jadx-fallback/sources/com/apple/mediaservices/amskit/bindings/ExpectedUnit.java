package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Expected<void, AMSCore::Error>"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ExpectedUnit extends com.apple.mediaservices.amskit.bindings.NativeExpected<kotlin.Unit> {
    public ExpectedUnit() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public ExpectedUnit(com.apple.mediaservices.amskit.bindings.Error r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public ExpectedUnit(kotlin.Unit r1) {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::createSharedExpectedError<void, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.Error r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::moveValue<void, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native kotlin.Unit takeValue(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ExpectedUnit r0);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.Name({"has_value"})
    public native boolean hasValue();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public /* bridge */ /* synthetic */ kotlin.Unit value() {
            r0 = this;
            kotlin.Unit r0 = r0.value2()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    /* JADX INFO: renamed from: value, reason: avoid collision after fix types in other method */
    public kotlin.Unit value2() {
            r0 = this;
            kotlin.Unit r0 = takeValue(r0)
            return r0
    }
}
