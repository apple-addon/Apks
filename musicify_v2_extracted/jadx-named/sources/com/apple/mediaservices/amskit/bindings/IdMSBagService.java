package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::IdMS::BagService"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class IdMSBagService extends Pointer {
    static {
        Loader.load();
    }

    public IdMSBagService(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal Session session, @Cast({"AMSCore::IdMS::Environment"}) byte b10, @ByVal @SharedPtr IdMSBagSource idMSBagSource);

    @ByVal
    public native IdMSStaticBagTask getConfiguration();

    @Cast({"AMSCore::IdMS::Environment"})
    public native byte getEnvironment();

    public IdMSBagService(@ByVal Session session, @Cast({"AMSCore::IdMS::Environment"}) byte b10, @ByVal @SharedPtr IdMSBagSource idMSBagSource) {
        super((Pointer) null);
        allocate(session, b10, idMSBagSource);
    }
}
