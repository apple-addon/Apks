package p183ib;

import V0.C2558y;
import java.util.Date;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2558y f59765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f59766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f59767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Date f59769f;

    public d(String str, C2558y c2558y, String str2, String str3, String str4, Date date) {
        this.f59764a = str;
        this.f59765b = c2558y;
        this.f59766c = str2;
        this.f59767d = str3;
        this.f59768e = str4;
        this.f59769f = date;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.c(this.f59764a, dVar.f59764a) && l.c(this.f59765b, dVar.f59765b) && l.c(this.f59766c, dVar.f59766c) && l.c(this.f59767d, dVar.f59767d) && l.c(this.f59768e, dVar.f59768e) && l.c(this.f59769f, dVar.f59769f);
    }

    public final int hashCode() {
        String str = this.f59764a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2558y c2558y = this.f59765b;
        int iHashCode2 = (iHashCode + (c2558y == null ? 0 : Long.hashCode(c2558y.f23313a))) * 31;
        String str2 = this.f59766c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f59767d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f59768e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Date date = this.f59769f;
        return iHashCode5 + (date != null ? date.hashCode() : 0);
    }

    public final String toString() {
        return "SongCreditsHeaderData(artworkUrl=" + this.f59764a + ", artworkBgColor=" + this.f59765b + ", title=" + this.f59766c + ", artistName=" + this.f59767d + ", albumName=" + this.f59768e + ", releaseDate=" + this.f59769f + ")";
    }
}
