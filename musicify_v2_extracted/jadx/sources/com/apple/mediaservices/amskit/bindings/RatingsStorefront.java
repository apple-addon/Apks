package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class RatingsStorefront extends Pointer {
    static {
        Loader.load();
    }

    public RatingsStorefront() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public native RatingsStorefront defaultLanguage(BytePointer bytePointer);

    @StdString
    public native BytePointer defaultLanguage();

    @Cast({"bool"})
    @Name({"operator =="})
    public native boolean equals(@ByRef @Const RatingsStorefront ratingsStorefront);

    @Cast({"AMSCore::RatingsInfoMediaType"})
    public native byte mediaType();

    public native RatingsStorefront mediaType(byte b10);

    public native RatingsStorefront name(BytePointer bytePointer);

    @StdString
    public native BytePointer name();

    @ByRef
    public native RatingSystemVector ratingSystems();

    public native RatingsStorefront ratingSystems(RatingSystemVector ratingSystemVector);

    public native RatingsStorefront storefrontID(BytePointer bytePointer);

    @StdString
    public native BytePointer storefrontID();

    public native RatingsStorefront supportedLanguages(StringVector stringVector);

    @ByRef
    public native StringVector supportedLanguages();

    public RatingsStorefront(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public RatingsStorefront getPointer(long j10) {
        return (RatingsStorefront) new RatingsStorefront(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public RatingsStorefront position(long j10) {
        return (RatingsStorefront) super.position(j10);
    }

    public RatingsStorefront(Pointer pointer) {
        super(pointer);
    }
}
