package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class AuthenticateRequest extends Pointer {
    public static final byte interactive = 2;
    public static final byte silent = 0;
    public static final byte silentPreferred = 1;

    static {
        Loader.load();
    }

    public AuthenticateRequest(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @ByPtr
    @SharedPtr
    public native MediaAccountAdaptor getAccount();

    @ByRef
    @Const
    public native DialogActionsVector getActions();

    @ByRef
    @Const
    public native AuthContextOptional getAuthContext();

    @ByVal
    @ByPtr
    @SharedPtr
    public native IBag getBag();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getMessage();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getTitle();

    @Cast({"AMSCore::AuthenticateRequest::Type"})
    public native byte getType();
}
