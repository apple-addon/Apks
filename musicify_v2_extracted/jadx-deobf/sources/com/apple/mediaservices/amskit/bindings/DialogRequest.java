package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class DialogRequest extends Pointer {
    public static final byte actionSheet = 1;
    public static final byte alert = 0;

    static {
        Loader.load();
    }

    public DialogRequest(@StdString BytePointer bytePointer, @StdString BytePointer bytePointer2, @ByVal FinanceMetricsEventOptional financeMetricsEventOptional, @ByVal(nullValue = "std::vector<AMSCore::DialogTextField>{}") DialogTextFieldVector dialogTextFieldVector) {
        super((Pointer) null);
        allocate(bytePointer, bytePointer2, financeMetricsEventOptional, dialogTextFieldVector);
    }

    private native void allocate(@StdString String str, @StdString String str2, @ByVal FinanceMetricsEventOptional financeMetricsEventOptional, @ByVal(nullValue = "std::vector<AMSCore::DialogTextField>{}") DialogTextFieldVector dialogTextFieldVector);

    private native void allocate(@StdString BytePointer bytePointer, @StdString BytePointer bytePointer2, @ByVal FinanceMetricsEventOptional financeMetricsEventOptional, @ByVal(nullValue = "std::vector<AMSCore::DialogTextField>{}") DialogTextFieldVector dialogTextFieldVector);

    @ByRef
    public native DialogActionsVector getActions();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getDefaultAction();

    @StdString
    public native BytePointer getMessage();

    @ByRef
    @Const
    public native FinanceMetricsEventOptional getMetricsEvent();

    @Cast({"AMSCore::DialogRequest::Style"})
    public native byte getStyle();

    @ByVal
    public native DialogTextFieldVector getTextFields();

    @StdString
    public native BytePointer getTitle();

    @ByRef
    public native AMSAnyMapImpl getUserInfo();

    public native void setActions(@ByVal DialogActionsVector dialogActionsVector);

    public native void setDefaultAction(@ByVal @OptionalStringAdapter String str);

    public native void setPreventsCancelActionStyle(@Cast({"bool"}) boolean z10);

    public native void setStyle(@Cast({"AMSCore::DialogRequest::Style"}) byte b10);

    public native void setTextFields(@ByVal DialogTextFieldVector dialogTextFieldVector);

    public DialogRequest(@StdString String str, @StdString String str2, @ByVal FinanceMetricsEventOptional financeMetricsEventOptional, @ByVal(nullValue = "std::vector<AMSCore::DialogTextField>{}") DialogTextFieldVector dialogTextFieldVector) {
        super((Pointer) null);
        allocate(str, str2, financeMetricsEventOptional, dialogTextFieldVector);
    }
}
