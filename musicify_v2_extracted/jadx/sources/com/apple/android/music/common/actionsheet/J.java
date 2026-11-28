package com.apple.android.music.common.actionsheet;

import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f40797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f40798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f40799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f40800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f40801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f40802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Serializable f40803h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f40804j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f40806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f40807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f40808d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f40810f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f40811g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Serializable f40812h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f40813i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f40805a = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f40809e = -1;

        public final J a() {
            return new J(this.f40806b, this.f40805a, this.f40807c, this.f40808d, this.f40809e, this.f40810f, this.f40811g, this.f40812h, this.f40813i);
        }
    }

    public J(String str, long j10, boolean z10, boolean z11, int i10, String str2, String str3, Serializable serializable, boolean z12) {
        this.f40796a = str;
        this.f40797b = j10;
        this.f40798c = z10;
        this.f40799d = z11;
        this.f40800e = i10;
        this.f40801f = str2;
        this.f40802g = str3;
        this.f40803h = serializable;
        this.f40804j = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j10 = (J) obj;
        return kotlin.jvm.internal.l.c(this.f40796a, j10.f40796a) && this.f40797b == j10.f40797b && this.f40798c == j10.f40798c && this.f40799d == j10.f40799d && this.f40800e == j10.f40800e && kotlin.jvm.internal.l.c(this.f40801f, j10.f40801f) && kotlin.jvm.internal.l.c(this.f40802g, j10.f40802g) && kotlin.jvm.internal.l.c(this.f40803h, j10.f40803h) && this.f40804j == j10.f40804j;
    }

    public final int hashCode() {
        String str = this.f40796a;
        int iA = I.W.a(this.f40800e, F9.j.b(F9.j.b(F9.h.b((str == null ? 0 : str.hashCode()) * 31, 31, this.f40797b), 31, this.f40798c), 31, this.f40799d), 31);
        String str2 = this.f40801f;
        int iHashCode = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f40802g;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        Serializable serializable = this.f40803h;
        return Boolean.hashCode(this.f40804j) + ((iHashCode2 + (serializable != null ? serializable.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "GenericActionSheetCmd(playlistItemOwnerId=" + this.f40796a + ", playlistItemOwnerPersistentId=" + this.f40797b + ", isFavoritePlaylist=" + this.f40798c + ", canRemoveItemsFromPlaylist=" + this.f40799d + ", indexToRemove=" + this.f40800e + ", targetId=" + this.f40801f + ", recommendationId=" + this.f40802g + ", radioUpcomingShows=" + this.f40803h + ", isSongCredits=" + this.f40804j + ")";
    }
}
