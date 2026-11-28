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
@Name({"AMSCore::CommerceAuthenticateTask::OptionsBuilder"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class CommerceAuthenticateTaskOptionsBuilder extends Pointer {
    static {
        Loader.load();
    }

    public CommerceAuthenticateTaskOptionsBuilder(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal BagService bagService, @StdString String str);

    private native void allocate(@ByVal BagService bagService, @StdString BytePointer bytePointer);

    private native void allocate(@ByRef @Const CommerceAuthenticateTaskOptions commerceAuthenticateTaskOptions);

    @ByVal
    public native CommerceAuthenticateTaskOptions build();

    @ByRef
    @Const
    public native CommerceAuthenticateTaskOptions peek();

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withAdditionalHTTPHeader(@ByRef @Const String str, @ByVal @OptionalStringAdapter String str2);

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withAdditionalHTTPHeaders(@ByVal IHTTPHeaderMap iHTTPHeaderMap);

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withCanMakeAccountActive(@Cast({"bool"}) boolean z10);

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withCredential(@Optional AccountCredential accountCredential);

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withHandler(@ByVal @SharedPtr IInterruptHandlerAdaptor iInterruptHandlerAdaptor);

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withIgnoreAccountConversion(@Cast({"bool"}) boolean z10);

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withType(@Cast({"AMSCore::AuthenticateRequest::Type"}) byte b10);

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withUserAgent(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withUserAgentSuffix(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withUserName(@StdString String str);

    @ByRef
    public native CommerceAuthenticateTaskOptionsBuilder withUserName(@StdString BytePointer bytePointer);

    public CommerceAuthenticateTaskOptionsBuilder(@ByRef @Const CommerceAuthenticateTaskOptions commerceAuthenticateTaskOptions) {
        super((Pointer) null);
        allocate(commerceAuthenticateTaskOptions);
    }

    public CommerceAuthenticateTaskOptionsBuilder(@ByVal BagService bagService, @StdString BytePointer bytePointer) {
        super((Pointer) null);
        allocate(bagService, bytePointer);
    }

    public CommerceAuthenticateTaskOptionsBuilder(@ByVal BagService bagService, @StdString String str) {
        super((Pointer) null);
        allocate(bagService, str);
    }
}
