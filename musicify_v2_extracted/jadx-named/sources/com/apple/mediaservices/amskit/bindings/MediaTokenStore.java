package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class MediaTokenStore extends Pointer {
    static {
        Loader.load();
    }

    public native void invalidate();

    @ByVal
    public native MediaTokenTask load(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    @ByVal
    public native ExpectedUnit save(@ByRef @Const MediaToken mediaToken);
}
