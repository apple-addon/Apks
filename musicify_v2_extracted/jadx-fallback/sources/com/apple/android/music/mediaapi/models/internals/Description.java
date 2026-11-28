package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Description;", "Ljava/io/Serializable;", "standard", "", "short", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStandard", "()Ljava/lang/String;", "getShort", "equals", "", "other", "", "hashCode", "", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h(with = com.apple.android.music.mediaapi.models.internals.DescriptionSerializer.class)
public final class Description implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.internals.Description.Companion Companion = null;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private final java.lang.String f0short;
    private final java.lang.String standard;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Description$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Description;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.Description> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.DescriptionSerializer r0 = com.apple.android.music.mediaapi.models.internals.DescriptionSerializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.Description$Companion r0 = new com.apple.android.music.mediaapi.models.internals.Description$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Description.Companion = r0
            return
    }

    public Description() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public Description(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.standard = r1
            r0.f0short = r2
            return
    }

    public /* synthetic */ Description(java.lang.String r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L1f
            boolean r1 = r4 instanceof com.apple.android.music.mediaapi.models.internals.Description
            if (r1 == 0) goto L1f
            com.apple.android.music.mediaapi.models.internals.Description r4 = (com.apple.android.music.mediaapi.models.internals.Description) r4
            java.lang.String r1 = r4.standard
            java.lang.String r2 = r3.standard
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L1f
            java.lang.String r4 = r4.f0short
            java.lang.String r3 = r3.f0short
            boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
            if (r3 == 0) goto L1f
            r3 = 1
            return r3
        L1f:
            return r0
    }

    public final java.lang.String getShort() {
            r0 = this;
            java.lang.String r0 = r0.f0short
            return r0
    }

    public final java.lang.String getStandard() {
            r0 = this;
            java.lang.String r0 = r0.standard
            return r0
    }

    public int hashCode() {
            r3 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r3.standard
            r2 = 0
            if (r1 == 0) goto L10
            int r1 = r1.hashCode()
            goto L11
        L10:
            r1 = r2
        L11:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r3 = r3.f0short
            if (r3 == 0) goto L1c
            int r2 = r3.hashCode()
        L1c:
            int r0 = r0 + r2
            return r0
    }
}
