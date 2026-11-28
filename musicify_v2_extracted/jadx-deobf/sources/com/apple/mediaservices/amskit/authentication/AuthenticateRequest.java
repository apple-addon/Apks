package com.apple.mediaservices.amskit.authentication;

import bi.C10077p;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.AuthContextOptional;
import com.apple.mediaservices.amskit.bindings.DialogActionsVector;
import com.apple.mediaservices.amskit.bindings.ToStringAdaptor;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.dialoghandling.DialogAction;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "getAccount", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getActions", "", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "getMessage", "", "getTitle", "getType", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "getAuthContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "Companion", "Type", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AuthenticateRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.AuthenticateRequest internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0086\nø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "request", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;", "", "block", "invoke", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Loi/l;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AuthenticateRequest invoke(AuthenticateRequest request, InterfaceC21233l<? super AuthenticateRequestBuilder, Unit> block) {
            C19981l.m26525g(request, "request");
            C19981l.m26525g(block, "block");
            AuthenticateRequestBuilder authenticateRequestBuilder = new AuthenticateRequestBuilder(request);
            block.invoke(authenticateRequestBuilder);
            return authenticateRequestBuilder.build();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Silent", "SilentPreferred", "Interactive", "toString", "", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Type {
        Silent((byte) 0),
        SilentPreferred((byte) 1),
        Interactive((byte) 2);

        private final byte value;
        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "value", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Type fromByte$AMSKit_fullRelease(byte value) {
                for (Type type : Type.getEntries()) {
                    if (type.getValue() == value) {
                        return type;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            private Companion() {
            }
        }

        Type(byte b10) {
            this.value = b10;
        }

        public static InterfaceC18961a<Type> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final byte getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return ToStringAdaptor.toStringAuthenticateRequestType(this.value);
        }
    }

    public AuthenticateRequest(com.apple.mediaservices.amskit.bindings.AuthenticateRequest internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final MediaAccount getAccount() {
        MediaAccountAdaptor account = this.internal.getAccount();
        if (account == null || account.isNull()) {
            return null;
        }
        return new MediaAccount(account);
    }

    public final List<DialogAction> getActions() {
        DialogActionsVector actions = this.internal.getActions();
        C19981l.m26524f(actions, "getActions(...)");
        ArrayList arrayList = new ArrayList(C10077p.m14397A(actions, 10));
        Iterator<com.apple.mediaservices.amskit.bindings.DialogAction> it = actions.iterator();
        while (it.hasNext()) {
            arrayList.add(new DialogAction(it.next()));
        }
        return arrayList;
    }

    public final AuthContext getAuthContext() {
        AuthContextOptional authContext = this.internal.getAuthContext();
        if (!authContext.has_value()) {
            return null;
        }
        com.apple.mediaservices.amskit.bindings.AuthContext authContext2 = authContext.get();
        C19981l.m26524f(authContext2, "get(...)");
        return new AuthContext(authContext2);
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.AuthenticateRequest getInternal() {
        return this.internal;
    }

    public final String getMessage() {
        return this.internal.getMessage();
    }

    public final String getTitle() {
        return this.internal.getTitle();
    }

    public final Type getType() {
        byte type = this.internal.getType();
        for (Type type2 : Type.getEntries()) {
            if (type2.getValue() == type) {
                return type2;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
