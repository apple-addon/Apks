package com.apple.android.music.model.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/model/subscription/MusicReason;", "", "displayName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "INDIVIDUAL", "FAMILY", "MEMBER", "CARRIER", "NOT_LOGGED_IN", "INVALID_TOKEN", "STUDENT_INDIVIDUAL", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum MusicReason extends java.lang.Enum<com.apple.android.music.model.subscription.MusicReason> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.model.subscription.MusicReason[] $VALUES = null;

    @com.google.gson.annotations.SerializedName("Carrier")
    public static final com.apple.android.music.model.subscription.MusicReason CARRIER = null;
    public static final com.apple.android.music.model.subscription.MusicReason.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("Family")
    public static final com.apple.android.music.model.subscription.MusicReason FAMILY = null;

    @com.google.gson.annotations.SerializedName("Individual")
    public static final com.apple.android.music.model.subscription.MusicReason INDIVIDUAL = null;

    @com.google.gson.annotations.SerializedName("InvalidToken")
    public static final com.apple.android.music.model.subscription.MusicReason INVALID_TOKEN = null;

    @com.google.gson.annotations.SerializedName("Member")
    public static final com.apple.android.music.model.subscription.MusicReason MEMBER = null;

    @com.google.gson.annotations.SerializedName("NotLoggedIn")
    public static final com.apple.android.music.model.subscription.MusicReason NOT_LOGGED_IN = null;

    @com.google.gson.annotations.SerializedName("StudentIndividual")
    public static final com.apple.android.music.model.subscription.MusicReason STUDENT_INDIVIDUAL = null;
    private final java.lang.String displayName;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/subscription/MusicReason$Companion;", "", "<init>", "()V", "fromString", "Lcom/apple/android/music/model/subscription/MusicReason;", "value", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.model.subscription.MusicReason fromString(java.lang.String r1) {
                r0 = this;
                if (r1 == 0) goto L5e
                int r0 = r1.hashCode()
                switch(r0) {
                    case -2075953448: goto L52;
                    case -1993902406: goto L46;
                    case -187442662: goto L3a;
                    case -53677292: goto L2e;
                    case 681234018: goto L22;
                    case 1947172537: goto L16;
                    case 2096973700: goto La;
                    default: goto L9;
                }
            L9:
                goto L5e
            La:
                java.lang.String r0 = "Family"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L13
                goto L5e
            L13:
                com.apple.android.music.model.subscription.MusicReason r0 = com.apple.android.music.model.subscription.MusicReason.FAMILY
                return r0
            L16:
                java.lang.String r0 = "Individual"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L1f
                goto L5e
            L1f:
                com.apple.android.music.model.subscription.MusicReason r0 = com.apple.android.music.model.subscription.MusicReason.INDIVIDUAL
                return r0
            L22:
                java.lang.String r0 = "InvalidToken"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L2b
                goto L5e
            L2b:
                com.apple.android.music.model.subscription.MusicReason r0 = com.apple.android.music.model.subscription.MusicReason.INVALID_TOKEN
                return r0
            L2e:
                java.lang.String r0 = "StudentIndividual"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L37
                goto L5e
            L37:
                com.apple.android.music.model.subscription.MusicReason r0 = com.apple.android.music.model.subscription.MusicReason.STUDENT_INDIVIDUAL
                return r0
            L3a:
                java.lang.String r0 = "NotLoggedIn"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L43
                goto L5e
            L43:
                com.apple.android.music.model.subscription.MusicReason r0 = com.apple.android.music.model.subscription.MusicReason.NOT_LOGGED_IN
                return r0
            L46:
                java.lang.String r0 = "Member"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L4f
                goto L5e
            L4f:
                com.apple.android.music.model.subscription.MusicReason r0 = com.apple.android.music.model.subscription.MusicReason.MEMBER
                return r0
            L52:
                java.lang.String r0 = "Carrier"
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L5b
                goto L5e
            L5b:
                com.apple.android.music.model.subscription.MusicReason r0 = com.apple.android.music.model.subscription.MusicReason.CARRIER
                return r0
            L5e:
                r0 = 0
                return r0
        }
    }

    private static final /* synthetic */ com.apple.android.music.model.subscription.MusicReason[] $values() {
            com.apple.android.music.model.subscription.MusicReason r0 = com.apple.android.music.model.subscription.MusicReason.INDIVIDUAL
            com.apple.android.music.model.subscription.MusicReason r1 = com.apple.android.music.model.subscription.MusicReason.FAMILY
            com.apple.android.music.model.subscription.MusicReason r2 = com.apple.android.music.model.subscription.MusicReason.MEMBER
            com.apple.android.music.model.subscription.MusicReason r3 = com.apple.android.music.model.subscription.MusicReason.CARRIER
            com.apple.android.music.model.subscription.MusicReason r4 = com.apple.android.music.model.subscription.MusicReason.NOT_LOGGED_IN
            com.apple.android.music.model.subscription.MusicReason r5 = com.apple.android.music.model.subscription.MusicReason.INVALID_TOKEN
            com.apple.android.music.model.subscription.MusicReason r6 = com.apple.android.music.model.subscription.MusicReason.STUDENT_INDIVIDUAL
            com.apple.android.music.model.subscription.MusicReason[] r0 = new com.apple.android.music.model.subscription.MusicReason[]{r0, r1, r2, r3, r4, r5, r6}
            return r0
    }

    static {
            com.apple.android.music.model.subscription.MusicReason r0 = new com.apple.android.music.model.subscription.MusicReason
            java.lang.String r1 = "Individual"
            java.lang.String r2 = "INDIVIDUAL"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.subscription.MusicReason.INDIVIDUAL = r0
            com.apple.android.music.model.subscription.MusicReason r0 = new com.apple.android.music.model.subscription.MusicReason
            java.lang.String r1 = "Family"
            java.lang.String r2 = "FAMILY"
            r3 = 1
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.subscription.MusicReason.FAMILY = r0
            com.apple.android.music.model.subscription.MusicReason r0 = new com.apple.android.music.model.subscription.MusicReason
            java.lang.String r1 = "Member"
            java.lang.String r2 = "MEMBER"
            r3 = 2
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.subscription.MusicReason.MEMBER = r0
            com.apple.android.music.model.subscription.MusicReason r0 = new com.apple.android.music.model.subscription.MusicReason
            java.lang.String r1 = "Carrier"
            java.lang.String r2 = "CARRIER"
            r3 = 3
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.subscription.MusicReason.CARRIER = r0
            com.apple.android.music.model.subscription.MusicReason r0 = new com.apple.android.music.model.subscription.MusicReason
            java.lang.String r1 = "NotLoggedIn"
            java.lang.String r2 = "NOT_LOGGED_IN"
            r3 = 4
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.subscription.MusicReason.NOT_LOGGED_IN = r0
            com.apple.android.music.model.subscription.MusicReason r0 = new com.apple.android.music.model.subscription.MusicReason
            java.lang.String r1 = "InvalidToken"
            java.lang.String r2 = "INVALID_TOKEN"
            r3 = 5
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.subscription.MusicReason.INVALID_TOKEN = r0
            com.apple.android.music.model.subscription.MusicReason r0 = new com.apple.android.music.model.subscription.MusicReason
            java.lang.String r1 = "StudentIndividual"
            java.lang.String r2 = "STUDENT_INDIVIDUAL"
            r3 = 6
            r0.<init>(r2, r3, r1)
            com.apple.android.music.model.subscription.MusicReason.STUDENT_INDIVIDUAL = r0
            com.apple.android.music.model.subscription.MusicReason[] r0 = $values()
            com.apple.android.music.model.subscription.MusicReason.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.model.subscription.MusicReason.$ENTRIES = r0
            com.apple.android.music.model.subscription.MusicReason$Companion r0 = new com.apple.android.music.model.subscription.MusicReason$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.subscription.MusicReason.Companion = r0
            return
    }

    private MusicReason(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.displayName = r3
            return
    }

    public static p169hi.a<com.apple.android.music.model.subscription.MusicReason> getEntries() {
            hi.a r0 = com.apple.android.music.model.subscription.MusicReason.$ENTRIES
            return r0
    }

    public static com.apple.android.music.model.subscription.MusicReason valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.subscription.MusicReason> r0 = com.apple.android.music.model.subscription.MusicReason.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.subscription.MusicReason r1 = (com.apple.android.music.model.subscription.MusicReason) r1
            return r1
    }

    public static com.apple.android.music.model.subscription.MusicReason[] values() {
            com.apple.android.music.model.subscription.MusicReason[] r0 = com.apple.android.music.model.subscription.MusicReason.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.subscription.MusicReason[] r0 = (com.apple.android.music.model.subscription.MusicReason[]) r0
            return r0
    }

    public final java.lang.String getDisplayName() {
            r0 = this;
            java.lang.String r0 = r0.displayName
            return r0
    }
}
