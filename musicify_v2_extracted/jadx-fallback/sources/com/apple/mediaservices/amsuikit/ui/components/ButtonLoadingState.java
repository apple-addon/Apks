package com.apple.mediaservices.amsuikit.ui.components;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "", "<init>", "(Ljava/lang/String;I)V", "NotLoading", "Loading", "LoadingInLine", "Companion", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ButtonLoadingState extends java.lang.Enum<com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState[] $VALUES = null;
    public static final com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.Companion Companion = null;
    public static final com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState Loading = null;
    public static final com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState LoadingInLine = null;
    public static final com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState NotLoading = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState$Companion;", "", "<init>", "()V", "fromBool", "Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;", "isLoading", "", "buttonLoadingState", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState fromBool$default(com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.Companion r0, boolean r1, com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r2, int r3, java.lang.Object r4) {
                r3 = r3 & 2
                if (r3 == 0) goto L6
                com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r2 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.Loading
            L6:
                com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0 = r0.fromBool(r1, r2)
                return r0
        }

        public final com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState fromBool(boolean r1, com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r2) {
                r0 = this;
                java.lang.String r0 = "buttonLoadingState"
                kotlin.jvm.internal.l.g(r2, r0)
                if (r1 == 0) goto L8
                return r2
            L8:
                com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.NotLoading
                return r0
        }
    }

    private static final /* synthetic */ com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState[] $values() {
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.NotLoading
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r1 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.Loading
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r2 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.LoadingInLine
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState[] r0 = new com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0 = new com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState
            java.lang.String r1 = "NotLoading"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.NotLoading = r0
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0 = new com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState
            java.lang.String r1 = "Loading"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.Loading = r0
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r0 = new com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState
            java.lang.String r1 = "LoadingInLine"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.LoadingInLine = r0
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState[] r0 = $values()
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.$ENTRIES = r0
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState$Companion r0 = new com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.Companion = r0
            return
    }

    private ButtonLoadingState(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState> getEntries() {
            hi.a r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState> r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState r1 = (com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState) r1
            return r1
    }

    public static com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState[] values() {
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState[] r0 = com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState[] r0 = (com.apple.mediaservices.amsuikit.ui.components.ButtonLoadingState[]) r0
            return r0
    }
}
