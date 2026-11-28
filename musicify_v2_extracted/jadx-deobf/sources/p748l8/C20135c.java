package p748l8;

import com.apple.android.music.model.QueryContext;
import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: l8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20135c {

    /* JADX INFO: renamed from: a */
    public final EnumC20133a f65064a;

    /* JADX INFO: renamed from: b */
    public final String f65065b;

    /* JADX INFO: renamed from: c */
    public final String f65066c;

    /* JADX INFO: renamed from: d */
    public final String f65067d;

    /* JADX INFO: renamed from: e */
    public final int f65068e;

    /* JADX INFO: renamed from: f */
    public final String f65069f;

    /* JADX INFO: renamed from: g */
    public final String f65070g;

    /* JADX INFO: renamed from: h */
    public final String f65071h;

    /* JADX INFO: renamed from: i */
    public final String f65072i;

    /* JADX INFO: renamed from: j */
    public final String f65073j;

    /* JADX INFO: renamed from: k */
    public final String f65074k;

    /* JADX INFO: renamed from: l */
    public final QueryContext f65075l;

    /* JADX INFO: renamed from: m */
    public final String f65076m;

    /* JADX INFO: renamed from: n */
    public final String f65077n;

    public C20135c(EnumC20133a enumC20133a, String str, String str2, String str3, int i10, String str4, String str5, String lyricsTranslationLocale, String str6, String str7, String str8, QueryContext queryContext, String str9, String str10) {
        C19981l.m26525g(lyricsTranslationLocale, "lyricsTranslationLocale");
        this.f65064a = enumC20133a;
        this.f65065b = str;
        this.f65066c = str2;
        this.f65067d = str3;
        this.f65068e = i10;
        this.f65069f = str4;
        this.f65070g = str5;
        this.f65071h = lyricsTranslationLocale;
        this.f65072i = str6;
        this.f65073j = str7;
        this.f65074k = str8;
        this.f65075l = queryContext;
        this.f65076m = str9;
        this.f65077n = str10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20135c)) {
            return false;
        }
        C20135c c20135c = (C20135c) obj;
        return this.f65064a == c20135c.f65064a && C19981l.m26521c(this.f65065b, c20135c.f65065b) && C19981l.m26521c(this.f65066c, c20135c.f65066c) && C19981l.m26521c(this.f65067d, c20135c.f65067d) && this.f65068e == c20135c.f65068e && C19981l.m26521c(this.f65069f, c20135c.f65069f) && C19981l.m26521c(this.f65070g, c20135c.f65070g) && C19981l.m26521c(this.f65071h, c20135c.f65071h) && C19981l.m26521c(this.f65072i, c20135c.f65072i) && C19981l.m26521c(this.f65073j, c20135c.f65073j) && C19981l.m26521c(this.f65074k, c20135c.f65074k) && C19981l.m26521c(this.f65075l, c20135c.f65075l) && C19981l.m26521c(this.f65076m, c20135c.f65076m) && C19981l.m26521c(this.f65077n, c20135c.f65077n);
    }

    public final int hashCode() {
        int iHashCode = this.f65064a.hashCode() * 31;
        String str = this.f65065b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65066c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65067d;
        int iM3470a = C2084W.m3470a(this.f65068e, (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.f65069f;
        int iHashCode4 = (iM3470a + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f65070g;
        int iM3853a = C2448C.m3853a((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f65071h);
        String str6 = this.f65072i;
        int iHashCode5 = (iM3853a + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f65073j;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f65074k;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        QueryContext queryContext = this.f65075l;
        int iHashCode8 = (iHashCode7 + (queryContext == null ? 0 : queryContext.hashCode())) * 31;
        String str9 = this.f65076m;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f65077n;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReportConcernRequestParams(concernItemType=");
        sb2.append(this.f65064a);
        sb2.append(", id=");
        sb2.append(this.f65065b);
        sb2.append(", commentId=");
        sb2.append(this.f65066c);
        sb2.append(", postTargetId=");
        sb2.append(this.f65067d);
        sb2.append(", contentType=");
        sb2.append(this.f65068e);
        sb2.append(", lyricsVer=");
        sb2.append(this.f65069f);
        sb2.append(", lyricsLineIds=");
        sb2.append(this.f65070g);
        sb2.append(", lyricsTranslationLocale=");
        sb2.append(this.f65071h);
        sb2.append(", postTargetAUCType=");
        sb2.append(this.f65072i);
        sb2.append(", creditSongId=");
        sb2.append(this.f65073j);
        sb2.append(", creditArtistId=");
        sb2.append(this.f65074k);
        sb2.append(", queryContextItem=");
        sb2.append(this.f65075l);
        sb2.append(", playlistEditSessionId=");
        sb2.append(this.f65076m);
        sb2.append(", playlistEditRevisionId=");
        return C2446B.m3847a(sb2, this.f65077n, ")");
    }
}
