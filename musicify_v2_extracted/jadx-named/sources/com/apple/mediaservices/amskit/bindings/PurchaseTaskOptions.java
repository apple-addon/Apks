package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.purchase.PurchaseHandlerAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::PurchaseTask::Options"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class PurchaseTaskOptions extends Pointer {
    static {
        Loader.load();
    }

    public PurchaseTaskOptions(@ByRef(true) PurchaseTaskOptions purchaseTaskOptions) {
        super((Pointer) null);
        allocate(purchaseTaskOptions);
    }

    @NoException(true)
    private native void allocate(@ByRef(true) PurchaseTaskOptions purchaseTaskOptions);

    @ByVal
    @ByPtr
    @SharedPtr
    public native MediaAccountAdaptor getAccount();

    @ByRef
    @Const
    public native IHTTPHeaderMap getAdditionalHTTPHeaders();

    @ByRef
    public native AMSAnyMapImpl getAdditionalMetricFields();

    @ByRef
    public native BagService getBagService();

    @ByRef
    public native AMSAnyMapImpl getBuyParams();

    @ByVal
    @Cast({"AMSCore::IData::Encoding"})
    public native byte getEncoding();

    @ByRef
    @Const
    @SharedPtr
    public native PurchaseHandlerAdaptor getHandler();

    @Cast({"bool"})
    public native boolean getIsRedownload();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getStorefrontOverride();

    @ByVal
    @Cast({"AMSCore::PurchaseTask::Type"})
    public native byte getType();

    @ByRef
    @Name({"operator ="})
    @NoException(true)
    public native PurchaseTaskOptions put(@ByRef(true) PurchaseTaskOptions purchaseTaskOptions);
}
