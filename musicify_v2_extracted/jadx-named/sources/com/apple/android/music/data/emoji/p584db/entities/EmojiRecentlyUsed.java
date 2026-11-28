package com.apple.android.music.data.emoji.p584db.entities;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;", "", "codePoint", "", "firstTimeUsedInMillis", "", "lastTimeUsedInMillis", "<init>", "(Ljava/lang/String;JJ)V", "getCodePoint", "()Ljava/lang/String;", "getFirstTimeUsedInMillis", "()J", "getLastTimeUsedInMillis", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class EmojiRecentlyUsed {
    public static final int $stable = 0;
    private final String codePoint;
    private final long firstTimeUsedInMillis;
    private final long lastTimeUsedInMillis;

    public EmojiRecentlyUsed(String codePoint, long j10, long j11) {
        C19981l.m26525g(codePoint, "codePoint");
        this.codePoint = codePoint;
        this.firstTimeUsedInMillis = j10;
        this.lastTimeUsedInMillis = j11;
    }

    public static /* synthetic */ EmojiRecentlyUsed copy$default(EmojiRecentlyUsed emojiRecentlyUsed, String str, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = emojiRecentlyUsed.codePoint;
        }
        if ((i10 & 2) != 0) {
            j10 = emojiRecentlyUsed.firstTimeUsedInMillis;
        }
        if ((i10 & 4) != 0) {
            j11 = emojiRecentlyUsed.lastTimeUsedInMillis;
        }
        return emojiRecentlyUsed.copy(str, j10, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCodePoint() {
        return this.codePoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getFirstTimeUsedInMillis() {
        return this.firstTimeUsedInMillis;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getLastTimeUsedInMillis() {
        return this.lastTimeUsedInMillis;
    }

    public final EmojiRecentlyUsed copy(String codePoint, long firstTimeUsedInMillis, long lastTimeUsedInMillis) {
        C19981l.m26525g(codePoint, "codePoint");
        return new EmojiRecentlyUsed(codePoint, firstTimeUsedInMillis, lastTimeUsedInMillis);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmojiRecentlyUsed)) {
            return false;
        }
        EmojiRecentlyUsed emojiRecentlyUsed = (EmojiRecentlyUsed) other;
        return C19981l.m26521c(this.codePoint, emojiRecentlyUsed.codePoint) && this.firstTimeUsedInMillis == emojiRecentlyUsed.firstTimeUsedInMillis && this.lastTimeUsedInMillis == emojiRecentlyUsed.lastTimeUsedInMillis;
    }

    public final String getCodePoint() {
        return this.codePoint;
    }

    public final long getFirstTimeUsedInMillis() {
        return this.firstTimeUsedInMillis;
    }

    public final long getLastTimeUsedInMillis() {
        return this.lastTimeUsedInMillis;
    }

    public int hashCode() {
        return Long.hashCode(this.lastTimeUsedInMillis) + C1362h.m2292b(this.codePoint.hashCode() * 31, 31, this.firstTimeUsedInMillis);
    }

    public String toString() {
        return "EmojiRecentlyUsed(codePoint=" + this.codePoint + ", firstTimeUsedInMillis=" + this.firstTimeUsedInMillis + ", lastTimeUsedInMillis=" + this.lastTimeUsedInMillis + ")";
    }
}
