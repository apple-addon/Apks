package com.apple.android.music.model.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/model/subscription/MusicStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "UNLINKED", "GLIDE", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum MusicStatus extends java.lang.Enum<com.apple.android.music.model.subscription.MusicStatus> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.model.subscription.MusicStatus[] $VALUES = null;
    public static final com.apple.android.music.model.subscription.MusicStatus.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("Disabled")
    public static final com.apple.android.music.model.subscription.MusicStatus DISABLED = null;

    @com.google.gson.annotations.SerializedName("Enabled")
    public static final com.apple.android.music.model.subscription.MusicStatus ENABLED = null;

    @com.google.gson.annotations.SerializedName("Glide")
    public static final com.apple.android.music.model.subscription.MusicStatus GLIDE = null;

    @com.google.gson.annotations.SerializedName("Unlinked")
    public static final com.apple.android.music.model.subscription.MusicStatus UNLINKED = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/apple/android/music/model/subscription/MusicStatus$Companion;", "", "<init>", "()V", "fromString", "Lcom/apple/android/music/model/subscription/MusicStatus;", "value", "", "default", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static /* synthetic */ com.apple.android.music.model.subscription.MusicStatus fromString$default(com.apple.android.music.model.subscription.MusicStatus.Companion r0, java.lang.String r1, com.apple.android.music.model.subscription.MusicStatus r2, int r3, java.lang.Object r4) {
                r3 = r3 & 2
                if (r3 == 0) goto L6
                com.apple.android.music.model.subscription.MusicStatus r2 = com.apple.android.music.model.subscription.MusicStatus.DISABLED
            L6:
                com.apple.android.music.model.subscription.MusicStatus r0 = r0.fromString(r1, r2)
                return r0
        }

        public final com.apple.android.music.model.subscription.MusicStatus fromString(java.lang.String r1, com.apple.android.music.model.subscription.MusicStatus r2) {
                r0 = this;
                java.lang.String r0 = "default"
                kotlin.jvm.internal.l.g(r2, r0)
                if (r1 == 0) goto L3f
                int r0 = r1.hashCode()
                switch(r0) {
                    case -151518702: goto L33;
                    case 55059233: goto L27;
                    case 68891525: goto L1b;
                    case 335584924: goto Lf;
                    default: goto Le;
                }
            Le:
                goto L3f
            Lf:
                java.lang.String r0 = "Disabled"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L18
                goto L3f
            L18:
                com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicStatus.DISABLED
                return r0
            L1b:
                java.lang.String r0 = "Glide"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L24
                goto L3f
            L24:
                com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicStatus.GLIDE
                return r0
            L27:
                java.lang.String r0 = "Enabled"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L30
                goto L3f
            L30:
                com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
                return r0
            L33:
                java.lang.String r0 = "Unlinked"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L3c
                goto L3f
            L3c:
                com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED
                return r0
            L3f:
                return r2
        }
    }

    private static final /* synthetic */ com.apple.android.music.model.subscription.MusicStatus[] $values() {
            com.apple.android.music.model.subscription.MusicStatus r0 = com.apple.android.music.model.subscription.MusicStatus.ENABLED
            com.apple.android.music.model.subscription.MusicStatus r1 = com.apple.android.music.model.subscription.MusicStatus.DISABLED
            com.apple.android.music.model.subscription.MusicStatus r2 = com.apple.android.music.model.subscription.MusicStatus.UNLINKED
            com.apple.android.music.model.subscription.MusicStatus r3 = com.apple.android.music.model.subscription.MusicStatus.GLIDE
            com.apple.android.music.model.subscription.MusicStatus[] r0 = new com.apple.android.music.model.subscription.MusicStatus[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.android.music.model.subscription.MusicStatus r0 = new com.apple.android.music.model.subscription.MusicStatus
            java.lang.String r1 = "ENABLED"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.model.subscription.MusicStatus.ENABLED = r0
            com.apple.android.music.model.subscription.MusicStatus r0 = new com.apple.android.music.model.subscription.MusicStatus
            java.lang.String r1 = "DISABLED"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.model.subscription.MusicStatus.DISABLED = r0
            com.apple.android.music.model.subscription.MusicStatus r0 = new com.apple.android.music.model.subscription.MusicStatus
            java.lang.String r1 = "UNLINKED"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.model.subscription.MusicStatus.UNLINKED = r0
            com.apple.android.music.model.subscription.MusicStatus r0 = new com.apple.android.music.model.subscription.MusicStatus
            java.lang.String r1 = "GLIDE"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.model.subscription.MusicStatus.GLIDE = r0
            com.apple.android.music.model.subscription.MusicStatus[] r0 = $values()
            com.apple.android.music.model.subscription.MusicStatus.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.model.subscription.MusicStatus.$ENTRIES = r0
            com.apple.android.music.model.subscription.MusicStatus$Companion r0 = new com.apple.android.music.model.subscription.MusicStatus$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.subscription.MusicStatus.Companion = r0
            return
    }

    private MusicStatus(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.model.subscription.MusicStatus> getEntries() {
            hi.a r0 = com.apple.android.music.model.subscription.MusicStatus.$ENTRIES
            return r0
    }

    public static com.apple.android.music.model.subscription.MusicStatus valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.subscription.MusicStatus> r0 = com.apple.android.music.model.subscription.MusicStatus.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.subscription.MusicStatus r1 = (com.apple.android.music.model.subscription.MusicStatus) r1
            return r1
    }

    public static com.apple.android.music.model.subscription.MusicStatus[] values() {
            com.apple.android.music.model.subscription.MusicStatus[] r0 = com.apple.android.music.model.subscription.MusicStatus.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.subscription.MusicStatus[] r0 = (com.apple.android.music.model.subscription.MusicStatus[]) r0
            return r0
    }
}
