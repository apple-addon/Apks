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
@Name({"AMSCore::Expected<AMSCore::HTTPTransactionMetrics, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedHTTPTransactionMetrics extends NativeExpected<HTTPTransactionMetrics> {
    public ExpectedHTTPTransactionMetrics(HTTPTransactionMetrics hTTPTransactionMetrics) {
        allocate(hTTPTransactionMetrics);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::HTTPTransactionMetrics, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::HTTPTransactionMetrics, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) HTTPTransactionMetrics hTTPTransactionMetrics);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::HTTPTransactionMetrics, AMSCore::Error>"})
    @Namespace("")
    public static native HTTPTransactionMetrics takeValue(@ByRef(true) ExpectedHTTPTransactionMetrics expectedHTTPTransactionMetrics);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public HTTPTransactionMetrics value() {
        return takeValue(this);
    }

    public ExpectedHTTPTransactionMetrics(Error error) {
        allocate(error);
    }
}
