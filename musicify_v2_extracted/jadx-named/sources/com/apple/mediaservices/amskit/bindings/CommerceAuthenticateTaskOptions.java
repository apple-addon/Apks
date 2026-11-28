package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::CommerceAuthenticateTask::Options"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class CommerceAuthenticateTaskOptions extends Pointer {
    static {
        Loader.load();
    }

    public CommerceAuthenticateTaskOptions(Pointer pointer) {
        super(pointer);
    }

    @NoException(true)
    private native void allocate(@ByRef(true) CommerceAuthenticateTaskOptions commerceAuthenticateTaskOptions);

    @ByRef
    @Const
    public native IHTTPHeaderMap getAdditionalHTTPHeaders();

    @ByRef
    public native BagService getBagService();

    @Cast({"bool"})
    public native boolean getCanMakeAccountActive();

    @Optional
    public native AccountCredential getCredential();

    @StdString
    public native BytePointer getDebugReason();

    @Cast({"bool"})
    public native boolean getIgnoreAccountConversion();

    @Cast({"AMSCore::AuthenticateRequest::Type"})
    public native byte getType();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getUserAgent();

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getUserAgentSuffix();

    @StdString
    public native BytePointer getUserName();

    @ByRef
    @Name({"operator ="})
    public native CommerceAuthenticateTaskOptions put(@ByRef(true) CommerceAuthenticateTaskOptions commerceAuthenticateTaskOptions);

    public CommerceAuthenticateTaskOptions(@ByRef(true) CommerceAuthenticateTaskOptions commerceAuthenticateTaskOptions) {
        super((Pointer) null);
        allocate(commerceAuthenticateTaskOptions);
    }
}
