package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::MediaTokenProviderOptions::Options"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class MediaTokenServiceOptions extends Pointer {
    static {
        Loader.load();
    }

    public MediaTokenServiceOptions(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocate(@ByRef @Const MediaTokenServiceOptions mediaTokenServiceOptions);

    private native void allocateArray(long j10);

    @ByRef
    @Const
    public native QueryParams getAdditionalQueryParams();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getClientId();

    @Cast({"bool"})
    public native boolean getForceRefresh();

    @ByRef
    @Name({"operator ="})
    public native MediaTokenServiceOptions put(@ByRef @Const MediaTokenServiceOptions mediaTokenServiceOptions);

    public MediaTokenServiceOptions(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public MediaTokenServiceOptions getPointer(long j10) {
        return (MediaTokenServiceOptions) new MediaTokenServiceOptions((Pointer) this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public MediaTokenServiceOptions position(long j10) {
        return (MediaTokenServiceOptions) super.position(j10);
    }

    public MediaTokenServiceOptions() {
        super((Pointer) null);
        allocate();
    }

    public MediaTokenServiceOptions(@ByRef @Const MediaTokenServiceOptions mediaTokenServiceOptions) {
        super((Pointer) null);
        allocate(mediaTokenServiceOptions);
    }
}
