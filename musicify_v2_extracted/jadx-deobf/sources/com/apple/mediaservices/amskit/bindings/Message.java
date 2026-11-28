package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore::Log")
@Properties(inherit = {NativeLibraryConfig.class})
public class Message extends Pointer {
    static {
        Loader.load();
    }

    public Message() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public native Message category(StringView stringView);

    @ByRef
    @Cast({"AMSCore::Log::Category*"})
    public native StringView category();

    @Cast({"AMSCore::Log::Level"})
    public native byte level();

    public native Message level(byte b10);

    public native Message message(StringView stringView);

    @ByRef
    public native StringView message();

    @ByRef
    public native Chrono.TimePoint time();

    public native Message time(Chrono.TimePoint timePoint);

    public Message(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public Message getPointer(long j10) {
        return (Message) new Message(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public Message position(long j10) {
        return (Message) super.position(j10);
    }

    public Message(Pointer pointer) {
        super(pointer);
    }
}
