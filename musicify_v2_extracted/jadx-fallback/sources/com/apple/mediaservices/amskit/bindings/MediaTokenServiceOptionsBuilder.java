package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::MediaTokenProviderOptions::OptionsBuilder"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class MediaTokenServiceOptionsBuilder extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public MediaTokenServiceOptionsBuilder() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public MediaTokenServiceOptionsBuilder(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public MediaTokenServiceOptionsBuilder(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public MediaTokenServiceOptionsBuilder(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r1);

    private native void allocateArray(long r1);

    @org.bytedeco.javacpp.annotation.ByRef(true)
    public native com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptions build();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r0 = new com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r1 = (com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r0 = r0.getPointer(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r0 = (com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r0 = r0.position(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder put(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder withAdditionalQueryParams(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.QueryParams r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder withClientId(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MediaTokenServiceOptionsBuilder withForceRefresh(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);
}
