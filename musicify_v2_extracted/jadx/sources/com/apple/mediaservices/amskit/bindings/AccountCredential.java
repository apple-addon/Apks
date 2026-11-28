package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class AccountCredential extends Pointer {
    public static final byte ckToken = 2;
    public static final byte passwordEquivalentToken = 0;
    public static final byte rawPassword = 1;

    static {
        Loader.load();
    }

    public AccountCredential(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@StdString String str, @Cast({"AMSCore::AccountCredential::Type"}) byte b10);

    private native void allocate(@StdString BytePointer bytePointer, @Cast({"AMSCore::AccountCredential::Type"}) byte b10);

    public native AccountCredential token(BytePointer bytePointer);

    @StdString
    public native BytePointer token();

    @Cast({"AMSCore::AccountCredential::Type"})
    public native byte type();

    public native AccountCredential type(byte b10);

    public AccountCredential(@StdString BytePointer bytePointer, @Cast({"AMSCore::AccountCredential::Type"}) byte b10) {
        super((Pointer) null);
        allocate(bytePointer, b10);
    }

    public AccountCredential(@StdString String str, @Cast({"AMSCore::AccountCredential::Type"}) byte b10) {
        super((Pointer) null);
        allocate(str, b10);
    }
}
