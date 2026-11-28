package com.apple.mediaservices.amskit.dialoghandling;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001 B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B5\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u0004\u0010\u000fJ\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u000bH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006!"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/DialogTextField;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DialogTextField;)V", "keyboardType", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;", "isSecure", "", "placeholder", "", "text", "tag", "", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;ZLjava/lang/String;Ljava/lang/String;J)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/DialogTextField;", "()Z", "getPlaceholder", "()Ljava/lang/String;", "initialText", "getInitialText", "getTag", "()J", "getKeyboardType", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;", "equals", "other", "toString", "hashCode", "", "KeyboardType", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogTextField {
    private final java.lang.String initialText;
    private final com.apple.mediaservices.amskit.bindings.DialogTextField internal;
    private final boolean isSecure;
    private final com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType keyboardType;
    private final java.lang.String placeholder;
    private final long tag;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Alphanumeric", "Email", "Numeric", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum KeyboardType extends java.lang.Enum<com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType Alphanumeric = null;
        public static final com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Companion Companion = null;
        public static final com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType Email = null;
        public static final com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType Numeric = null;
        private final byte value;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogTextField$KeyboardType;", "byte", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType fromByte(byte r3) {
                    r2 = this;
                    hi.a r2 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.getEntries()
                    java.util.Iterator r2 = r2.iterator()
                L8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L1b
                    java.lang.Object r0 = r2.next()
                    com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r0 = (com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType) r0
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

        private static final /* synthetic */ com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType[] $values() {
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r0 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Alphanumeric
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r1 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Email
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r2 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Numeric
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType[] r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType
                java.lang.String r1 = "Alphanumeric"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Alphanumeric = r0
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType
                java.lang.String r1 = "Email"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Email = r0
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType
                java.lang.String r1 = "Numeric"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Numeric = r0
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType[] r0 = $values()
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.$ENTRIES = r0
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType$Companion r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Companion = r0
                return
        }

        private KeyboardType(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static final com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType fromByte(byte r1) {
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType$Companion r0 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Companion
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r1 = r0.fromByte(r1)
                return r1
        }

        public static p169hi.a<com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType> r0 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r1 = (com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType[] values() {
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType[] r0 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType[] r0 = (com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType[]) r0
                return r0
        }

        public final byte getValue$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }
    }

    public DialogTextField(com.apple.mediaservices.amskit.bindings.DialogTextField r3) {
            r2 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.internal = r3
            boolean r0 = r3.getIsSecure()
            r2.isSecure = r0
            java.lang.String r0 = r3.getPlaceholder()
            r2.placeholder = r0
            java.lang.String r0 = r3.getInitialText()
            r2.initialText = r0
            long r0 = r3.getTag()
            r2.tag = r0
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType$Companion r0 = com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType.Companion
            byte r3 = r3.getKeyboardType()
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r3 = r0.fromByte(r3)
            r2.keyboardType = r3
            return
    }

    public DialogTextField(com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType r9, boolean r10, java.lang.String r11, java.lang.String r12, long r13) {
            r8 = this;
            java.lang.String r0 = "keyboardType"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.mediaservices.amskit.bindings.DialogTextField r1 = new com.apple.mediaservices.amskit.bindings.DialogTextField
            byte r2 = r9.getValue$AMSKit_fullRelease()
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            r8.<init>(r1)
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.dialoghandling.DialogTextField
            if (r0 == 0) goto Lf
            com.apple.mediaservices.amskit.bindings.DialogTextField r1 = r1.internal
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField r2 = (com.apple.mediaservices.amskit.dialoghandling.DialogTextField) r2
            com.apple.mediaservices.amskit.bindings.DialogTextField r2 = r2.internal
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    public final java.lang.String getInitialText() {
            r0 = this;
            java.lang.String r0 = r0.initialText
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.DialogTextField getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogTextField r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.dialoghandling.DialogTextField.KeyboardType getKeyboardType() {
            r0 = this;
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r0 = r0.keyboardType
            return r0
    }

    public final java.lang.String getPlaceholder() {
            r0 = this;
            java.lang.String r0 = r0.placeholder
            return r0
    }

    public final long getTag() {
            r2 = this;
            long r0 = r2.tag
            return r0
    }

    public int hashCode() {
            r4 = this;
            boolean r0 = r4.isSecure
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.tag
            int r0 = F9.h.b(r0, r1, r2)
            java.lang.String r2 = r4.placeholder
            r3 = 0
            if (r2 == 0) goto L19
            int r2 = r2.hashCode()
            goto L1a
        L19:
            r2 = r3
        L1a:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r4.initialText
            if (r2 == 0) goto L24
            int r3 = r2.hashCode()
        L24:
            int r0 = r0 + r3
            int r0 = r0 * r1
            com.apple.mediaservices.amskit.dialoghandling.DialogTextField$KeyboardType r4 = r4.keyboardType
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final boolean isSecure() {
            r0 = this;
            boolean r0 = r0.isSecure
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogTextField r0 = r0.internal
            java.lang.String r0 = com.apple.mediaservices.amskit.bindings.ToStringAdaptor.toString(r0)
            return r0
    }
}
