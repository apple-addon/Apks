package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class WeakSession extends Pointer {
    static {
        Loader.load();
    }

    public WeakSession(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef @Const Session session);

    @Cast({"bool"})
    @Name({"operator <"})
    public native boolean lessThan(@ByRef @Const WeakSession weakSession);

    @ByVal
    public native ExpectedSession lock();

    @ByRef
    @Name({"operator ="})
    public native WeakSession put(@ByRef @Const Session session);

    public WeakSession(@ByRef @Const Session session) {
        super((Pointer) null);
        allocate(session);
    }
}
