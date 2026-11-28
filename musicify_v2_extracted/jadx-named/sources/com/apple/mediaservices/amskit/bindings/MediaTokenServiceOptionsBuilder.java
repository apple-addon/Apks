package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::MediaTokenProviderOptions::OptionsBuilder"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class MediaTokenServiceOptionsBuilder extends Pointer {
    static {
        Loader.load();
    }

    public MediaTokenServiceOptionsBuilder(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocate(@ByRef(true) MediaTokenServiceOptionsBuilder mediaTokenServiceOptionsBuilder);

    private native void allocateArray(long j10);

    @ByRef(true)
    public native MediaTokenServiceOptions build();

    @ByRef
    @Name({"operator ="})
    public native MediaTokenServiceOptionsBuilder put(@ByRef(true) MediaTokenServiceOptionsBuilder mediaTokenServiceOptionsBuilder);

    @ByRef
    public native MediaTokenServiceOptionsBuilder withAdditionalQueryParams(@ByVal QueryParams queryParams);

    @ByRef
    public native MediaTokenServiceOptionsBuilder withClientId(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MediaTokenServiceOptionsBuilder withForceRefresh(@Cast({"bool"}) boolean z10);

    public MediaTokenServiceOptionsBuilder(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public MediaTokenServiceOptionsBuilder getPointer(long j10) {
        return (MediaTokenServiceOptionsBuilder) new MediaTokenServiceOptionsBuilder((Pointer) this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public MediaTokenServiceOptionsBuilder position(long j10) {
        return (MediaTokenServiceOptionsBuilder) super.position(j10);
    }

    public MediaTokenServiceOptionsBuilder() {
        super((Pointer) null);
        allocate();
    }

    public MediaTokenServiceOptionsBuilder(@ByRef(true) MediaTokenServiceOptionsBuilder mediaTokenServiceOptionsBuilder) {
        super((Pointer) null);
        allocate(mediaTokenServiceOptionsBuilder);
    }
}
