package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Push", "Pop", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ViewAnimation extends java.lang.Enum<com.apple.mediaservices.amskit.webcontainers.ViewAnimation> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.ViewAnimation[] $VALUES = null;
    public static final com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Companion Companion = null;
    public static final com.apple.mediaservices.amskit.webcontainers.ViewAnimation None = null;
    public static final com.apple.mediaservices.amskit.webcontainers.ViewAnimation Pop = null;
    public static final com.apple.mediaservices.amskit.webcontainers.ViewAnimation Push = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/webcontainers/ViewAnimation;", "byte", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.mediaservices.amskit.webcontainers.ViewAnimation fromByte(byte r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.none
                byte r0 = r0.value
                if (r1 != r0) goto L9
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.None
                return r0
            L9:
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.pop
                byte r0 = r0.value
                if (r1 != r0) goto L12
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Pop
                return r0
            L12:
                com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore$ViewAnimation r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ViewAnimation.push
                byte r0 = r0.value
                if (r1 != r0) goto L1b
                com.apple.mediaservices.amskit.webcontainers.ViewAnimation r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Push
                return r0
            L1b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "animation enum type not found"
                r0.<init>(r1)
                throw r0
        }
    }

    private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.ViewAnimation[] $values() {
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.None
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation r1 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Push
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation r2 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Pop
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation[] r0 = new com.apple.mediaservices.amskit.webcontainers.ViewAnimation[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation r0 = new com.apple.mediaservices.amskit.webcontainers.ViewAnimation
            java.lang.String r1 = "None"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation.None = r0
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation r0 = new com.apple.mediaservices.amskit.webcontainers.ViewAnimation
            java.lang.String r1 = "Push"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Push = r0
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation r0 = new com.apple.mediaservices.amskit.webcontainers.ViewAnimation
            java.lang.String r1 = "Pop"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Pop = r0
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation[] r0 = $values()
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation.$ENTRIES = r0
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation$Companion r0 = new com.apple.mediaservices.amskit.webcontainers.ViewAnimation$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation.Companion = r0
            return
    }

    private ViewAnimation(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.mediaservices.amskit.webcontainers.ViewAnimation> getEntries() {
            hi.a r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amskit.webcontainers.ViewAnimation valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amskit.webcontainers.ViewAnimation> r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation r1 = (com.apple.mediaservices.amskit.webcontainers.ViewAnimation) r1
            return r1
    }

    public static com.apple.mediaservices.amskit.webcontainers.ViewAnimation[] values() {
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation[] r0 = com.apple.mediaservices.amskit.webcontainers.ViewAnimation.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amskit.webcontainers.ViewAnimation[] r0 = (com.apple.mediaservices.amskit.webcontainers.ViewAnimation[]) r0
            return r0
    }
}
