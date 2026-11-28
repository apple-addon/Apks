package p242la;

import F9.j;
import I.W;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: renamed from: la.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5382v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f64193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f64194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f64195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f64196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f64197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f64198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a<Unit> f64199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a<Unit> f64200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a<Unit> f64201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f64202k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f64203m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f64204n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a<Unit> f64205o;

    public C5382v0() {
        throw null;
    }

    public C5382v0(String str, String str2, String str3, String str4, String str5, String str6, a aVar, a aVar2, a aVar3, boolean z10, boolean z11, boolean z12, String str7, a aVar4, int i10) {
        str = (i10 & 1) != 0 ? null : str;
        String str8 = (i10 & 2) != 0 ? null : str2;
        String str9 = (i10 & 4) != 0 ? null : str3;
        String str10 = (i10 & 8) != 0 ? null : str4;
        String str11 = (i10 & 16) != 0 ? null : str5;
        a aVar5 = (i10 & 128) != 0 ? null : aVar;
        a aVar6 = (i10 & 256) != 0 ? null : aVar2;
        a aVar7 = (i10 & 512) != 0 ? null : aVar3;
        boolean z13 = (i10 & 1024) != 0 ? false : z10;
        boolean z14 = (i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? true : z11;
        boolean z15 = (i10 & 4096) == 0 ? z12 : true;
        String str12 = (i10 & C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : str7;
        a aVar8 = (i10 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0 ? aVar4 : null;
        this.f64192a = str;
        this.f64193b = str8;
        this.f64194c = str9;
        this.f64195d = str10;
        this.f64196e = str11;
        this.f64197f = R.drawable.placeholder_artist;
        this.f64198g = str6;
        this.f64199h = aVar5;
        this.f64200i = aVar6;
        this.f64201j = aVar7;
        this.f64202k = z13;
        this.l = z14;
        this.f64203m = z15;
        this.f64204n = str12;
        this.f64205o = aVar8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5382v0)) {
            return false;
        }
        C5382v0 c5382v0 = (C5382v0) obj;
        return l.c(this.f64192a, c5382v0.f64192a) && l.c(this.f64193b, c5382v0.f64193b) && l.c(this.f64194c, c5382v0.f64194c) && l.c(this.f64195d, c5382v0.f64195d) && l.c(this.f64196e, c5382v0.f64196e) && this.f64197f == c5382v0.f64197f && l.c(this.f64198g, c5382v0.f64198g) && l.c(this.f64199h, c5382v0.f64199h) && l.c(this.f64200i, c5382v0.f64200i) && l.c(this.f64201j, c5382v0.f64201j) && this.f64202k == c5382v0.f64202k && this.l == c5382v0.l && this.f64203m == c5382v0.f64203m && l.c(this.f64204n, c5382v0.f64204n) && l.c(this.f64205o, c5382v0.f64205o);
    }

    public final int hashCode() {
        String str = this.f64192a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f64193b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f64194c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f64195d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f64196e;
        int iA = W.a(this.f64197f, (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.f64198g;
        int iHashCode5 = (iA + (str6 == null ? 0 : str6.hashCode())) * 31;
        a<Unit> aVar = this.f64199h;
        int iHashCode6 = (iHashCode5 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        a<Unit> aVar2 = this.f64200i;
        int iHashCode7 = (iHashCode6 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        a<Unit> aVar3 = this.f64201j;
        int iB = j.b(j.b(j.b((iHashCode7 + (aVar3 == null ? 0 : aVar3.hashCode())) * 31, 31, this.f64202k), 31, this.l), 31, this.f64203m);
        String str7 = this.f64204n;
        int iHashCode8 = (iB + (str7 == null ? 0 : str7.hashCode())) * 31;
        a<Unit> aVar4 = this.f64205o;
        return iHashCode8 + (aVar4 != null ? aVar4.hashCode() : 0);
    }

    public final String toString() {
        return "ArtistHeaderInfo(artistId=" + this.f64192a + ", artistImageUrl=" + this.f64193b + ", artistImageCropCode=" + this.f64194c + ", artistMotionUrl=" + this.f64195d + ", artistLogoUrl=" + this.f64196e + ", artistImagePlaceHolderId=" + this.f64197f + ", artistTitle=" + this.f64198g + ", onInfoClicked=" + this.f64199h + ", onPlayClicked=" + this.f64200i + ", onFavoriteClicked=" + this.f64201j + ", isFavorite=" + this.f64202k + ", isInfoEnabled=" + this.l + ", isFavoriteEnabled=" + this.f64203m + ", badgeText=" + this.f64204n + ", onUpcomingConcertsBadgeClicked=" + this.f64205o + ")";
    }
}
