package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/playback/player/kotlinlease/lease/StoreErrorCondition;", "", "errorCode", "", "category", "Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;", "description", "", "<init>", "(ILcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;Ljava/lang/String;)V", "getErrorCode", "()I", "getCategory", "()Lcom/apple/android/music/playback/player/kotlinlease/lease/ErrorCategory;", "getDescription", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StoreErrorCondition {
    private final com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory category;
    private final java.lang.String description;
    private final int errorCode;

    public StoreErrorCondition(int r2, com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "category"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.errorCode = r2
            r1.category = r3
            r1.description = r4
            return
    }

    public /* synthetic */ StoreErrorCondition(int r1, com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r5 = r4 & 2
            if (r5 == 0) goto L6
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r2 = com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory.UNKNOWN
        L6:
            r4 = r4 & 4
            if (r4 == 0) goto Lc
            java.lang.String r3 = "StoreError"
        Lc:
            r0.<init>(r1, r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition copy$default(com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r0, int r1, com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            int r1 = r0.errorCode
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r2 = r0.category
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.String r3 = r0.description
        L12:
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final int component1() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory component2() {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r0 = r0.category
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.description
            return r0
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition copy(int r1, com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r2, java.lang.String r3) {
            r0 = this;
            java.lang.String r0 = "category"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r0 = new com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition r5 = (com.apple.android.music.playback.player.kotlinlease.lease.StoreErrorCondition) r5
            int r1 = r4.errorCode
            int r3 = r5.errorCode
            if (r1 == r3) goto L13
            return r2
        L13:
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r1 = r4.category
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r3 = r5.category
            if (r1 == r3) goto L1a
            return r2
        L1a:
            java.lang.String r4 = r4.description
            java.lang.String r5 = r5.description
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L25
            return r2
        L25:
            return r0
    }

    public final com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory getCategory() {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r0 = r0.category
            return r0
    }

    public final java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = r0.description
            return r0
    }

    public final int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.errorCode
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r1 = r2.category
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String r2 = r2.description
            if (r2 != 0) goto L17
            r2 = 0
            goto L1b
        L17:
            int r2 = r2.hashCode()
        L1b:
            int r1 = r1 + r2
            return r1
    }

    public java.lang.String toString() {
            r4 = this;
            int r0 = r4.errorCode
            com.apple.android.music.playback.player.kotlinlease.lease.ErrorCategory r1 = r4.category
            java.lang.String r4 = r4.description
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "StoreErrorCondition(errorCode="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", category="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", description="
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = J3.B.a(r2, r4, r0)
            return r4
    }
}
