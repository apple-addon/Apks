package p240l8;

import I.W;
import J3.B;
import J3.C;
import com.apple.android.music.model.QueryContext;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f63440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f63441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f63443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f63444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f63445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f63446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f63447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f63448i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f63449j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f63450k;
    public final QueryContext l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f63451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f63452n;

    public c(a aVar, String str, String str2, String str3, int i10, String str4, String str5, String lyricsTranslationLocale, String str6, String str7, String str8, QueryContext queryContext, String str9, String str10) {
        l.g(lyricsTranslationLocale, "lyricsTranslationLocale");
        this.f63440a = aVar;
        this.f63441b = str;
        this.f63442c = str2;
        this.f63443d = str3;
        this.f63444e = i10;
        this.f63445f = str4;
        this.f63446g = str5;
        this.f63447h = lyricsTranslationLocale;
        this.f63448i = str6;
        this.f63449j = str7;
        this.f63450k = str8;
        this.l = queryContext;
        this.f63451m = str9;
        this.f63452n = str10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f63440a == cVar.f63440a && l.c(this.f63441b, cVar.f63441b) && l.c(this.f63442c, cVar.f63442c) && l.c(this.f63443d, cVar.f63443d) && this.f63444e == cVar.f63444e && l.c(this.f63445f, cVar.f63445f) && l.c(this.f63446g, cVar.f63446g) && l.c(this.f63447h, cVar.f63447h) && l.c(this.f63448i, cVar.f63448i) && l.c(this.f63449j, cVar.f63449j) && l.c(this.f63450k, cVar.f63450k) && l.c(this.l, cVar.l) && l.c(this.f63451m, cVar.f63451m) && l.c(this.f63452n, cVar.f63452n);
    }

    public final int hashCode() {
        int iHashCode = this.f63440a.hashCode() * 31;
        String str = this.f63441b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f63442c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f63443d;
        int iA = W.a(this.f63444e, (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.f63445f;
        int iHashCode4 = (iA + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f63446g;
        int iA2 = C.a((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f63447h);
        String str6 = this.f63448i;
        int iHashCode5 = (iA2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f63449j;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f63450k;
        int iHashCode7 = (iHashCode6 + (str8 == null ? 0 : str8.hashCode())) * 31;
        QueryContext queryContext = this.l;
        int iHashCode8 = (iHashCode7 + (queryContext == null ? 0 : queryContext.hashCode())) * 31;
        String str9 = this.f63451m;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f63452n;
        return iHashCode9 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReportConcernRequestParams(concernItemType=");
        sb2.append(this.f63440a);
        sb2.append(", id=");
        sb2.append(this.f63441b);
        sb2.append(", commentId=");
        sb2.append(this.f63442c);
        sb2.append(", postTargetId=");
        sb2.append(this.f63443d);
        sb2.append(", contentType=");
        sb2.append(this.f63444e);
        sb2.append(", lyricsVer=");
        sb2.append(this.f63445f);
        sb2.append(", lyricsLineIds=");
        sb2.append(this.f63446g);
        sb2.append(", lyricsTranslationLocale=");
        sb2.append(this.f63447h);
        sb2.append(", postTargetAUCType=");
        sb2.append(this.f63448i);
        sb2.append(", creditSongId=");
        sb2.append(this.f63449j);
        sb2.append(", creditArtistId=");
        sb2.append(this.f63450k);
        sb2.append(", queryContextItem=");
        sb2.append(this.l);
        sb2.append(", playlistEditSessionId=");
        sb2.append(this.f63451m);
        sb2.append(", playlistEditRevisionId=");
        return B.a(sb2, this.f63452n, ")");
    }
}
