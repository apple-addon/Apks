package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class JSAccountOption extends Pointer {
    static {
        Loader.load();
    }

    @ByVal
    public static native ExpectedJSAccountOption make(@ByRef @Const AMSAnyMapImpl aMSAnyMapImpl);

    @Override // org.bytedeco.javacpp.Pointer
    @Cast({"bool"})
    public native boolean isNull();

    @ByVal
    public native MediaAccountAdaptorTask resolveAccount(@ByVal @SharedPtr WebClientContext webClientContext);

    @ByVal
    public native MediaAccountAdaptorTask resolveAccountWithContextFallback(@ByVal @SharedPtr WebClientContext webClientContext);

    @ByVal
    public native MediaAccountAdaptorTask resolveAccountWithCreateFallback(@ByVal @SharedPtr WebClientContext webClientContext);
}
