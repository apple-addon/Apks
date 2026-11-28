package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.ValueSetter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::optional<AMSCore::AuthContext>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class AuthContextOptional extends Pointer {
    static {
        Loader.load();
    }

    public AuthContextOptional(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    @ByRef
    @Name({"value"})
    public native AuthContext get();

    public native boolean has_value();

    @ValueSetter
    public native AuthContextOptional put(@ByRef AuthContext authContext);

    @ByRef
    @Name({"operator ="})
    public native AuthContextOptional put(@ByRef AuthContextOptional authContextOptional);

    public native void reset();

    public AuthContextOptional(AuthContext authContext) {
        this();
        put(authContext);
    }

    public AuthContextOptional() {
        allocate();
    }
}
