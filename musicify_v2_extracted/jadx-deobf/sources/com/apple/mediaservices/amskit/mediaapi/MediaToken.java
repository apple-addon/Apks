package com.apple.mediaservices.amskit.mediaapi;

import com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p118F9.C1362h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\n\u0010\u0010J\u000e\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J;\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010%\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006*"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/mediaapi/MediaToken;", "", MVPDLinkQueryParameters.TOKEN, "", "issueDate", "", "expiryDate", "refreshPercentage", "", "refreshTime", "<init>", "(Ljava/lang/String;JJDJ)V", "mediaToken", "Lcom/apple/mediaservices/amskit/bindings/MediaToken;", "properties", "Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;", "(Lcom/apple/mediaservices/amskit/bindings/MediaToken;Lcom/apple/mediaservices/amskit/bindings/MediaTokenRefreshProperties;)V", "getToken", "()Ljava/lang/String;", "getIssueDate", "()J", "getExpiryDate", "getRefreshPercentage", "()D", "getRefreshTime", "lifetimeRemaining", "currentTime", "isExpiring", "", "now", "hasExpired", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class MediaToken {
    private final long expiryDate;
    private final long issueDate;
    private final double refreshPercentage;
    private final long refreshTime;
    private final String token;

    public MediaToken(String token, long j10, long j11, double d10, long j12) {
        C19981l.m26525g(token, "token");
        this.token = token;
        this.issueDate = j10;
        this.expiryDate = j11;
        this.refreshPercentage = d10;
        this.refreshTime = j12;
    }

    public static /* synthetic */ MediaToken copy$default(MediaToken mediaToken, String str, long j10, long j11, double d10, long j12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mediaToken.token;
        }
        if ((i10 & 2) != 0) {
            j10 = mediaToken.issueDate;
        }
        if ((i10 & 4) != 0) {
            j11 = mediaToken.expiryDate;
        }
        if ((i10 & 8) != 0) {
            d10 = mediaToken.refreshPercentage;
        }
        if ((i10 & 16) != 0) {
            j12 = mediaToken.refreshTime;
        }
        long j13 = j12;
        double d11 = d10;
        return mediaToken.copy(str, j10, j11, d11, j13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getIssueDate() {
        return this.issueDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getExpiryDate() {
        return this.expiryDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getRefreshPercentage() {
        return this.refreshPercentage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getRefreshTime() {
        return this.refreshTime;
    }

    public final MediaToken copy(String token, long issueDate, long expiryDate, double refreshPercentage, long refreshTime) {
        C19981l.m26525g(token, "token");
        return new MediaToken(token, issueDate, expiryDate, refreshPercentage, refreshTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaToken)) {
            return false;
        }
        MediaToken mediaToken = (MediaToken) other;
        return C19981l.m26521c(this.token, mediaToken.token) && this.issueDate == mediaToken.issueDate && this.expiryDate == mediaToken.expiryDate && Double.compare(this.refreshPercentage, mediaToken.refreshPercentage) == 0 && this.refreshTime == mediaToken.refreshTime;
    }

    public final long getExpiryDate() {
        return this.expiryDate;
    }

    public final long getIssueDate() {
        return this.issueDate;
    }

    public final double getRefreshPercentage() {
        return this.refreshPercentage;
    }

    public final long getRefreshTime() {
        return this.refreshTime;
    }

    public final String getToken() {
        return this.token;
    }

    public final boolean hasExpired(long now) {
        return now >= this.expiryDate;
    }

    public int hashCode() {
        return Long.hashCode(this.refreshTime) + ((Double.hashCode(this.refreshPercentage) + C1362h.m2292b(C1362h.m2292b(this.token.hashCode() * 31, 31, this.issueDate), 31, this.expiryDate)) * 31);
    }

    public final boolean isExpiring(long now) {
        return lifetimeRemaining(now) <= this.refreshPercentage || this.expiryDate - this.refreshTime <= now;
    }

    public final double lifetimeRemaining(long currentTime) {
        long j10 = this.issueDate;
        long j11 = this.expiryDate;
        if (j10 >= j11) {
            return 0.0d;
        }
        return 1.0d - ((currentTime - j10) / (j11 - j10));
    }

    public String toString() {
        return "MediaToken(token=" + this.token + ", issueDate=" + this.issueDate + ", expiryDate=" + this.expiryDate + ", refreshPercentage=" + this.refreshPercentage + ", refreshTime=" + this.refreshTime + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaToken(com.apple.mediaservices.amskit.bindings.MediaToken mediaToken, MediaTokenRefreshProperties properties) {
        String string;
        C19981l.m26525g(mediaToken, "mediaToken");
        C19981l.m26525g(properties, "properties");
        BytePointer bytePointer = mediaToken.tokenString();
        this((bytePointer == null || (string = bytePointer.getString()) == null) ? "" : string, mediaToken.getIssueDate().toSeconds(), mediaToken.getExpiryDate().toSeconds(), properties.refreshPercentage(), properties.refreshTime().toSeconds());
    }
}
