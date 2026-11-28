package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::FetchMarketingItemTask::Options"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class FetchMarketingItemTaskOptions extends Pointer {
    static {
        Loader.load();
    }

    public FetchMarketingItemTaskOptions(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef(true) FetchMarketingItemTaskOptions fetchMarketingItemTaskOptions);

    @Optional
    public native AccountIdentityImpl getAccountIdentity();

    @ByRef
    @Const
    public native BagService getBagService();

    @ByRef
    @Const
    public native QueryParams getContext();

    @Cast({"bool"})
    public native boolean getHydrateRelatedContent();

    @StdString
    public native BytePointer getOfferHints();

    @StdString
    public native BytePointer getPlacement();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getPlatform();

    @StdString
    public native BytePointer getServiceType();

    @ByRef
    @Name({"operator ="})
    public native FetchMarketingItemTaskOptions put(@ByRef(true) FetchMarketingItemTaskOptions fetchMarketingItemTaskOptions);

    public FetchMarketingItemTaskOptions(@ByRef(true) FetchMarketingItemTaskOptions fetchMarketingItemTaskOptions) {
        super((Pointer) null);
        allocate(fetchMarketingItemTaskOptions);
    }
}
