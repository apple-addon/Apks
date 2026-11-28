package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.network.IHandlerAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::ExecuteHTTPRequestTask::OptionsBuilder"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExecuteHTTPRequestTaskOptionsBuilder extends Pointer {
    static {
        Loader.load();
    }

    public ExecuteHTTPRequestTaskOptionsBuilder(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef @Const ExecuteHTTPRequestBindings.Options options);

    private native void allocate(@ByVal @ByPtr @SharedPtr IBag iBag, @ByVal @Cast({"const AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper);

    @ByRef(true)
    public native ExecuteHTTPRequestBindings.Options build();

    @ByRef
    public native ExecuteHTTPRequestTaskOptionsBuilder withAdditionalLoadUrlMetrics(@ByRef(true) AMSAnyMapImpl aMSAnyMapImpl);

    @ByRef
    public native ExecuteHTTPRequestTaskOptionsBuilder withBag(@ByVal @ByPtr @SharedPtr IBag iBag);

    @ByRef
    public native ExecuteHTTPRequestTaskOptionsBuilder withCanPersistAccountHeaders(@Cast({"bool"}) boolean z10);

    @ByRef
    public native ExecuteHTTPRequestTaskOptionsBuilder withGrandSlamTokenIdentifier(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native ExecuteHTTPRequestTaskOptionsBuilder withHandler(@ByVal @SharedPtr IHandlerAdaptor iHandlerAdaptor);

    @ByRef
    public native ExecuteHTTPRequestTaskOptionsBuilder withMaxRetryCount(@Cast({"std::uint8_t"}) byte b10);

    @ByRef
    public native ExecuteHTTPRequestTaskOptionsBuilder withSendLoadURLMetrics(@Cast({"bool"}) boolean z10);

    @ByRef
    public native ExecuteHTTPRequestTaskOptionsBuilder withSkipLoadURLTreatmentDecoration(@Cast({"bool"}) boolean z10);

    @ByRef
    public native ExecuteHTTPRequestTaskOptionsBuilder withTimeout(@Optional Chrono.Milliseconds milliseconds);

    @ByRef
    public native ExecuteHTTPRequestTaskOptionsBuilder withURLKnownToBeTrusted(@Cast({"bool"}) boolean z10);

    public ExecuteHTTPRequestTaskOptionsBuilder(@ByRef @Const ExecuteHTTPRequestBindings.Options options) {
        super((Pointer) null);
        allocate(options);
    }

    public ExecuteHTTPRequestTaskOptionsBuilder(@ByVal @ByPtr @SharedPtr IBag iBag, @ByVal @Cast({"const AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper) {
        super((Pointer) null);
        allocate(iBag, bundleInfoWrapper);
    }
}
