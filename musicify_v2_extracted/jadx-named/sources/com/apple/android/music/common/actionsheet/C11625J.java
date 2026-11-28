package com.apple.android.music.common.actionsheet;

import java.io.Serializable;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p118F9.C1364j;
import p170I.C2084W;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11625J implements Serializable {

    /* JADX INFO: renamed from: a */
    public final String f41986a;

    /* JADX INFO: renamed from: b */
    public final long f41987b;

    /* JADX INFO: renamed from: c */
    public final boolean f41988c;

    /* JADX INFO: renamed from: d */
    public final boolean f41989d;

    /* JADX INFO: renamed from: e */
    public final int f41990e;

    /* JADX INFO: renamed from: f */
    public final String f41991f;

    /* JADX INFO: renamed from: g */
    public final String f41992g;

    /* JADX INFO: renamed from: h */
    public final Serializable f41993h;

    /* JADX INFO: renamed from: j */
    public final boolean f41994j;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public String f41996b;

        /* JADX INFO: renamed from: c */
        public boolean f41997c;

        /* JADX INFO: renamed from: d */
        public boolean f41998d;

        /* JADX INFO: renamed from: f */
        public String f42000f;

        /* JADX INFO: renamed from: g */
        public String f42001g;

        /* JADX INFO: renamed from: h */
        public Serializable f42002h;

        /* JADX INFO: renamed from: i */
        public boolean f42003i;

        /* JADX INFO: renamed from: a */
        public long f41995a = -1;

        /* JADX INFO: renamed from: e */
        public int f41999e = -1;

        /* JADX INFO: renamed from: a */
        public final C11625J m15895a() {
            return new C11625J(this.f41996b, this.f41995a, this.f41997c, this.f41998d, this.f41999e, this.f42000f, this.f42001g, this.f42002h, this.f42003i);
        }
    }

    public C11625J(String str, long j10, boolean z10, boolean z11, int i10, String str2, String str3, Serializable serializable, boolean z12) {
        this.f41986a = str;
        this.f41987b = j10;
        this.f41988c = z10;
        this.f41989d = z11;
        this.f41990e = i10;
        this.f41991f = str2;
        this.f41992g = str3;
        this.f41993h = serializable;
        this.f41994j = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11625J)) {
            return false;
        }
        C11625J c11625j = (C11625J) obj;
        return C19981l.m26521c(this.f41986a, c11625j.f41986a) && this.f41987b == c11625j.f41987b && this.f41988c == c11625j.f41988c && this.f41989d == c11625j.f41989d && this.f41990e == c11625j.f41990e && C19981l.m26521c(this.f41991f, c11625j.f41991f) && C19981l.m26521c(this.f41992g, c11625j.f41992g) && C19981l.m26521c(this.f41993h, c11625j.f41993h) && this.f41994j == c11625j.f41994j;
    }

    public final int hashCode() {
        String str = this.f41986a;
        int iM3470a = C2084W.m3470a(this.f41990e, C1364j.m2296b(C1364j.m2296b(C1362h.m2292b((str == null ? 0 : str.hashCode()) * 31, 31, this.f41987b), 31, this.f41988c), 31, this.f41989d), 31);
        String str2 = this.f41991f;
        int iHashCode = (iM3470a + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f41992g;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        Serializable serializable = this.f41993h;
        return Boolean.hashCode(this.f41994j) + ((iHashCode2 + (serializable != null ? serializable.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "GenericActionSheetCmd(playlistItemOwnerId=" + this.f41986a + ", playlistItemOwnerPersistentId=" + this.f41987b + ", isFavoritePlaylist=" + this.f41988c + ", canRemoveItemsFromPlaylist=" + this.f41989d + ", indexToRemove=" + this.f41990e + ", targetId=" + this.f41991f + ", recommendationId=" + this.f41992g + ", radioUpcomingShows=" + this.f41993h + ", isSongCredits=" + this.f41994j + ")";
    }
}
