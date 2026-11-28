package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class FinanceMetricsEvent extends IMetricsProvider.Event {
    static {
        Loader.load();
    }

    public FinanceMetricsEvent(@ByRef @Const Session session, @StdString BytePointer bytePointer, @ByRef @Const BundleInfoWrapper bundleInfoWrapper) {
        super(null);
        allocate(session, bytePointer, bundleInfoWrapper);
    }

    private native void allocate(@ByRef @Const Session session, @StdString String str, @ByRef @Const BundleInfoWrapper bundleInfoWrapper);

    private native void allocate(@ByRef @Const Session session, @StdString BytePointer bytePointer, @ByRef @Const BundleInfoWrapper bundleInfoWrapper);

    @ByRef
    public native FinanceMetricsEvent withTargetId(@ByVal @OptionalStringAdapter String str);

    public FinanceMetricsEvent(@ByRef @Const Session session, @StdString String str, @ByRef @Const BundleInfoWrapper bundleInfoWrapper) {
        super(null);
        allocate(session, str, bundleInfoWrapper);
    }

    public FinanceMetricsEvent(Pointer pointer) {
        super(pointer);
    }
}
