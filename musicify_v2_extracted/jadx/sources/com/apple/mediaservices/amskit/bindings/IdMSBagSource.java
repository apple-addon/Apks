package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdMove;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::IdMS::BagSource"})
@Properties(inherit = {NativeLibraryConfig.class})
public class IdMSBagSource extends Pointer {
    static {
        Loader.load();
    }

    public IdMSBagSource(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @StdMove
    public native IdMSRemoteBagTask load(@ByVal Session session, @Cast({"AMSCore::IdMS::Environment"}) byte b10);
}
