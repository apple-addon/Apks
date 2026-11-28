package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Accounts/AccountIdentity.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B#\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0003\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0011\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0006H\u0082 J\u0013\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\r\u001a\u00020\u0000H\u0082 J\t\u0010\u0011\u001a\u00020\u0006H\u0087 J\t\u0010\u0012\u001a\u00020\bH\u0086 J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0087 J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0006H\u0016J\u0013\u0010\u0019\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0000H\u0083 ¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "Lorg/bytedeco/javacpp/Pointer;", "p", "<init>", "(Lorg/bytedeco/javacpp/Pointer;)V", "altDSID", "", "dsid", "", "username", "(Ljava/lang/String;JLjava/lang/String;)V", "(JLjava/lang/String;)V", "(Ljava/lang/String;)V", "accountIdentityImpl", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V", "allocate", "", "getUsername", "getDSID", "getAltDSID", "equals", "", "other", "", "toString", "isEqual", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"AccountIdentity"})
public final class AccountIdentityImpl extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\u0013\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u0005H\u0083 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl$Companion;", "", "<init>", "()V", "getEmptyAccountIdentity", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "getLocalAccountIdentity", "toString", "", "other", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static final /* synthetic */ java.lang.String access$toString(com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl.Companion r0, com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1) {
                java.lang.String r0 = r0.toString(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"toString"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        @org.bytedeco.javacpp.annotation.StdString
        private final java.lang.String toString(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1) {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl.access$toString(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public final com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl getEmptyAccountIdentity() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0 = com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl.getEmptyAccountIdentity()
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public final com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl getLocalAccountIdentity() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0 = com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl.getLocalAccountIdentity()
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl$Companion r0 = new com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl.Companion = r0
            return
    }

    public AccountIdentityImpl(long r2, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.allocate(r2, r4)
            return
    }

    public AccountIdentityImpl(com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2) {
            r1 = this;
            java.lang.String r0 = "accountIdentityImpl"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    public AccountIdentityImpl(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2)
            return
    }

    public AccountIdentityImpl(java.lang.String r2, long r3, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            if (r2 == 0) goto Le
            r1.allocate(r2, r3, r5)
            return
        Le:
            r1.allocate(r3, r5)
            return
    }

    public AccountIdentityImpl(org.bytedeco.javacpp.Pointer r2) {
            r1 = this;
            java.lang.String r0 = "p"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            return
    }

    public static final /* synthetic */ java.lang.String access$toString(com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0) {
            java.lang.String r0 = toString(r0)
            return r0
    }

    private final native void allocate(long r1, java.lang.String r3);

    private final native void allocate(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

    private final native void allocate(java.lang.String r1);

    private final native void allocate(java.lang.String r1, long r2, java.lang.String r4);

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl getEmptyAccountIdentity();

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl getLocalAccountIdentity();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    private final native boolean isEqual(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

    @org.bytedeco.javacpp.annotation.Name({"toString"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    private static final native java.lang.String toString(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0);

    @Override // org.bytedeco.javacpp.Pointer
    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = (com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl) r2
            boolean r1 = r1.isEqual(r2)
            return r1
    }

    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public final native java.lang.String getAltDSID();

    public final native long getDSID();

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getUsername();

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public java.lang.String toString() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl$Companion r0 = com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl.Companion
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl.Companion.access$toString(r0, r1)
            return r1
    }
}
