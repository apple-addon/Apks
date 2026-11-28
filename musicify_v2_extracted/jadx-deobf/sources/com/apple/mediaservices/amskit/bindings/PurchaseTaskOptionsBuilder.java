package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.purchase.PurchaseHandlerAdaptor;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::PurchaseTask::OptionsBuilder"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class PurchaseTaskOptionsBuilder extends Pointer {
    static {
        Loader.load();
    }

    public PurchaseTaskOptionsBuilder(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef @Const PurchaseTaskOptions purchaseTaskOptions);

    private native void allocate(@ByVal AMSAnyMapImpl aMSAnyMapImpl, @ByVal BagService bagService, @ByVal @SharedPtr PurchaseHandlerAdaptor purchaseHandlerAdaptor);

    @ByRef(true)
    public native PurchaseTaskOptions build();

    @ByRef
    public native PurchaseTaskOptionsBuilder withAccount(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    @ByRef
    public native PurchaseTaskOptionsBuilder withAdditionalHTTPHeaders(@ByVal IHTTPHeaderMap iHTTPHeaderMap);

    @ByRef
    public native PurchaseTaskOptionsBuilder withAdditionalMetricFields(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByRef
    public native PurchaseTaskOptionsBuilder withBuyParam(@StdString String str, @ByVal @OptionalStringAdapter String str2);

    @ByRef
    public native PurchaseTaskOptionsBuilder withBuyParam(@StdString BytePointer bytePointer, @ByVal @OptionalStringAdapter String str);

    @ByRef
    public native PurchaseTaskOptionsBuilder withBuyParams(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

    @ByRef
    public native PurchaseTaskOptionsBuilder withEncoding(@ByVal @Cast({"AMSCore::IData::Encoding"}) byte b10);

    @ByRef
    public native PurchaseTaskOptionsBuilder withStorefrontOverride(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native PurchaseTaskOptionsBuilder withType(@ByVal @Cast({"AMSCore::PurchaseTask::Type"}) byte b10);

    public PurchaseTaskOptionsBuilder(@ByVal AMSAnyMapImpl aMSAnyMapImpl, @ByVal BagService bagService, @ByVal @SharedPtr PurchaseHandlerAdaptor purchaseHandlerAdaptor) {
        super((Pointer) null);
        allocate(aMSAnyMapImpl, bagService, purchaseHandlerAdaptor);
    }

    public PurchaseTaskOptionsBuilder(@ByRef @Const PurchaseTaskOptions purchaseTaskOptions) {
        super((Pointer) null);
        allocate(purchaseTaskOptions);
    }
}
