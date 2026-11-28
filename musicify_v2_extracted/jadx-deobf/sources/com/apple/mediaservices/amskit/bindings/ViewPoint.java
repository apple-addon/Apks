package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class ViewPoint extends Pointer {
    static {
        Loader.load();
    }

    public ViewPoint() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    /* JADX INFO: renamed from: x */
    public native double m19700x();

    /* JADX INFO: renamed from: x */
    public native ViewPoint m19701x(double d10);

    /* JADX INFO: renamed from: y */
    public native double m19702y();

    /* JADX INFO: renamed from: y */
    public native ViewPoint m19703y(double d10);

    public ViewPoint(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ViewPoint getPointer(long j10) {
        return (ViewPoint) new ViewPoint(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ViewPoint position(long j10) {
        return (ViewPoint) super.position(j10);
    }

    public ViewPoint(Pointer pointer) {
        super(pointer);
    }
}
