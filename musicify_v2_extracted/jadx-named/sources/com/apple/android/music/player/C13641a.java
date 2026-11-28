package com.apple.android.music.player;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: com.apple.android.music.player.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13641a {

    /* JADX INFO: renamed from: g */
    public static final C13641a f47589g = new C13641a(false);

    /* JADX INFO: renamed from: a */
    public final String f47590a;

    /* JADX INFO: renamed from: b */
    public final boolean f47591b;

    /* JADX INFO: renamed from: c */
    public final String f47592c;

    /* JADX INFO: renamed from: d */
    public final Long f47593d;

    /* JADX INFO: renamed from: e */
    public final Long f47594e;

    /* JADX INFO: renamed from: f */
    public final Long f47595f;

    public C13641a(String str, boolean z10, String str2, Long l, Long l10, Long l11) {
        this.f47590a = str;
        this.f47591b = z10;
        this.f47592c = str2;
        this.f47593d = l;
        this.f47594e = l10;
        this.f47595f = l11;
    }

    /* JADX INFO: renamed from: a */
    public static C13641a m17277a(C13641a c13641a, String str, boolean z10, String str2, Long l, Long l10, Long l11, int i10) {
        if ((i10 & 1) != 0) {
            str = c13641a.f47590a;
        }
        String str3 = str;
        if ((i10 & 2) != 0) {
            z10 = c13641a.f47591b;
        }
        boolean z11 = z10;
        if ((i10 & 4) != 0) {
            str2 = c13641a.f47592c;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            l = c13641a.f47593d;
        }
        Long l12 = l;
        if ((i10 & 16) != 0) {
            l10 = c13641a.f47594e;
        }
        Long l13 = l10;
        if ((i10 & 32) != 0) {
            l11 = c13641a.f47595f;
        }
        c13641a.getClass();
        return new C13641a(str3, z11, str4, l12, l13, l11);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m17278b(long j10, String str) {
        Long l;
        if (!this.f47591b) {
            return false;
        }
        if (j10 != 0 && (l = this.f47594e) != null && l.longValue() == j10) {
            return true;
        }
        String str2 = this.f47590a;
        return str2 != null && C19981l.m26521c(str2, str);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m17279c(MediaEntity mediaEntity) {
        int contentType = mediaEntity.getContentType();
        if (contentType != 1 && contentType != 36 && contentType != 2 && contentType != 42 && contentType != 14) {
            return false;
        }
        String id2 = mediaEntity.getId();
        Long persistentId = mediaEntity.getPersistentId();
        return m17278b(persistentId != null ? persistentId.longValue() : 0L, id2);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m17280d(CollectionItemView item) {
        C19981l.m26525g(item, "item");
        int contentType = item.getContentType();
        if (contentType == 1 || contentType == 36 || contentType == 2 || contentType == 42 || contentType == 14) {
            return m17278b(item.getPersistentId(), item.getId());
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m17281e(C13641a previous) {
        C19981l.m26525g(previous, "previous");
        boolean z10 = this.f47591b;
        boolean z11 = previous.f47591b;
        if (z11 || z10) {
            return (z11 == z10 && C19981l.m26521c(previous.f47590a, this.f47590a) && C19981l.m26521c(previous.f47594e, this.f47594e)) ? false : true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13641a)) {
            return false;
        }
        C13641a c13641a = (C13641a) obj;
        return C19981l.m26521c(this.f47590a, c13641a.f47590a) && this.f47591b == c13641a.f47591b && C19981l.m26521c(this.f47592c, c13641a.f47592c) && C19981l.m26521c(this.f47593d, c13641a.f47593d) && C19981l.m26521c(this.f47594e, c13641a.f47594e) && C19981l.m26521c(this.f47595f, c13641a.f47595f);
    }

    public final int hashCode() {
        String str = this.f47590a;
        int iM2296b = C1364j.m2296b((str == null ? 0 : str.hashCode()) * 31, 31, this.f47591b);
        String str2 = this.f47592c;
        int iHashCode = (iM2296b + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f47593d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l10 = this.f47594e;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.f47595f;
        return iHashCode3 + (l11 != null ? l11.hashCode() : 0);
    }

    public final String toString() {
        return "ComposePlaybackState(trackId=" + this.f47590a + ", isPlaying=" + this.f47591b + ", containerStoreId=" + this.f47592c + ", containerPersistentId=" + this.f47593d + ", trackPersistentId=" + this.f47594e + ", playlistItemPersistentId=" + this.f47595f + ")";
    }

    public /* synthetic */ C13641a(boolean z10) {
        this(null, z10, null, null, null, null);
    }
}
