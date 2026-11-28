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
public class ContentRating extends Pointer {
    static {
        Loader.load();
    }

    public ContentRating() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public native ContentRating contentRatingID(BytePointer bytePointer);

    @StdString
    public native BytePointer contentRatingID();

    @Cast({"bool"})
    @Name({"operator =="})
    public native boolean equals(@ByRef @Const ContentRating contentRating);

    public native ContentRating kind(String str);

    @ByRef
    @OptionalStringAdapter
    public native String kind();

    public native ContentRating label(String str);

    @ByRef
    @OptionalStringAdapter
    public native String label();

    public native ContentRating name(String str);

    @ByRef
    @OptionalStringAdapter
    public native String name();

    public native ContentRating ratingDescription(String str);

    @ByRef
    @OptionalStringAdapter
    public native String ratingDescription();

    public native ContentRating types(StringVector stringVector);

    @ByRef
    public native StringVector types();

    public ContentRating(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ContentRating getPointer(long j10) {
        return (ContentRating) new ContentRating(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ContentRating position(long j10) {
        return (ContentRating) super.position(j10);
    }

    public ContentRating(Pointer pointer) {
        super(pointer);
    }
}
