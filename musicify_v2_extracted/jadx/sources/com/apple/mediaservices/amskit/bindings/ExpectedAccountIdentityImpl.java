package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<AMSCore::AccountIdentity, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAccountIdentityImpl extends NativeExpected<AccountIdentityImpl> {
    public ExpectedAccountIdentityImpl(AccountIdentityImpl accountIdentityImpl) {
        allocate(accountIdentityImpl);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::AccountIdentity, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::AccountIdentity, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AccountIdentityImpl accountIdentityImpl);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::AccountIdentity, AMSCore::Error>"})
    @Namespace("")
    public static native AccountIdentityImpl takeValue(@ByRef(true) ExpectedAccountIdentityImpl expectedAccountIdentityImpl);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AccountIdentityImpl value() {
        return takeValue(this);
    }

    public ExpectedAccountIdentityImpl(Error error) {
        allocate(error);
    }
}
