package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AccountCredential extends org.bytedeco.javacpp.Pointer {
    public static final byte ckToken = 2;
    public static final byte passwordEquivalentToken = 0;
    public static final byte rawPassword = 1;

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AccountCredential(@org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::AccountCredential::Type"}) byte r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3)
            return
    }

    public AccountCredential(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::AccountCredential::Type"}) byte r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3)
            return
    }

    public AccountCredential(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::AccountCredential::Type"}) byte r2);

    private native void allocate(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::AccountCredential::Type"}) byte r2);

    public native com.apple.mediaservices.amskit.bindings.AccountCredential token(org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer token();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::AccountCredential::Type"})
    public native byte type();

    public native com.apple.mediaservices.amskit.bindings.AccountCredential type(byte r1);
}
