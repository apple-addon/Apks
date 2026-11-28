package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class TaskCounter extends Pointer {
    static {
        Loader.load();
    }

    public TaskCounter(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocateArray(long j10);

    public static native void waitForAll();

    public TaskCounter(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public TaskCounter getPointer(long j10) {
        return (TaskCounter) new TaskCounter(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public TaskCounter position(long j10) {
        return (TaskCounter) super.position(j10);
    }

    public TaskCounter() {
        super((Pointer) null);
        allocate();
    }
}
