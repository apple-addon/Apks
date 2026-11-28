package com.apple.mediaservices.amskit.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0001\u0016B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AccountCredential;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AccountCredential;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AccountCredential;)V", "token", "", "type", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AccountCredential;", "value", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "getType", "()Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;", "setType", "(Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;)V", "Type", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountCredential {
    private final com.apple.mediaservices.amskit.bindings.AccountCredential internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;", "", "internal", "", "<init>", "(Ljava/lang/String;IB)V", "getInternal$AMSKit_fullRelease", "()B", "PasswordEquivalentToken", "RawPassword", "CKToken", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Type extends java.lang.Enum<com.apple.mediaservices.amskit.authentication.AccountCredential.Type> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.authentication.AccountCredential.Type[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.authentication.AccountCredential.Type CKToken = null;
        public static final com.apple.mediaservices.amskit.authentication.AccountCredential.Type.Companion Companion = null;
        public static final com.apple.mediaservices.amskit.authentication.AccountCredential.Type PasswordEquivalentToken = null;
        public static final com.apple.mediaservices.amskit.authentication.AccountCredential.Type RawPassword = null;
        private final byte internal;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/authentication/AccountCredential$Type;", "value", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final com.apple.mediaservices.amskit.authentication.AccountCredential.Type fromByte$AMSKit_fullRelease(byte r3) {
                    r2 = this;
                    hi.a r2 = com.apple.mediaservices.amskit.authentication.AccountCredential.Type.getEntries()
                    java.util.Iterator r2 = r2.iterator()
                L8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L1b
                    java.lang.Object r0 = r2.next()
                    com.apple.mediaservices.amskit.authentication.AccountCredential$Type r0 = (com.apple.mediaservices.amskit.authentication.AccountCredential.Type) r0
                    byte r1 = r0.getInternal$AMSKit_fullRelease()
                    if (r1 != r3) goto L8
                    return r0
                L1b:
                    java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                    java.lang.String r3 = "Collection contains no element matching the predicate."
                    r2.<init>(r3)
                    throw r2
            }
        }

        private static final /* synthetic */ com.apple.mediaservices.amskit.authentication.AccountCredential.Type[] $values() {
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type r0 = com.apple.mediaservices.amskit.authentication.AccountCredential.Type.PasswordEquivalentToken
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type r1 = com.apple.mediaservices.amskit.authentication.AccountCredential.Type.RawPassword
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type r2 = com.apple.mediaservices.amskit.authentication.AccountCredential.Type.CKToken
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type[] r0 = new com.apple.mediaservices.amskit.authentication.AccountCredential.Type[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type r0 = new com.apple.mediaservices.amskit.authentication.AccountCredential$Type
                java.lang.String r1 = "PasswordEquivalentToken"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.authentication.AccountCredential.Type.PasswordEquivalentToken = r0
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type r0 = new com.apple.mediaservices.amskit.authentication.AccountCredential$Type
                java.lang.String r1 = "RawPassword"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.authentication.AccountCredential.Type.RawPassword = r0
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type r0 = new com.apple.mediaservices.amskit.authentication.AccountCredential$Type
                java.lang.String r1 = "CKToken"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.authentication.AccountCredential.Type.CKToken = r0
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type[] r0 = $values()
                com.apple.mediaservices.amskit.authentication.AccountCredential.Type.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.authentication.AccountCredential.Type.$ENTRIES = r0
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type$Companion r0 = new com.apple.mediaservices.amskit.authentication.AccountCredential$Type$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.authentication.AccountCredential.Type.Companion = r0
                return
        }

        private Type(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.internal = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.authentication.AccountCredential.Type> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.authentication.AccountCredential.Type.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.authentication.AccountCredential.Type valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.authentication.AccountCredential$Type> r0 = com.apple.mediaservices.amskit.authentication.AccountCredential.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type r1 = (com.apple.mediaservices.amskit.authentication.AccountCredential.Type) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.authentication.AccountCredential.Type[] values() {
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type[] r0 = com.apple.mediaservices.amskit.authentication.AccountCredential.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.authentication.AccountCredential$Type[] r0 = (com.apple.mediaservices.amskit.authentication.AccountCredential.Type[]) r0
                return r0
        }

        public final byte getInternal$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.internal
                return r0
        }
    }

    public AccountCredential(com.apple.mediaservices.amskit.bindings.AccountCredential r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public AccountCredential(java.lang.String r2, com.apple.mediaservices.amskit.authentication.AccountCredential.Type r3) {
            r1 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.AccountCredential r0 = new com.apple.mediaservices.amskit.bindings.AccountCredential
            byte r3 = r3.getInternal$AMSKit_fullRelease()
            r0.<init>(r2, r3)
            r1.<init>(r0)
            return
    }

    public final com.apple.mediaservices.amskit.bindings.AccountCredential getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AccountCredential r0 = r0.internal
            return r0
    }

    public final java.lang.String getToken() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AccountCredential r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.token()
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            return r0
    }

    public final com.apple.mediaservices.amskit.authentication.AccountCredential.Type getType() {
            r1 = this;
            com.apple.mediaservices.amskit.authentication.AccountCredential$Type$Companion r0 = com.apple.mediaservices.amskit.authentication.AccountCredential.Type.Companion
            com.apple.mediaservices.amskit.bindings.AccountCredential r1 = r1.internal
            byte r1 = r1.type()
            com.apple.mediaservices.amskit.authentication.AccountCredential$Type r1 = r0.fromByte$AMSKit_fullRelease(r1)
            return r1
    }

    public final void setToken(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer
            r0.<init>(r2)
            com.apple.mediaservices.amskit.bindings.AccountCredential r1 = r1.internal     // Catch: java.lang.Throwable -> L13
            r1.token(r0)     // Catch: java.lang.Throwable -> L13
            r0.close()
            return
        L13:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L15
        L15:
            r2 = move-exception
            N5.b0.b(r0, r1)
            throw r2
    }

    public final void setType(com.apple.mediaservices.amskit.authentication.AccountCredential.Type r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.AccountCredential r1 = r1.internal
            byte r2 = r2.getInternal$AMSKit_fullRelease()
            r1.type(r2)
            return
    }
}
