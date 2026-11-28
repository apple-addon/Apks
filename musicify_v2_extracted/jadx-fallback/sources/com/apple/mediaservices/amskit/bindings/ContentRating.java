package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ContentRating extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public ContentRating() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public ContentRating(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public ContentRating(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    public native com.apple.mediaservices.amskit.bindings.ContentRating contentRatingID(org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer contentRatingID();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator =="})
    public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.ContentRating r1);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.ContentRating getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.ContentRating r0 = new com.apple.mediaservices.amskit.bindings.ContentRating
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.ContentRating r1 = (com.apple.mediaservices.amskit.bindings.ContentRating) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ContentRating r0 = r0.getPointer(r1)
            return r0
    }

    public native com.apple.mediaservices.amskit.bindings.ContentRating kind(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String kind();

    public native com.apple.mediaservices.amskit.bindings.ContentRating label(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String label();

    public native com.apple.mediaservices.amskit.bindings.ContentRating name(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String name();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.ContentRating position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.ContentRating r0 = (com.apple.mediaservices.amskit.bindings.ContentRating) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ContentRating r0 = r0.position(r1)
            return r0
    }

    public native com.apple.mediaservices.amskit.bindings.ContentRating ratingDescription(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String ratingDescription();

    public native com.apple.mediaservices.amskit.bindings.ContentRating types(com.apple.mediaservices.amskit.bindings.StringVector r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.StringVector types();
}
