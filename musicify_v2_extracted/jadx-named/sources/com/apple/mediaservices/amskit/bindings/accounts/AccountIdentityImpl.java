package com.apple.mediaservices.amskit.bindings.accounts;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.bindings.OptionalStringAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Accounts/AccountIdentity.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B#\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0011\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0013\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\r\u001a\u00020\u0000H\u0082 J\t\u0010\u0011\u001a\u00020\u0006H\u0087 J\t\u0010\u0012\u001a\u00020\bH\u0086 J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0087 J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\u0013\u0010\u0019\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0000H\u0083 ¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "Lorg/bytedeco/javacpp/Pointer;", "p", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", AccountProperties.AltDSID, "", AccountProperties.DSID, "", "username", "(Ljava/lang/String;JLjava/lang/String;)V", "(JLjava/lang/String;)V", "(Ljava/lang/String;)V", "accountIdentityImpl", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V", "allocate", "", "getUsername", "getDSID", "getAltDSID", "equals", "", "other", "", "toString", "isEqual", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"AccountIdentity"})
public final class AccountIdentityImpl extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0013\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u0005H\u0083 ¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;", "", "<init>", "()V", "getEmptyAccountIdentity", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "getLocalAccountIdentity", "toString", "", "other", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Name({"toString"})
        @Namespace("::AMSCore")
        @StdString
        public final String toString(@ByRef AccountIdentityImpl other) {
            return AccountIdentityImpl.toString(other);
        }

        @ByVal
        public final AccountIdentityImpl getEmptyAccountIdentity() {
            return AccountIdentityImpl.getEmptyAccountIdentity();
        }

        @ByVal
        public final AccountIdentityImpl getLocalAccountIdentity() {
            return AccountIdentityImpl.getLocalAccountIdentity();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountIdentityImpl(Pointer p8) {
        super(p8);
        C19981l.m26525g(p8, "p");
    }

    private final native void allocate(long dsid, String username);

    private final native void allocate(@ByRef AccountIdentityImpl accountIdentityImpl);

    private final native void allocate(String username);

    private final native void allocate(String altDSID, long dsid, String username);

    @ByVal
    public static final native AccountIdentityImpl getEmptyAccountIdentity();

    @ByVal
    public static final native AccountIdentityImpl getLocalAccountIdentity();

    @Cast({"bool"})
    @Name({"operator=="})
    private final native boolean isEqual(@ByRef AccountIdentityImpl other);

    /* JADX INFO: Access modifiers changed from: private */
    @Name({"toString"})
    @Namespace("::AMSCore")
    @StdString
    public static final native String toString(@ByRef AccountIdentityImpl accountIdentityImpl);

    @Override // org.bytedeco.javacpp.Pointer
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof AccountIdentityImpl) {
            return isEqual((AccountIdentityImpl) other);
        }
        return false;
    }

    @OptionalStringAdapter
    public final native String getAltDSID();

    public final native long getDSID();

    @StdString
    public final native String getUsername();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public String toString() {
        return INSTANCE.toString(this);
    }

    public AccountIdentityImpl(String str, long j10, String username) {
        C19981l.m26525g(username, "username");
        if (str != null) {
            allocate(str, j10, username);
        } else {
            allocate(j10, username);
        }
    }

    public AccountIdentityImpl(long j10, String username) {
        C19981l.m26525g(username, "username");
        allocate(j10, username);
    }

    public AccountIdentityImpl(String username) {
        C19981l.m26525g(username, "username");
        allocate(username);
    }

    public AccountIdentityImpl(AccountIdentityImpl accountIdentityImpl) {
        C19981l.m26525g(accountIdentityImpl, "accountIdentityImpl");
        allocate(accountIdentityImpl);
    }
}
