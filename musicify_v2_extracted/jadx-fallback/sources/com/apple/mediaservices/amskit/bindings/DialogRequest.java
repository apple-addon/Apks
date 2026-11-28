package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class DialogRequest extends org.bytedeco.javacpp.Pointer {
    public static final byte actionSheet = 1;
    public static final byte alert = 0;

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public DialogRequest(@org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional r4, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::vector<AMSCore::DialogTextField>{}") com.apple.mediaservices.amskit.bindings.DialogTextFieldVector r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5)
            return
    }

    public DialogRequest(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional r4, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::vector<AMSCore::DialogTextField>{}") com.apple.mediaservices.amskit.bindings.DialogTextFieldVector r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional r3, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::vector<AMSCore::DialogTextField>{}") com.apple.mediaservices.amskit.bindings.DialogTextFieldVector r4);

    private native void allocate(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional r3, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::vector<AMSCore::DialogTextField>{}") com.apple.mediaservices.amskit.bindings.DialogTextFieldVector r4);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.DialogActionsVector getActions();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String getDefaultAction();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getMessage();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.FinanceMetricsEventOptional getMetricsEvent();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogRequest::Style"})
    public native byte getStyle();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.DialogTextFieldVector getTextFields();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getTitle();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getUserInfo();

    public native void setActions(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogActionsVector r1);

    public native void setDefaultAction(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    public native void setPreventsCancelActionStyle(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void setStyle(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogRequest::Style"}) byte r1);

    public native void setTextFields(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogTextFieldVector r1);
}
