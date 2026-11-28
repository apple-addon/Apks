package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class DialogTextField extends org.bytedeco.javacpp.Pointer {
    public static final byte alphanumeric = 0;
    public static final byte email = 1;
    public static final byte numeric = 2;

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public DialogTextField(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogTextField::KeyboardType"}) byte r2, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r3, @org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r4, @org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r5, @org.bytedeco.javacpp.annotation.Cast({"std::int64_t"}) long r6) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5, r6)
            return
    }

    public DialogTextField(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogTextField::KeyboardType"}) byte r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2, @org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r4, @org.bytedeco.javacpp.annotation.Cast({"std::int64_t"}) long r5);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator =="})
    public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.DialogTextField r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String getInitialText();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsSecure();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::DialogTextField::KeyboardType"})
    public native byte getKeyboardType();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String getPlaceholder();

    @org.bytedeco.javacpp.annotation.Cast({"std::int64_t"})
    public native long getTag();
}
