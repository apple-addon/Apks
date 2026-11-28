package p693ib;

import java.util.Date;
import kotlin.jvm.internal.C19981l;
import p438V0.C7017y;

/* JADX INFO: renamed from: ib.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19136d {

    /* JADX INFO: renamed from: a */
    public final String f61332a;

    /* JADX INFO: renamed from: b */
    public final C7017y f61333b;

    /* JADX INFO: renamed from: c */
    public final String f61334c;

    /* JADX INFO: renamed from: d */
    public final String f61335d;

    /* JADX INFO: renamed from: e */
    public final String f61336e;

    /* JADX INFO: renamed from: f */
    public final Date f61337f;

    public C19136d(String str, C7017y c7017y, String str2, String str3, String str4, Date date) {
        this.f61332a = str;
        this.f61333b = c7017y;
        this.f61334c = str2;
        this.f61335d = str3;
        this.f61336e = str4;
        this.f61337f = date;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19136d)) {
            return false;
        }
        C19136d c19136d = (C19136d) obj;
        return C19981l.m26521c(this.f61332a, c19136d.f61332a) && C19981l.m26521c(this.f61333b, c19136d.f61333b) && C19981l.m26521c(this.f61334c, c19136d.f61334c) && C19981l.m26521c(this.f61335d, c19136d.f61335d) && C19981l.m26521c(this.f61336e, c19136d.f61336e) && C19981l.m26521c(this.f61337f, c19136d.f61337f);
    }

    public final int hashCode() {
        String str = this.f61332a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C7017y c7017y = this.f61333b;
        int iHashCode2 = (iHashCode + (c7017y == null ? 0 : Long.hashCode(c7017y.f23614a))) * 31;
        String str2 = this.f61334c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f61335d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f61336e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Date date = this.f61337f;
        return iHashCode5 + (date != null ? date.hashCode() : 0);
    }

    public final String toString() {
        return "SongCreditsHeaderData(artworkUrl=" + this.f61332a + ", artworkBgColor=" + this.f61333b + ", title=" + this.f61334c + ", artistName=" + this.f61335d + ", albumName=" + this.f61336e + ", releaseDate=" + this.f61337f + ")";
    }
}
