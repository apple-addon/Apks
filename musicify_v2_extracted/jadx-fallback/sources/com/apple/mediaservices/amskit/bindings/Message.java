package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore::Log")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class Message extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public Message() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public Message(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public Message(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    public native com.apple.mediaservices.amskit.bindings.Message category(com.apple.mediaservices.amskit.bindings.StringView r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::Log::Category*"})
    public native com.apple.mediaservices.amskit.bindings.StringView category();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.Message getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.Message r0 = new com.apple.mediaservices.amskit.bindings.Message
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.Message r1 = (com.apple.mediaservices.amskit.bindings.Message) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.Message r0 = r0.getPointer(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::Log::Level"})
    public native byte level();

    public native com.apple.mediaservices.amskit.bindings.Message level(byte r1);

    public native com.apple.mediaservices.amskit.bindings.Message message(com.apple.mediaservices.amskit.bindings.StringView r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.StringView message();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.Message position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.Message r0 = (com.apple.mediaservices.amskit.bindings.Message) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.Message r0 = r0.position(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint time();

    public native com.apple.mediaservices.amskit.bindings.Message time(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);
}
