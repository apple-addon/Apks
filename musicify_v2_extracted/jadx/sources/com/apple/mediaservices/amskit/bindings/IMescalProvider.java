package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IMescalProvider extends Pointer {
    public static final byte accountCreate = 100;
    public static final byte none = 0;
    public static final byte normal = 1;
    public static final byte prime = 2;

    static {
        Loader.load();
    }

    @ByVal
    public static native ExpectedMescalProviderImpl makeDefault(@ByRef @Const Session session);
}
