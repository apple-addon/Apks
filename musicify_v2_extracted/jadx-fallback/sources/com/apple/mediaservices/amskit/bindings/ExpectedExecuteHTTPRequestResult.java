package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Expected<AMSCore::ExecuteHTTPRequestTask::Result, AMSCore::HTTPError>"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ExpectedExecuteHTTPRequestResult extends com.apple.mediaservices.amskit.bindings.NativeExpected<com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result> {
    public ExpectedExecuteHTTPRequestResult(com.apple.mediaservices.amskit.bindings.Error r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public ExpectedExecuteHTTPRequestResult(com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::createSharedExpectedError<AMSCore::ExecuteHTTPRequestTask::Result, AMSCore::HTTPError>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.Error r1);

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::createSharedExpected<AMSCore::ExecuteHTTPRequestTask::Result, AMSCore::HTTPError>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::moveValue<AMSCore::ExecuteHTTPRequestTask::Result, AMSCore::HTTPError>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result takeValue(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ExpectedExecuteHTTPRequestResult r0);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.ByVal
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.Error error() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPError r0 = r0.error()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.HTTPError error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result value() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Result r0 = takeValue(r0)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public /* bridge */ /* synthetic */ com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result value() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings$Result r0 = r0.value()
            return r0
    }
}
