package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<AMSCore::DialogResult, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedDialogResult extends NativeExpected<DialogResult> {
    public ExpectedDialogResult(DialogResult dialogResult) {
        allocate(dialogResult);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::DialogResult, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) DialogResult dialogResult);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::DialogResult, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::DialogResult, AMSCore::Error>"})
    @Namespace("")
    public static native DialogResult takeValue(@ByRef(true) ExpectedDialogResult expectedDialogResult);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public DialogResult value() {
        return takeValue(this);
    }

    public ExpectedDialogResult(Error error) {
        allocate(error);
    }
}
