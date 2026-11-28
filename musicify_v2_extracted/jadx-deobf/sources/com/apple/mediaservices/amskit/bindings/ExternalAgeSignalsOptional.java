package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.ValueSetter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::optional<AMSCore::ExternalAgeSignals>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExternalAgeSignalsOptional extends Pointer {
    static {
        Loader.load();
    }

    public ExternalAgeSignalsOptional(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    @ByRef
    @Name({"value"})
    public native ExternalAgeSignals get();

    public native boolean has_value();

    @ValueSetter
    public native ExternalAgeSignalsOptional put(@ByRef ExternalAgeSignals externalAgeSignals);

    @ByRef
    @Name({"operator ="})
    public native ExternalAgeSignalsOptional put(@ByRef ExternalAgeSignalsOptional externalAgeSignalsOptional);

    public native void reset();

    public ExternalAgeSignalsOptional(ExternalAgeSignals externalAgeSignals) {
        this();
        put(externalAgeSignals);
    }

    public ExternalAgeSignalsOptional() {
        allocate();
    }
}
