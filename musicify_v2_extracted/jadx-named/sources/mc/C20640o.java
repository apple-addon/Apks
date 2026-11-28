package mc;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: renamed from: mc.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20640o implements InterfaceC20626a, InterfaceC20649x {

    /* JADX INFO: renamed from: a */
    public final String f67052a;

    /* JADX INFO: renamed from: b */
    public final String f67053b;

    /* JADX INFO: renamed from: c */
    public final String f67054c;

    /* JADX INFO: renamed from: d */
    public final MediaEntity f67055d;

    /* JADX INFO: renamed from: e */
    public final boolean f67056e;

    /* JADX INFO: renamed from: f */
    public final boolean f67057f;

    /* JADX INFO: renamed from: g */
    public final String f67058g;

    /* JADX INFO: renamed from: h */
    public final Integer f67059h;

    public C20640o(String str, String str2, String str3, MediaEntity mediaEntity, boolean z10, boolean z11, String str4, Integer num) {
        this.f67052a = str;
        this.f67053b = str2;
        this.f67054c = str3;
        this.f67055d = mediaEntity;
        this.f67056e = z10;
        this.f67057f = z11;
        this.f67058g = str4;
        this.f67059h = num;
    }

    @Override // mc.InterfaceC20626a
    /* JADX INFO: renamed from: a */
    public final MediaEntity mo27167a() {
        return this.f67055d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20640o)) {
            return false;
        }
        C20640o c20640o = (C20640o) obj;
        return C19981l.m26521c(this.f67052a, c20640o.f67052a) && C19981l.m26521c(this.f67053b, c20640o.f67053b) && C19981l.m26521c(this.f67054c, c20640o.f67054c) && C19981l.m26521c(this.f67055d, c20640o.f67055d) && this.f67056e == c20640o.f67056e && this.f67057f == c20640o.f67057f && C19981l.m26521c(this.f67058g, c20640o.f67058g) && C19981l.m26521c(this.f67059h, c20640o.f67059h);
    }

    @Override // mc.InterfaceC20626a
    public final String getArtworkUrl() {
        return this.f67054c;
    }

    @Override // mc.InterfaceC20649x
    public final String getSubtitle() {
        return this.f67058g;
    }

    @Override // mc.InterfaceC20626a
    public final String getTitle() {
        return this.f67053b;
    }

    public final int hashCode() {
        int iHashCode = this.f67052a.hashCode() * 31;
        String str = this.f67053b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f67054c;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((this.f67055d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f67056e), 31, this.f67057f);
        String str3 = this.f67058g;
        int iHashCode3 = (iM2296b + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f67059h;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @Override // mc.InterfaceC20626a
    public final boolean isActive() {
        return this.f67056e;
    }

    @Override // mc.InterfaceC20626a
    public final boolean isExplicit() {
        return this.f67057f;
    }

    public final String toString() {
        return "ChartsEntity(id=" + this.f67052a + ", title=" + this.f67053b + ", artworkUrl=" + this.f67054c + ", mediaEntity=" + this.f67055d + ", isActive=" + this.f67056e + ", isExplicit=" + this.f67057f + ", subtitle=" + this.f67058g + ", index=" + this.f67059h + ")";
    }
}
