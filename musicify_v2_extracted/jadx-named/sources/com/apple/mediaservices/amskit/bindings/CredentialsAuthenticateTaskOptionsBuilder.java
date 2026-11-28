package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.authentication.IInterruptHandlerAdaptor;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::CredentialsAuthenticateTask::OptionsBuilder"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class CredentialsAuthenticateTaskOptionsBuilder extends Pointer {
    static {
        Loader.load();
    }

    public CredentialsAuthenticateTaskOptionsBuilder(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal BagService bagService, @StdString String str);

    private native void allocate(@ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal BagService bagService, @StdString BytePointer bytePointer);

    @ByVal
    public native CredentialsAuthenticateTaskOptions build();

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withAOverride(@StdString String str);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withAOverride(@StdString BytePointer bytePointer);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withAdditionalHTTPHeader(@ByRef @Const String str, @ByVal @OptionalStringAdapter String str2);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withAdditionalHTTPHeaders(@ByVal IHTTPHeaderMap iHTTPHeaderMap);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withCanMakeAccountActive(@Cast({"bool"}) boolean z10);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withCredential(@Optional AccountCredential accountCredential);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withHandler(@ByVal @SharedPtr IInterruptHandlerAdaptor iInterruptHandlerAdaptor);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withIgnoreAccountConversion(@Cast({"bool"}) boolean z10);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withType(@Cast({"AMSCore::AuthenticateRequest::Type"}) byte b10);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withUserAgent(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withUserAgentSuffix(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withUserName(@StdString String str);

    @ByRef
    public native CredentialsAuthenticateTaskOptionsBuilder withUserName(@StdString BytePointer bytePointer);

    public CredentialsAuthenticateTaskOptionsBuilder(@ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal BagService bagService, @StdString BytePointer bytePointer) {
        super((Pointer) null);
        allocate(idMSBagService, bagService, bytePointer);
    }

    public CredentialsAuthenticateTaskOptionsBuilder(@ByVal @SharedPtr IdMSBagService idMSBagService, @ByVal BagService bagService, @StdString String str) {
        super((Pointer) null);
        allocate(idMSBagService, bagService, str);
    }
}
