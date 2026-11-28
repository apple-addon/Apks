package com.apple.mediaservices.amskit.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\tJ\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "getAccount", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getActions", "", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "getMessage", "", "getTitle", "getType", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "getAuthContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "Companion", "Type", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthenticateRequest {
    public static final com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.AuthenticateRequest internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0086\nø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Companion;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "request", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequestBuilder;", "", "block", "invoke", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Loi/l;)Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amskit.authentication.AuthenticateRequest invoke(com.apple.mediaservices.amskit.authentication.AuthenticateRequest r1, p308oi.l<? super com.apple.mediaservices.amskit.authentication.AuthenticateRequestBuilder, kotlin.Unit> r2) {
                r0 = this;
                java.lang.String r0 = "request"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "block"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.authentication.AuthenticateRequestBuilder r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateRequestBuilder
                r0.<init>(r1)
                r2.invoke(r0)
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest r0 = r0.build()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Silent", "SilentPreferred", "Interactive", "toString", "", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Type extends java.lang.Enum<com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Companion Companion = null;
        public static final com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type Interactive = null;
        public static final com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type Silent = null;
        public static final com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type SilentPreferred = null;
        private final byte value;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "value", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type fromByte$AMSKit_fullRelease(byte r3) {
                    r2 = this;
                    hi.a r2 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.getEntries()
                    java.util.Iterator r2 = r2.iterator()
                L8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L1b
                    java.lang.Object r0 = r2.next()
                    com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r0 = (com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type) r0
                    byte r1 = r0.getValue$AMSKit_fullRelease()
                    if (r1 != r3) goto L8
                    return r0
                L1b:
                    java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                    java.lang.String r3 = "Collection contains no element matching the predicate."
                    r2.<init>(r3)
                    throw r2
            }
        }

        private static final /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type[] $values() {
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r0 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Silent
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r1 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.SilentPreferred
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r2 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Interactive
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type[] r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type
                java.lang.String r1 = "Silent"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Silent = r0
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type
                java.lang.String r1 = "SilentPreferred"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.SilentPreferred = r0
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type
                java.lang.String r1 = "Interactive"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Interactive = r0
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type[] r0 = $values()
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.$ENTRIES = r0
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type$Companion r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Companion = r0
                return
        }

        private Type(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type> r0 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r1 = (com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type[] values() {
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type[] r0 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type[] r0 = (com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type[]) r0
                return r0
        }

        public final byte getValue$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                byte r0 = r0.value
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.ToStringAdaptor.toStringAuthenticateRequestType(r0)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Companion r0 = new com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Companion = r0
            return
    }

    public AuthenticateRequest(com.apple.mediaservices.amskit.bindings.AuthenticateRequest r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequest r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r1.getAccount()
            if (r1 == 0) goto L14
            boolean r0 = r1.isNull()
            if (r0 != 0) goto L14
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = new com.apple.mediaservices.amskit.accounts.MediaAccount
            r0.<init>(r1)
            return r0
        L14:
            r1 = 0
            return r1
    }

    public final java.util.List<com.apple.mediaservices.amskit.dialoghandling.DialogAction> getActions() {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequest r3 = r3.internal
            com.apple.mediaservices.amskit.bindings.DialogActionsVector r3 = r3.getActions()
            java.lang.String r0 = "getActions(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L1a:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r3.next()
            com.apple.mediaservices.amskit.bindings.DialogAction r1 = (com.apple.mediaservices.amskit.bindings.DialogAction) r1
            com.apple.mediaservices.amskit.dialoghandling.DialogAction r2 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction
            r2.<init>(r1)
            r0.add(r2)
            goto L1a
        L2f:
            return r0
    }

    public final com.apple.mediaservices.amskit.authentication.AuthContext getAuthContext() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequest r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.AuthContextOptional r2 = r2.getAuthContext()
            boolean r0 = r2.has_value()
            if (r0 != 0) goto Le
            r2 = 0
            return r2
        Le:
            com.apple.mediaservices.amskit.authentication.AuthContext r0 = new com.apple.mediaservices.amskit.authentication.AuthContext
            com.apple.mediaservices.amskit.bindings.AuthContext r2 = r2.get()
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.AuthenticateRequest getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequest r0 = r0.internal
            return r0
    }

    public final java.lang.String getMessage() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequest r0 = r0.internal
            java.lang.String r0 = r0.getMessage()
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequest r0 = r0.internal
            java.lang.String r0 = r0.getTitle()
            return r0
    }

    public final com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type getType() {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.AuthenticateRequest r3 = r3.internal
            byte r3 = r3.getType()
            hi.a r0 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.getEntries()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.next()
            com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r1 = (com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type) r1
            byte r2 = r1.getValue$AMSKit_fullRelease()
            if (r2 != r3) goto Le
            return r1
        L21:
            java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection contains no element matching the predicate."
            r3.<init>(r0)
            throw r3
    }
}
