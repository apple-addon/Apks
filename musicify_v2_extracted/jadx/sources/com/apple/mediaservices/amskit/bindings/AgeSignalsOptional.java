package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.ValueSetter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class AgeSignalsOptional extends Pointer {
    static {
        Loader.load();
    }

    public AgeSignalsOptional(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    @ByRef
    @Name({"value"})
    public native AgeSignals get();

    public native boolean has_value();

    @ValueSetter
    public native AgeSignalsOptional put(@ByRef AgeSignals ageSignals);

    @ByRef
    @Name({"operator ="})
    public native AgeSignalsOptional put(@ByRef AgeSignalsOptional ageSignalsOptional);

    public native void reset();

    public AgeSignalsOptional(AgeSignals ageSignals) {
        this();
        put(ageSignals);
    }

    public AgeSignalsOptional() {
        allocate();
    }
}
