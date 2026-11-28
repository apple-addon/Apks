package la;

import com.apple.android.music.R;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p170I.C2084W;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: la.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20292v0 {

    /* JADX INFO: renamed from: a */
    public final String f65830a;

    /* JADX INFO: renamed from: b */
    public final String f65831b;

    /* JADX INFO: renamed from: c */
    public final String f65832c;

    /* JADX INFO: renamed from: d */
    public final String f65833d;

    /* JADX INFO: renamed from: e */
    public final String f65834e;

    /* JADX INFO: renamed from: f */
    public final int f65835f;

    /* JADX INFO: renamed from: g */
    public final String f65836g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC21222a<Unit> f65837h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC21222a<Unit> f65838i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC21222a<Unit> f65839j;

    /* JADX INFO: renamed from: k */
    public final boolean f65840k;

    /* JADX INFO: renamed from: l */
    public final boolean f65841l;

    /* JADX INFO: renamed from: m */
    public final boolean f65842m;

    /* JADX INFO: renamed from: n */
    public final String f65843n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC21222a<Unit> f65844o;

    public C20292v0() {
        throw null;
    }

    public C20292v0(String str, String str2, String str3, String str4, String str5, String str6, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, InterfaceC21222a interfaceC21222a3, boolean z10, boolean z11, boolean z12, String str7, InterfaceC21222a interfaceC21222a4, int i10) {
        str = (i10 & 1) != 0 ? null : str;
        String str8 = (i10 & 2) != 0 ? null : str2;
        String str9 = (i10 & 4) != 0 ? null : str3;
        String str10 = (i10 & 8) != 0 ? null : str4;
        String str11 = (i10 & 16) != 0 ? null : str5;
        InterfaceC21222a interfaceC21222a5 = (i10 & 128) != 0 ? null : interfaceC21222a;
        InterfaceC21222a interfaceC21222a6 = (i10 & 256) != 0 ? null : interfaceC21222a2;
        InterfaceC21222a interfaceC21222a7 = (i10 & 512) != 0 ? null : interfaceC21222a3;
        boolean z13 = (i10 & 1024) != 0 ? false : z10;
        boolean z14 = (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? true : z11;
        boolean z15 = (i10 & 4096) == 0 ? z12 : true;
        String str12 = (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? null : str7;
        InterfaceC21222a interfaceC21222a8 = (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0 ? interfaceC21222a4 : null;
        this.f65830a = str;
        this.f65831b = str8;
        this.f65832c = str9;
        this.f65833d = str10;
        this.f65834e = str11;
        this.f65835f = R.drawable.placeholder_artist;
        this.f65836g = str6;
        this.f65837h = interfaceC21222a5;
        this.f65838i = interfaceC21222a6;
        this.f65839j = interfaceC21222a7;
        this.f65840k = z13;
        this.f65841l = z14;
        this.f65842m = z15;
        this.f65843n = str12;
        this.f65844o = interfaceC21222a8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20292v0)) {
            return false;
        }
        C20292v0 c20292v0 = (C20292v0) obj;
        return C19981l.m26521c(this.f65830a, c20292v0.f65830a) && C19981l.m26521c(this.f65831b, c20292v0.f65831b) && C19981l.m26521c(this.f65832c, c20292v0.f65832c) && C19981l.m26521c(this.f65833d, c20292v0.f65833d) && C19981l.m26521c(this.f65834e, c20292v0.f65834e) && this.f65835f == c20292v0.f65835f && C19981l.m26521c(this.f65836g, c20292v0.f65836g) && C19981l.m26521c(this.f65837h, c20292v0.f65837h) && C19981l.m26521c(this.f65838i, c20292v0.f65838i) && C19981l.m26521c(this.f65839j, c20292v0.f65839j) && this.f65840k == c20292v0.f65840k && this.f65841l == c20292v0.f65841l && this.f65842m == c20292v0.f65842m && C19981l.m26521c(this.f65843n, c20292v0.f65843n) && C19981l.m26521c(this.f65844o, c20292v0.f65844o);
    }

    public final int hashCode() {
        String str = this.f65830a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f65831b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65832c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65833d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f65834e;
        int iM3470a = C2084W.m3470a(this.f65835f, (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.f65836g;
        int iHashCode5 = (iM3470a + (str6 == null ? 0 : str6.hashCode())) * 31;
        InterfaceC21222a<Unit> interfaceC21222a = this.f65837h;
        int iHashCode6 = (iHashCode5 + (interfaceC21222a == null ? 0 : interfaceC21222a.hashCode())) * 31;
        InterfaceC21222a<Unit> interfaceC21222a2 = this.f65838i;
        int iHashCode7 = (iHashCode6 + (interfaceC21222a2 == null ? 0 : interfaceC21222a2.hashCode())) * 31;
        InterfaceC21222a<Unit> interfaceC21222a3 = this.f65839j;
        int iM2296b = C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((iHashCode7 + (interfaceC21222a3 == null ? 0 : interfaceC21222a3.hashCode())) * 31, 31, this.f65840k), 31, this.f65841l), 31, this.f65842m);
        String str7 = this.f65843n;
        int iHashCode8 = (iM2296b + (str7 == null ? 0 : str7.hashCode())) * 31;
        InterfaceC21222a<Unit> interfaceC21222a4 = this.f65844o;
        return iHashCode8 + (interfaceC21222a4 != null ? interfaceC21222a4.hashCode() : 0);
    }

    public final String toString() {
        return "ArtistHeaderInfo(artistId=" + this.f65830a + ", artistImageUrl=" + this.f65831b + ", artistImageCropCode=" + this.f65832c + ", artistMotionUrl=" + this.f65833d + ", artistLogoUrl=" + this.f65834e + ", artistImagePlaceHolderId=" + this.f65835f + ", artistTitle=" + this.f65836g + ", onInfoClicked=" + this.f65837h + ", onPlayClicked=" + this.f65838i + ", onFavoriteClicked=" + this.f65839j + ", isFavorite=" + this.f65840k + ", isInfoEnabled=" + this.f65841l + ", isFavoriteEnabled=" + this.f65842m + ", badgeText=" + this.f65843n + ", onUpcomingConcertsBadgeClicked=" + this.f65844o + ")";
    }
}
