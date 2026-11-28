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
public class RatingSystem extends Pointer {
    static {
        Loader.load();
    }

    public RatingSystem() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @ByRef
    public native ContentRatingVector contentRatings();

    public native RatingSystem contentRatings(ContentRatingVector contentRatingVector);

    @Cast({"bool"})
    @Name({"operator =="})
    public native boolean equals(@ByRef @Const RatingSystem ratingSystem);

    public native RatingSystem kind(String str);

    @ByRef
    @OptionalStringAdapter
    public native String kind();

    public native RatingSystem label(String str);

    @ByRef
    @OptionalStringAdapter
    public native String label();

    public native RatingSystem ratingSystemID(BytePointer bytePointer);

    @StdString
    public native BytePointer ratingSystemID();

    public native RatingSystem types(StringVector stringVector);

    @ByRef
    public native StringVector types();

    public RatingSystem(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public RatingSystem getPointer(long j10) {
        return (RatingSystem) new RatingSystem(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public RatingSystem position(long j10) {
        return (RatingSystem) super.position(j10);
    }

    public RatingSystem(Pointer pointer) {
        super(pointer);
    }
}
