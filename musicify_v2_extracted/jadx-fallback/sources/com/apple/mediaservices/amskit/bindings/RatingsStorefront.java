package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class RatingsStorefront extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public RatingsStorefront() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public RatingsStorefront(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public RatingsStorefront(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    public native com.apple.mediaservices.amskit.bindings.RatingsStorefront defaultLanguage(org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer defaultLanguage();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator =="})
    public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.RatingsStorefront r1);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.RatingsStorefront getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.RatingsStorefront r0 = new com.apple.mediaservices.amskit.bindings.RatingsStorefront
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.RatingsStorefront r1 = (com.apple.mediaservices.amskit.bindings.RatingsStorefront) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.RatingsStorefront r0 = r0.getPointer(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::RatingsInfoMediaType"})
    public native byte mediaType();

    public native com.apple.mediaservices.amskit.bindings.RatingsStorefront mediaType(byte r1);

    public native com.apple.mediaservices.amskit.bindings.RatingsStorefront name(org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer name();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.RatingsStorefront position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.RatingsStorefront r0 = (com.apple.mediaservices.amskit.bindings.RatingsStorefront) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.RatingsStorefront r0 = r0.position(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.RatingSystemVector ratingSystems();

    public native com.apple.mediaservices.amskit.bindings.RatingsStorefront ratingSystems(com.apple.mediaservices.amskit.bindings.RatingSystemVector r1);

    public native com.apple.mediaservices.amskit.bindings.RatingsStorefront storefrontID(org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer storefrontID();

    public native com.apple.mediaservices.amskit.bindings.RatingsStorefront supportedLanguages(com.apple.mediaservices.amskit.bindings.StringVector r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.StringVector supportedLanguages();
}
