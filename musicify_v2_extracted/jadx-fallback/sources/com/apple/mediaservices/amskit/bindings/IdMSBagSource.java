package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::IdMS::BagSource"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IdMSBagSource extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IdMSBagSource(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.IdMSRemoteBagTask load(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IdMS::Environment"}) byte r2);
}
