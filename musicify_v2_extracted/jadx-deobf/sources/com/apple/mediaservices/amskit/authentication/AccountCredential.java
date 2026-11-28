package com.apple.mediaservices.amskit.authentication;

import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p279N5.C3874b0;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AccountCredential;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AccountCredential;)V", MVPDLinkQueryParameters.TOKEN, "", "type", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AccountCredential;", "value", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "getType", "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;", "setType", "(Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;)V", "Type", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountCredential {
    private final com.apple.mediaservices.amskit.bindings.AccountCredential internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;", "", "internal", "", "<init>", "(Ljava/lang/String;IB)V", "getInternal$AMSKit_fullRelease", "()B", "PasswordEquivalentToken", "RawPassword", "CKToken", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Type {
        PasswordEquivalentToken((byte) 0),
        RawPassword((byte) 1),
        CKToken((byte) 2);

        private final byte internal;
        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;", "value", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Type fromByte$AMSKit_fullRelease(byte value) {
                for (Type type : Type.getEntries()) {
                    if (type.getInternal() == value) {
                        return type;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        Type(byte b10) {
            this.internal = b10;
        }

        public static InterfaceC18961a<Type> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
        public final byte getInternal() {
            return this.internal;
        }
    }

    public AccountCredential(com.apple.mediaservices.amskit.bindings.AccountCredential internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.AccountCredential getInternal() {
        return this.internal;
    }

    public final String getToken() {
        return BytePointerUtilsKt.stringOrEmpty(this.internal.token());
    }

    public final Type getType() {
        return Type.INSTANCE.fromByte$AMSKit_fullRelease(this.internal.type());
    }

    public final void setToken(String value) throws Exception {
        C19981l.m26525g(value, "value");
        BytePointer bytePointer = new BytePointer(value);
        try {
            this.internal.token(bytePointer);
            bytePointer.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(bytePointer, th2);
                throw th3;
            }
        }
    }

    public final void setType(Type value) {
        C19981l.m26525g(value, "value");
        this.internal.type(value.getInternal());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountCredential(String token, Type type) {
        this(new com.apple.mediaservices.amskit.bindings.AccountCredential(token, type.getInternal()));
        C19981l.m26525g(token, "token");
        C19981l.m26525g(type, "type");
    }
}
