package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class PageRequest extends Pointer {
    static {
        Loader.load();
    }

    public PageRequest(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal AMSURL amsurl);

    @ByRef
    @Const
    public native AMSURL getURL();

    public PageRequest(@ByVal AMSURL amsurl) {
        super((Pointer) null);
        allocate(amsurl);
    }
}
