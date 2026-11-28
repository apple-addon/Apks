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
@Name({"AMSCore::Expected<AMSCore::MarketingItem, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedMarketingItem extends NativeExpected<MarketingItem> {
    public ExpectedMarketingItem(MarketingItem marketingItem) {
        allocate(marketingItem);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::MarketingItem, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::MarketingItem, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) MarketingItem marketingItem);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::MarketingItem, AMSCore::Error>"})
    @Namespace("")
    public static native MarketingItem takeValue(@ByRef(true) ExpectedMarketingItem expectedMarketingItem);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public MarketingItem value() {
        return takeValue(this);
    }

    public ExpectedMarketingItem(Error error) {
        allocate(error);
    }
}
