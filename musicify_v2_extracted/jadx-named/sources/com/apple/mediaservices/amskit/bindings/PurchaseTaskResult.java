package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::PurchaseTask::Result"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class PurchaseTaskResult extends Pointer {
    static {
        Loader.load();
    }

    public PurchaseTaskResult(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef(true) ExecuteHTTPRequestBindings.Result result);

    @ByRef
    @Const
    public native AMSAnyMapImpl getDecodedObject();

    @ByRef
    @SharedPtr("AMSCore::HTTPResponse")
    @Cast({"", "std::shared_ptr<AMSCore::HTTPResponse>"})
    @Const
    @ByPtr
    public native HTTPResponse getResponse();

    public PurchaseTaskResult(@ByRef(true) ExecuteHTTPRequestBindings.Result result) {
        super((Pointer) null);
        allocate(result);
    }
}
