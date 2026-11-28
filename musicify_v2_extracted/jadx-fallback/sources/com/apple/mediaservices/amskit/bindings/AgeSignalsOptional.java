package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AgeSignalsOptional extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AgeSignalsOptional() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public AgeSignalsOptional(com.apple.mediaservices.amskit.bindings.AgeSignals r1) {
            r0 = this;
            r0.<init>()
            r0.put(r1)
            return
    }

    public AgeSignalsOptional(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"value"})
    public native com.apple.mediaservices.amskit.bindings.AgeSignals get();

    public native boolean has_value();

    @org.bytedeco.javacpp.annotation.ValueSetter
    public native com.apple.mediaservices.amskit.bindings.AgeSignalsOptional put(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.AgeSignals r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.AgeSignalsOptional put(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.AgeSignalsOptional r1);

    public native void reset();
}
