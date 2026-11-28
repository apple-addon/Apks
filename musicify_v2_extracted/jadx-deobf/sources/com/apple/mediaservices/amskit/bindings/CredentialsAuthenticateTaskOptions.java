package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::CredentialsAuthenticateTask::Options"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class CredentialsAuthenticateTaskOptions extends CommerceAuthenticateTaskOptions {
    static {
        Loader.load();
    }

    public CredentialsAuthenticateTaskOptions(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef(true) CredentialsAuthenticateTaskOptions credentialsAuthenticateTaskOptions);

    @ByVal
    @SharedPtr
    public native IdMSBagService getIdMSBagService();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getOverrideA();

    public CredentialsAuthenticateTaskOptions(@ByRef(true) CredentialsAuthenticateTaskOptions credentialsAuthenticateTaskOptions) {
        super((Pointer) null);
        allocate(credentialsAuthenticateTaskOptions);
    }
}
