package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class CachedTokenProvider extends MediaTokenProvider {
    static {
        Loader.load();
    }

    @ByVal
    @SharedPtr
    public static native MediaTokenProvider make(@ByRef @Const Session session, @ByVal BagService bagService);

    @ByVal
    @SharedPtr
    public static native MediaTokenProvider make(@ByRef @Const Session session, @ByVal BagService bagService, @ByVal(nullValue = "std::shared_ptr<AMSCore::MediaTokenStore>(nullptr)") @SharedPtr MediaTokenStore mediaTokenStore, @ByVal(nullValue = "std::shared_ptr<AMSCore::MediaTokenProvider>(nullptr)") @SharedPtr MediaTokenProvider mediaTokenProvider);

    @Override // com.apple.mediaservices.amskit.bindings.MediaTokenProvider
    public native void invalidate();

    @Override // com.apple.mediaservices.amskit.bindings.MediaTokenProvider
    @ByVal
    @NoException(true)
    public native MediaTokenTask load(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    @Override // com.apple.mediaservices.amskit.bindings.MediaTokenProvider
    @ByVal
    @NoException(true)
    public native MediaTokenTask load(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal(nullValue = "AMSCore::MediaTokenProviderOptions::Options{}") @StdMove MediaTokenServiceOptions mediaTokenServiceOptions);
}
