package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::FetchMarketingItemTask::OptionsBuilder"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class FetchMarketingItemTaskOptionsBuilder extends Pointer {
    static {
        Loader.load();
    }

    public FetchMarketingItemTaskOptionsBuilder(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef @Const FetchMarketingItemTaskOptions fetchMarketingItemTaskOptions);

    private native void allocate(@StdString String str, @StdString String str2, @ByVal BagService bagService);

    private native void allocate(@StdString BytePointer bytePointer, @StdString BytePointer bytePointer2, @ByVal BagService bagService);

    @ByRef(true)
    public native FetchMarketingItemTaskOptions build();

    @ByRef
    @Const
    public native FetchMarketingItemTaskOptions peek();

    @ByRef
    public native FetchMarketingItemTaskOptionsBuilder withAccountIdentity(@Optional AccountIdentityImpl accountIdentityImpl);

    @ByRef
    public native FetchMarketingItemTaskOptionsBuilder withContext(@ByVal QueryParams queryParams);

    @ByRef
    public native FetchMarketingItemTaskOptionsBuilder withHydrateRelatedContent(@Cast({"bool"}) boolean z10);

    @ByRef
    public native FetchMarketingItemTaskOptionsBuilder withOfferHints(@StdString String str);

    @ByRef
    public native FetchMarketingItemTaskOptionsBuilder withOfferHints(@StdString BytePointer bytePointer);

    @ByRef
    public native FetchMarketingItemTaskOptionsBuilder withPlatform(@StdString String str);

    @ByRef
    public native FetchMarketingItemTaskOptionsBuilder withPlatform(@StdString BytePointer bytePointer);

    public FetchMarketingItemTaskOptionsBuilder(@StdString BytePointer bytePointer, @StdString BytePointer bytePointer2, @ByVal BagService bagService) {
        super((Pointer) null);
        allocate(bytePointer, bytePointer2, bagService);
    }

    public FetchMarketingItemTaskOptionsBuilder(@StdString String str, @StdString String str2, @ByVal BagService bagService) {
        super((Pointer) null);
        allocate(str, str2, bagService);
    }

    public FetchMarketingItemTaskOptionsBuilder(@ByRef @Const FetchMarketingItemTaskOptions fetchMarketingItemTaskOptions) {
        super((Pointer) null);
        allocate(fetchMarketingItemTaskOptions);
    }
}
