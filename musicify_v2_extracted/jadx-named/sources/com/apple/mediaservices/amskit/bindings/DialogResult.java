package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class DialogResult extends Pointer {
    static {
        Loader.load();
    }

    public DialogResult(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    public static native ExpectedDialogResult make(@ByRef @Const DialogRequest dialogRequest, @StdString String str);

    @ByVal
    public static native ExpectedDialogResult make(@ByRef @Const DialogRequest dialogRequest, @StdString String str, @ByVal(nullValue = "AMSCore::DialogResult::TextFieldValues{}") @Cast({"AMSCore::DialogResult::TextFieldValues*"}) StringVector stringVector);

    @ByVal
    public static native ExpectedDialogResult make(@ByRef @Const DialogRequest dialogRequest, @StdString BytePointer bytePointer);

    @ByVal
    public static native ExpectedDialogResult make(@ByRef @Const DialogRequest dialogRequest, @StdString BytePointer bytePointer, @ByVal(nullValue = "AMSCore::DialogResult::TextFieldValues{}") @Cast({"AMSCore::DialogResult::TextFieldValues*"}) StringVector stringVector);

    @ByVal
    @SharedPtr
    public native DialogAction getSelectedAction();

    @ByRef
    @Cast({"const AMSCore::DialogResult::TextFieldValues*"})
    public native StringVector getTextFieldValues();
}
