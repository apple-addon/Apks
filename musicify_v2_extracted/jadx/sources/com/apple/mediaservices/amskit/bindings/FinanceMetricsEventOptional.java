package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.ValueSetter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"std::optional<AMSCore::FinanceMetricsEvent>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class FinanceMetricsEventOptional extends Pointer {
    static {
        Loader.load();
    }

    public FinanceMetricsEventOptional(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    @ByRef
    @Name({"value"})
    public native FinanceMetricsEvent get();

    public native boolean has_value();

    @ValueSetter
    public native FinanceMetricsEventOptional put(@ByRef FinanceMetricsEvent financeMetricsEvent);

    @ByRef
    @Name({"operator ="})
    public native FinanceMetricsEventOptional put(@ByRef FinanceMetricsEventOptional financeMetricsEventOptional);

    public native void reset();

    public FinanceMetricsEventOptional(FinanceMetricsEvent financeMetricsEvent) {
        this();
        put(financeMetricsEvent);
    }

    public FinanceMetricsEventOptional() {
        allocate();
    }
}
