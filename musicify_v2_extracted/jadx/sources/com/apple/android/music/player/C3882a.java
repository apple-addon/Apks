package com.apple.android.music.player;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.player.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3882a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C3882a f46318g = new C3882a(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f46320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f46322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f46323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f46324f;

    public C3882a(String str, boolean z10, String str2, Long l, Long l10, Long l11) {
        this.f46319a = str;
        this.f46320b = z10;
        this.f46321c = str2;
        this.f46322d = l;
        this.f46323e = l10;
        this.f46324f = l11;
    }

    public static C3882a a(C3882a c3882a, String str, boolean z10, String str2, Long l, Long l10, Long l11, int i10) {
        if ((i10 & 1) != 0) {
            str = c3882a.f46319a;
        }
        String str3 = str;
        if ((i10 & 2) != 0) {
            z10 = c3882a.f46320b;
        }
        boolean z11 = z10;
        if ((i10 & 4) != 0) {
            str2 = c3882a.f46321c;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            l = c3882a.f46322d;
        }
        Long l12 = l;
        if ((i10 & 16) != 0) {
            l10 = c3882a.f46323e;
        }
        Long l13 = l10;
        if ((i10 & 32) != 0) {
            l11 = c3882a.f46324f;
        }
        c3882a.getClass();
        return new C3882a(str3, z11, str4, l12, l13, l11);
    }

    public final boolean b(long j10, String str) {
        Long l;
        if (!this.f46320b) {
            return false;
        }
        if (j10 != 0 && (l = this.f46323e) != null && l.longValue() == j10) {
            return true;
        }
        String str2 = this.f46319a;
        return str2 != null && kotlin.jvm.internal.l.c(str2, str);
    }

    public final boolean c(MediaEntity mediaEntity) {
        int contentType = mediaEntity.getContentType();
        if (contentType != 1 && contentType != 36 && contentType != 2 && contentType != 42 && contentType != 14) {
            return false;
        }
        String id2 = mediaEntity.getId();
        Long persistentId = mediaEntity.getPersistentId();
        return b(persistentId != null ? persistentId.longValue() : 0L, id2);
    }

    public final boolean d(CollectionItemView item) {
        kotlin.jvm.internal.l.g(item, "item");
        int contentType = item.getContentType();
        if (contentType == 1 || contentType == 36 || contentType == 2 || contentType == 42 || contentType == 14) {
            return b(item.getPersistentId(), item.getId());
        }
        return false;
    }

    public final boolean e(C3882a previous) {
        kotlin.jvm.internal.l.g(previous, "previous");
        boolean z10 = this.f46320b;
        boolean z11 = previous.f46320b;
        if (z11 || z10) {
            return (z11 == z10 && kotlin.jvm.internal.l.c(previous.f46319a, this.f46319a) && kotlin.jvm.internal.l.c(previous.f46323e, this.f46323e)) ? false : true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3882a)) {
            return false;
        }
        C3882a c3882a = (C3882a) obj;
        return kotlin.jvm.internal.l.c(this.f46319a, c3882a.f46319a) && this.f46320b == c3882a.f46320b && kotlin.jvm.internal.l.c(this.f46321c, c3882a.f46321c) && kotlin.jvm.internal.l.c(this.f46322d, c3882a.f46322d) && kotlin.jvm.internal.l.c(this.f46323e, c3882a.f46323e) && kotlin.jvm.internal.l.c(this.f46324f, c3882a.f46324f);
    }

    public final int hashCode() {
        String str = this.f46319a;
        int iB = F9.j.b((str == null ? 0 : str.hashCode()) * 31, 31, this.f46320b);
        String str2 = this.f46321c;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f46322d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l10 = this.f46323e;
        int iHashCode3 = (iHashCode2 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.f46324f;
        return iHashCode3 + (l11 != null ? l11.hashCode() : 0);
    }

    public final String toString() {
        return "ComposePlaybackState(trackId=" + this.f46319a + ", isPlaying=" + this.f46320b + ", containerStoreId=" + this.f46321c + ", containerPersistentId=" + this.f46322d + ", trackPersistentId=" + this.f46323e + ", playlistItemPersistentId=" + this.f46324f + ")";
    }

    public /* synthetic */ C3882a(boolean z10) {
        this(null, z10, null, null, null, null);
    }
}
