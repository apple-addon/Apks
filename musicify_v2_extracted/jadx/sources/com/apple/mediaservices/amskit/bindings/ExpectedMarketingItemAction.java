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
@Name({"AMSCore::Expected<AMSCore::MarketingItemAction, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedMarketingItemAction extends NativeExpected<MarketingItemAction> {
    public ExpectedMarketingItemAction(MarketingItemAction marketingItemAction) {
        allocate(marketingItemAction);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::MarketingItemAction, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::MarketingItemAction, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) MarketingItemAction marketingItemAction);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::MarketingItemAction, AMSCore::Error>"})
    @Namespace("")
    public static native MarketingItemAction takeValue(@ByRef(true) ExpectedMarketingItemAction expectedMarketingItemAction);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public MarketingItemAction value() {
        return takeValue(this);
    }

    public ExpectedMarketingItemAction(Error error) {
        allocate(error);
    }
}
