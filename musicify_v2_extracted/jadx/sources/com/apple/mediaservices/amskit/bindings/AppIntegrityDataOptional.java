package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.ValueSetter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::optional<AMSCore::IExternalAppIntegrityProvider::AppIntegrityData>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class AppIntegrityDataOptional extends Pointer {
    static {
        Loader.load();
    }

    public AppIntegrityDataOptional(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    @ByRef
    @Name({"value"})
    public native IExternalAppIntegrityProvider.AppIntegrityData get();

    public native boolean has_value();

    @ByRef
    @Name({"operator ="})
    public native AppIntegrityDataOptional put(@ByRef AppIntegrityDataOptional appIntegrityDataOptional);

    @ValueSetter
    public native AppIntegrityDataOptional put(@ByRef IExternalAppIntegrityProvider.AppIntegrityData appIntegrityData);

    public native void reset();

    public AppIntegrityDataOptional(IExternalAppIntegrityProvider.AppIntegrityData appIntegrityData) {
        this();
        put(appIntegrityData);
    }

    public AppIntegrityDataOptional() {
        allocate();
    }
}
