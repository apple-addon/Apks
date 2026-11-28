package com.apple.android.music.model.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/model/subscription/MusicSource;", "", "<init>", "(Ljava/lang/String;I)V", "CARRIER", "APPLE", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum MusicSource extends java.lang.Enum<com.apple.android.music.model.subscription.MusicSource> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.model.subscription.MusicSource[] $VALUES = null;

    @com.google.gson.annotations.SerializedName("Apple")
    public static final com.apple.android.music.model.subscription.MusicSource APPLE = null;

    @com.google.gson.annotations.SerializedName("Carrier")
    public static final com.apple.android.music.model.subscription.MusicSource CARRIER = null;
    public static final com.apple.android.music.model.subscription.MusicSource.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/subscription/MusicSource$Companion;", "", "<init>", "()V", "fromString", "Lcom/apple/android/music/model/subscription/MusicSource;", "value", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.model.subscription.MusicSource fromString(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "Carrier"
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto Lb
                com.apple.android.music.model.subscription.MusicSource r0 = com.apple.android.music.model.subscription.MusicSource.CARRIER
                return r0
            Lb:
                java.lang.String r0 = "Apple"
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 == 0) goto L16
                com.apple.android.music.model.subscription.MusicSource r0 = com.apple.android.music.model.subscription.MusicSource.APPLE
                return r0
            L16:
                r0 = 0
                return r0
        }
    }

    private static final /* synthetic */ com.apple.android.music.model.subscription.MusicSource[] $values() {
            com.apple.android.music.model.subscription.MusicSource r0 = com.apple.android.music.model.subscription.MusicSource.CARRIER
            com.apple.android.music.model.subscription.MusicSource r1 = com.apple.android.music.model.subscription.MusicSource.APPLE
            com.apple.android.music.model.subscription.MusicSource[] r0 = new com.apple.android.music.model.subscription.MusicSource[]{r0, r1}
            return r0
    }

    static {
            com.apple.android.music.model.subscription.MusicSource r0 = new com.apple.android.music.model.subscription.MusicSource
            java.lang.String r1 = "CARRIER"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.model.subscription.MusicSource.CARRIER = r0
            com.apple.android.music.model.subscription.MusicSource r0 = new com.apple.android.music.model.subscription.MusicSource
            java.lang.String r1 = "APPLE"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.model.subscription.MusicSource.APPLE = r0
            com.apple.android.music.model.subscription.MusicSource[] r0 = $values()
            com.apple.android.music.model.subscription.MusicSource.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.model.subscription.MusicSource.$ENTRIES = r0
            com.apple.android.music.model.subscription.MusicSource$Companion r0 = new com.apple.android.music.model.subscription.MusicSource$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.subscription.MusicSource.Companion = r0
            return
    }

    private MusicSource(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.model.subscription.MusicSource> getEntries() {
            hi.a r0 = com.apple.android.music.model.subscription.MusicSource.$ENTRIES
            return r0
    }

    public static com.apple.android.music.model.subscription.MusicSource valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.subscription.MusicSource> r0 = com.apple.android.music.model.subscription.MusicSource.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.subscription.MusicSource r1 = (com.apple.android.music.model.subscription.MusicSource) r1
            return r1
    }

    public static com.apple.android.music.model.subscription.MusicSource[] values() {
            com.apple.android.music.model.subscription.MusicSource[] r0 = com.apple.android.music.model.subscription.MusicSource.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.subscription.MusicSource[] r0 = (com.apple.android.music.model.subscription.MusicSource[]) r0
            return r0
    }
}
