package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010 \u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0018¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel;", "", "Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;", "internal", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;)V", "Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;", "Lkotlin/Function0;", "", "action", "Loi/a;", "getAction", "()Loi/a;", "", "isBold", "Z", "()Z", "isEnabled", "", "accessibilityLabel", "Ljava/lang/String;", "getAccessibilityLabel", "()Ljava/lang/String;", "getSystemImageName", "systemImageName", "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", "getStyle", "()Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", "style", "getTitle", "title", "Style", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebButtonModel {
    private final java.lang.String accessibilityLabel;
    private final p308oi.a<kotlin.Unit> action;
    private final com.apple.mediaservices.amskit.bindings.WebButtonModel internal;
    private final boolean isBold;
    private final boolean isEnabled;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue", "()B", "Default", "Destructive", "Cancel", "Dismiss", "DismissCompact", "Payment", "Help", "Primary", "Secondary", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Style extends java.lang.Enum<com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style Cancel = null;
        public static final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Companion Companion = null;
        public static final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style Default = null;
        public static final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style Destructive = null;
        public static final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style Dismiss = null;
        public static final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style DismissCompact = null;
        public static final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style Help = null;
        public static final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style Payment = null;
        public static final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style Primary = null;
        public static final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style Secondary = null;
        private final byte value;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;", "value", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style fromByte(byte r3) {
                    r2 = this;
                    hi.a r2 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.getEntries()
                    java.util.Iterator r2 = r2.iterator()
                L8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L1c
                    java.lang.Object r0 = r2.next()
                    r1 = r0
                    com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = (com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style) r1
                    byte r1 = r1.getValue()
                    if (r1 != r3) goto L8
                    goto L1d
                L1c:
                    r0 = 0
                L1d:
                    com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = (com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style) r0
                    if (r0 != 0) goto L24
                    com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r2 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Default
                    return r2
                L24:
                    return r0
            }
        }

        private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style[] $values() {
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Default
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Destructive
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r2 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Cancel
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r3 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Dismiss
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r4 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.DismissCompact
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r5 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Payment
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r6 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Help
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r7 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Primary
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r8 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Secondary
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style[] r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style
                java.lang.String r1 = "Default"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Default = r0
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style
                java.lang.String r1 = "Destructive"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Destructive = r0
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style
                java.lang.String r1 = "Cancel"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Cancel = r0
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style
                java.lang.String r1 = "Dismiss"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Dismiss = r0
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style
                java.lang.String r1 = "DismissCompact"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.DismissCompact = r0
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style
                java.lang.String r1 = "Payment"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Payment = r0
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style
                java.lang.String r1 = "Help"
                r2 = 6
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Help = r0
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style
                java.lang.String r1 = "Primary"
                r2 = 7
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Primary = r0
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style
                java.lang.String r1 = "Secondary"
                r2 = 8
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Secondary = r0
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style[] r0 = $values()
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.$ENTRIES = r0
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Companion = r0
                return
        }

        private Style(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style> r0 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = (com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style[] values() {
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style[] r0 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style[] r0 = (com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style[]) r0
                return r0
        }

        public final byte getValue() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }
    }

    public WebButtonModel(com.apple.mediaservices.amskit.bindings.WebButtonModel r3) {
            r2 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.internal = r3
            com.apple.mediaservices.amskit.webcontainers.WebButtonModel$action$1 r0 = new com.apple.mediaservices.amskit.webcontainers.WebButtonModel$action$1
            com.apple.mediaservices.amskit.bindings.ViewAction r1 = r3.getViewAction()
            r0.<init>(r1)
            r2.action = r0
            boolean r0 = r3.getIsBold()
            r2.isBold = r0
            boolean r0 = r3.getIsEnabled()
            r2.isEnabled = r0
            org.bytedeco.javacpp.BytePointer r3 = r3.getAccessibilityLabel()
            java.lang.String r3 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r3)
            r2.accessibilityLabel = r3
            return
    }

    public final java.lang.String getAccessibilityLabel() {
            r0 = this;
            java.lang.String r0 = r0.accessibilityLabel
            return r0
    }

    public final p308oi.a<kotlin.Unit> getAction() {
            r0 = this;
            oi.a<kotlin.Unit> r0 = r0.action
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.WebButtonModel getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebButtonModel r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style getStyle() {
            r1 = this;
            com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style$Companion r0 = com.apple.mediaservices.amskit.webcontainers.WebButtonModel.Style.Companion
            com.apple.mediaservices.amskit.bindings.WebButtonModel r1 = r1.internal
            byte r1 = r1.getStyle()
            com.apple.mediaservices.amskit.webcontainers.WebButtonModel$Style r1 = r0.fromByte(r1)
            return r1
    }

    public final java.lang.String getSystemImageName() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebButtonModel r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = r0.getSystemImageName()
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.WebButtonModel r0 = r0.internal
            java.lang.String r0 = r0.getTitle()
            if (r0 != 0) goto La
            java.lang.String r0 = ""
        La:
            return r0
    }

    public final boolean isBold() {
            r0 = this;
            boolean r0 = r0.isBold
            return r0
    }

    public final boolean isEnabled() {
            r0 = this;
            boolean r0 = r0.isEnabled
            return r0
    }
}
