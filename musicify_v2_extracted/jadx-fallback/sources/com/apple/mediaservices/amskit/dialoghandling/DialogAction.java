package com.apple.mediaservices.amskit.dialoghandling;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\nB!\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\rJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0012\u001a\u00020\bJ\u0006\u0010\u0013\u001a\u00020\fJ\u0006\u0010\u0014\u001a\u00020\bJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u001a\u001a\u00020\bR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/DialogAction;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogActionBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DialogAction;)V", "title", "", "targetIdForMetrics", "(Ljava/lang/String;Ljava/lang/String;)V", "style", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;Ljava/lang/String;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/DialogAction;", "getDeepLink", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;", "getIdentifier", "getStyle", "getTitle", "getUserInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "setDeepLink", "", "deepLink", "getTargetId", "Style", "DeepLink", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DialogAction {
    private final com.apple.mediaservices.amskit.bindings.DialogAction internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u0019B\u0015\b\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR$\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;", "Lcom/apple/mediaservices/amskit/dialoghandling/DeepLinkBinding;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;)V", "url", "Ljava/net/URL;", "behavior", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;", "inferDestination", "", "value", "getUrl", "()Ljava/net/URL;", "setUrl", "(Ljava/net/URL;)V", "getBehavior", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;", "setBehavior", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;)V", "Behavior", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DeepLink {
        private final com.apple.mediaservices.amskit.bindings.DialogAction.DeepLink internal;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$DeepLink$Behavior;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "None", "InferDestination", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final enum Behavior extends java.lang.Enum<com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior> {
            private static final /* synthetic */ p169hi.a $ENTRIES = null;
            private static final /* synthetic */ com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior[] $VALUES = null;
            public static final com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior InferDestination = null;
            public static final com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior None = null;
            private final byte value;

            private static final /* synthetic */ com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior[] $values() {
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior r0 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior.None
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior r1 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior.InferDestination
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior[] r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior[]{r0, r1}
                    return r0
            }

            static {
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior
                    java.lang.String r1 = "None"
                    r2 = 0
                    r0.<init>(r1, r2, r2)
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior.None = r0
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior
                    java.lang.String r1 = "InferDestination"
                    r2 = 1
                    r0.<init>(r1, r2, r2)
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior.InferDestination = r0
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior[] r0 = $values()
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior.$VALUES = r0
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior.$ENTRIES = r0
                    return
            }

            private Behavior(java.lang.String r1, int r2, byte r3) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    r0.value = r3
                    return
            }

            public static p169hi.a<com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior> getEntries() {
                    hi.a r0 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior.$ENTRIES
                    return r0
            }

            public static com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior> r0 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior r1 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior) r1
                    return r1
            }

            public static com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior[] values() {
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior[] r0 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior[] r0 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior[]) r0
                    return r0
            }

            public final byte getValue$AMSKit_fullRelease() {
                    r0 = this;
                    byte r0 = r0.value
                    return r0
            }
        }

        public DeepLink(com.apple.mediaservices.amskit.bindings.DialogAction.DeepLink r2) {
                r1 = this;
                java.lang.String r0 = "internal"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.internal = r2
                return
        }

        public DeepLink(java.net.URL r2, com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior r3) {
                r1 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "behavior"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.bindings.DialogAction$DeepLink r0 = new com.apple.mediaservices.amskit.bindings.DialogAction$DeepLink
                com.apple.mediaservices.amskit.bindings.AMSURL r2 = com.apple.mediaservices.amskit.bindings.AMSURLKt.toAMSURL(r2)
                byte r3 = r3.getValue$AMSKit_fullRelease()
                r0.<init>(r2, r3)
                r1.<init>(r0)
                return
        }

        public final com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior getBehavior() {
                r4 = this;
                hi.a r0 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior.getEntries()
                java.util.Iterator r0 = r0.iterator()
            L8:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L21
                java.lang.Object r1 = r0.next()
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink$Behavior r1 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior) r1
                com.apple.mediaservices.amskit.bindings.DialogAction$DeepLink r2 = r4.internal
                byte r2 = r2.behavior()
                byte r3 = r1.getValue$AMSKit_fullRelease()
                if (r2 != r3) goto L8
                return r1
            L21:
                java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
                java.lang.String r0 = "Collection contains no element matching the predicate."
                r4.<init>(r0)
                throw r4
        }

        public final com.apple.mediaservices.amskit.bindings.DialogAction.DeepLink getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.DialogAction$DeepLink r0 = r0.internal
                return r0
        }

        public final java.net.URL getUrl() {
                r1 = this;
                java.net.URL r0 = new java.net.URL
                com.apple.mediaservices.amskit.bindings.DialogAction$DeepLink r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.AMSURL r1 = r1.url()
                java.lang.String r1 = r1.getStringRepresentation()
                r0.<init>(r1)
                return r0
        }

        public final boolean inferDestination() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.DialogAction$DeepLink r0 = r0.internal
                boolean r0 = r0.inferDestination()
                return r0
        }

        public final void setBehavior(com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink.Behavior r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.DialogAction$DeepLink r1 = r1.internal
                byte r2 = r2.getValue$AMSKit_fullRelease()
                r1.behavior(r2)
                return
        }

        public final void setUrl(java.net.URL r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.DialogAction$DeepLink r1 = r1.internal
                com.apple.mediaservices.amskit.bindings.AMSURL r2 = com.apple.mediaservices.amskit.bindings.AMSURLKt.toAMSURL(r2)
                r1.url(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction$Style;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Cancel", "Destructive", "Normal", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Style extends java.lang.Enum<com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style Cancel = null;
        public static final com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style Destructive = null;
        public static final com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style Normal = null;
        private final byte value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style[] $values() {
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r0 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.Cancel
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r1 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.Destructive
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r2 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.Normal
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style[] r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style
                java.lang.String r1 = "Cancel"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.Cancel = r0
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style
                java.lang.String r1 = "Destructive"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.Destructive = r0
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style
                java.lang.String r1 = "Normal"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.Normal = r0
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style[] r0 = $values()
                com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.$ENTRIES = r0
                return
        }

        private Style(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style> r0 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r1 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style[] values() {
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style[] r0 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style[] r0 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style[]) r0
                return r0
        }

        public final byte getValue$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }
    }

    public DialogAction(com.apple.mediaservices.amskit.bindings.DialogAction r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public DialogAction(java.lang.String r4, com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style r5, java.lang.String r6) {
            r3 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "targetIdForMetrics"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.mediaservices.amskit.bindings.StringView$Companion r0 = com.apple.mediaservices.amskit.bindings.StringView.Companion
            org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer
            r0.<init>(r4)
            com.apple.mediaservices.amskit.bindings.StringView r1 = new com.apple.mediaservices.amskit.bindings.StringView     // Catch: java.lang.Throwable -> L3a
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L3a
            r2 = 0
            r1.<init>(r0, r4, r2)     // Catch: java.lang.Throwable -> L3a
            com.apple.mediaservices.amskit.bindings.DialogAction r4 = new com.apple.mediaservices.amskit.bindings.DialogAction     // Catch: java.lang.Throwable -> L33
            byte r5 = r5.getValue$AMSKit_fullRelease()     // Catch: java.lang.Throwable -> L33
            r4.<init>(r1, r5, r6)     // Catch: java.lang.Throwable -> L33
            r1.close()     // Catch: java.lang.Throwable -> L3a
            r0.close()
            r3.<init>(r4)
            return
        L33:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L35
        L35:
            r4 = move-exception
            N5.b0.b(r1, r3)     // Catch: java.lang.Throwable -> L3a
            throw r4     // Catch: java.lang.Throwable -> L3a
        L3a:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L3c
        L3c:
            r4 = move-exception
            N5.b0.b(r0, r3)
            throw r4
    }

    public DialogAction(java.lang.String r4, java.lang.String r5) {
            r3 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "targetIdForMetrics"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.StringView$Companion r0 = com.apple.mediaservices.amskit.bindings.StringView.Companion
            org.bytedeco.javacpp.BytePointer r0 = new org.bytedeco.javacpp.BytePointer
            r0.<init>(r4)
            com.apple.mediaservices.amskit.bindings.StringView r1 = new com.apple.mediaservices.amskit.bindings.StringView     // Catch: java.lang.Throwable -> L31
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L31
            r2 = 0
            r1.<init>(r0, r4, r2)     // Catch: java.lang.Throwable -> L31
            com.apple.mediaservices.amskit.bindings.DialogAction r4 = new com.apple.mediaservices.amskit.bindings.DialogAction     // Catch: java.lang.Throwable -> L2a
            r4.<init>(r1, r5)     // Catch: java.lang.Throwable -> L2a
            r1.close()     // Catch: java.lang.Throwable -> L31
            r0.close()
            r3.<init>(r4)
            return
        L2a:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L2c
        L2c:
            r4 = move-exception
            N5.b0.b(r1, r3)     // Catch: java.lang.Throwable -> L31
            throw r4     // Catch: java.lang.Throwable -> L31
        L31:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L33
        L33:
            r4 = move-exception
            N5.b0.b(r0, r3)
            throw r4
    }

    public final com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink getDeepLink() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.DialogAction r2 = r2.internal
            com.apple.mediaservices.amskit.bindings.DeepLinkOptional r2 = r2.getDeepLink()
            boolean r0 = r2.has_value()
            if (r0 != 0) goto Le
            r2 = 0
            return r2
        Le:
            com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink r0 = new com.apple.mediaservices.amskit.dialoghandling.DialogAction$DeepLink
            com.apple.mediaservices.amskit.bindings.DialogAction$DeepLink r2 = r2.get()
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
    }

    public final java.lang.String getIdentifier() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getIdentifier()
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.DialogAction getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogAction r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style getStyle() {
            r4 = this;
            hi.a r0 = com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style.getEntries()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.next()
            com.apple.mediaservices.amskit.dialoghandling.DialogAction$Style r1 = (com.apple.mediaservices.amskit.dialoghandling.DialogAction.Style) r1
            byte r2 = r1.getValue$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.DialogAction r3 = r4.internal
            byte r3 = r3.getStyle()
            if (r2 != r3) goto L8
            return r1
        L21:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r0 = "Collection contains no element matching the predicate."
            r4.<init>(r0)
            throw r4
    }

    public final java.lang.String getTargetId() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getTargetId()
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogAction r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getTitle()
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            return r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getUserInfo() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.DialogAction r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getUserInfo()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public final void setDeepLink(com.apple.mediaservices.amskit.dialoghandling.DialogAction.DeepLink r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.DialogAction r1 = r1.internal
            com.apple.mediaservices.amskit.bindings.DeepLinkOptional r0 = new com.apple.mediaservices.amskit.bindings.DeepLinkOptional
            if (r2 == 0) goto Le
            com.apple.mediaservices.amskit.bindings.DialogAction$DeepLink r2 = r2.getInternal$AMSKit_fullRelease()
            r0.<init>(r2)
            goto L11
        Le:
            r0.<init>()
        L11:
            r1.setDeepLink(r0)
            return
    }
}
