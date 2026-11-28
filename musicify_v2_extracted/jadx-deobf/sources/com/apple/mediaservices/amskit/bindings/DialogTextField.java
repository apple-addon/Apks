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
public class DialogTextField extends Pointer {
    public static final byte alphanumeric = 0;
    public static final byte email = 1;
    public static final byte numeric = 2;

    static {
        Loader.load();
    }

    public DialogTextField(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@Cast({"AMSCore::DialogTextField::KeyboardType"}) byte b10, @Cast({"bool"}) boolean z10, @ByVal @OptionalStringAdapter String str, @ByVal @OptionalStringAdapter String str2, @Cast({"std::int64_t"}) long j10);

    @Cast({"bool"})
    @Name({"operator =="})
    public native boolean equals(@ByRef @Const DialogTextField dialogTextField);

    @ByVal
    @OptionalStringAdapter
    public native String getInitialText();

    @Cast({"bool"})
    public native boolean getIsSecure();

    @Cast({"AMSCore::DialogTextField::KeyboardType"})
    public native byte getKeyboardType();

    @ByVal
    @OptionalStringAdapter
    public native String getPlaceholder();

    @Cast({"std::int64_t"})
    public native long getTag();

    public DialogTextField(@Cast({"AMSCore::DialogTextField::KeyboardType"}) byte b10, @Cast({"bool"}) boolean z10, @ByVal @OptionalStringAdapter String str, @ByVal @OptionalStringAdapter String str2, @Cast({"std::int64_t"}) long j10) {
        super((Pointer) null);
        allocate(b10, z10, str, str2, j10);
    }
}
