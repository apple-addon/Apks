package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ExternalAgeSignals extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public ExternalAgeSignals() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public ExternalAgeSignals(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public ExternalAgeSignals(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    @org.bytedeco.javacpp.annotation.Cast({"std::uint8_t"})
    public native byte ageLower();

    public native com.apple.mediaservices.amskit.bindings.ExternalAgeSignals ageLower(byte r1);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.ExternalAgeSignals getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.ExternalAgeSignals r0 = new com.apple.mediaservices.amskit.bindings.ExternalAgeSignals
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.ExternalAgeSignals r1 = (com.apple.mediaservices.amskit.bindings.ExternalAgeSignals) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ExternalAgeSignals r0 = r0.getPointer(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.ExternalAgeSignals position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.ExternalAgeSignals r0 = (com.apple.mediaservices.amskit.bindings.ExternalAgeSignals) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ExternalAgeSignals r0 = r0.position(r1)
            return r0
    }
}
