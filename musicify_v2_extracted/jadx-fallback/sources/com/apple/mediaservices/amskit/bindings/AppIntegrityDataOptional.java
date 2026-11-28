package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AppIntegrityDataOptional extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AppIntegrityDataOptional() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public AppIntegrityDataOptional(com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider.AppIntegrityData r1) {
            r0 = this;
            r0.<init>()
            r0.put(r1)
            return
    }

    public AppIntegrityDataOptional(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"value"})
    public native com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider.AppIntegrityData get();

    public native boolean has_value();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptional put(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptional r1);

    @org.bytedeco.javacpp.annotation.ValueSetter
    public native com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptional put(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider.AppIntegrityData r1);

    public native void reset();
}
