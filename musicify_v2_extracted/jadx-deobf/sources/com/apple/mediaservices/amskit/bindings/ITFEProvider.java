package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ITFEProvider extends Pointer {
    static {
        Loader.load();
    }

    @ByVal
    public native ExpectedUnit clearITFEs();

    @ByVal
    public native ExpectedUnit disableITFE(@StdString String str);

    @ByVal
    public native ExpectedUnit disableITFE(@StdString BytePointer bytePointer);

    @ByVal
    public native ExpectedUnit disableITFEs(@ByVal StringVector stringVector);

    @ByVal
    public native ExpectedUnit enableITFE(@StdString String str);

    @ByVal
    public native ExpectedUnit enableITFE(@StdString BytePointer bytePointer);

    @ByVal
    public native ExpectedUnit enableITFEs(@ByVal StringVector stringVector);

    @ByVal
    @NoException(true)
    public native ExpectedStringVector getITFEs();
}
