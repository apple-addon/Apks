package mc;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2446B;

/* JADX INFO: renamed from: mc.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20609F implements InterfaceC20626a {

    /* JADX INFO: renamed from: a */
    public final String f66866a;

    /* JADX INFO: renamed from: b */
    public final String f66867b;

    /* JADX INFO: renamed from: c */
    public final String f66868c;

    /* JADX INFO: renamed from: d */
    public final MediaEntity f66869d;

    /* JADX INFO: renamed from: e */
    public final boolean f66870e;

    /* JADX INFO: renamed from: f */
    public final boolean f66871f;

    /* JADX INFO: renamed from: g */
    public final String f66872g;

    /* JADX INFO: renamed from: h */
    public final Integer f66873h;

    /* JADX INFO: renamed from: i */
    public final String f66874i;

    public C20609F(String str, String str2, String str3, MediaEntity mediaEntity, boolean z10, boolean z11, String str4, Integer num, String str5) {
        this.f66866a = str;
        this.f66867b = str2;
        this.f66868c = str3;
        this.f66869d = mediaEntity;
        this.f66870e = z10;
        this.f66871f = z11;
        this.f66872g = str4;
        this.f66873h = num;
        this.f66874i = str5;
    }

    @Override // mc.InterfaceC20626a
    /* JADX INFO: renamed from: a */
    public final MediaEntity mo27167a() {
        return this.f66869d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20609F)) {
            return false;
        }
        C20609F c20609f = (C20609F) obj;
        return C19981l.m26521c(this.f66866a, c20609f.f66866a) && C19981l.m26521c(this.f66867b, c20609f.f66867b) && C19981l.m26521c(this.f66868c, c20609f.f66868c) && C19981l.m26521c(this.f66869d, c20609f.f66869d) && this.f66870e == c20609f.f66870e && this.f66871f == c20609f.f66871f && C19981l.m26521c(this.f66872g, c20609f.f66872g) && C19981l.m26521c(this.f66873h, c20609f.f66873h) && C19981l.m26521c(this.f66874i, c20609f.f66874i);
    }

    @Override // mc.InterfaceC20626a
    public final String getArtworkUrl() {
        return this.f66868c;
    }

    @Override // mc.InterfaceC20626a
    public final String getTitle() {
        return this.f66867b;
    }

    public final int hashCode() {
        int iHashCode = this.f66866a.hashCode() * 31;
        String str = this.f66867b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66868c;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((this.f66869d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f66870e), 31, this.f66871f);
        String str3 = this.f66872g;
        int iHashCode3 = (iM2296b + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.f66873h;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.f66874i;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // mc.InterfaceC20626a
    public final boolean isActive() {
        return this.f66870e;
    }

    @Override // mc.InterfaceC20626a
    public final boolean isExplicit() {
        return this.f66871f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PinsEntity(id=");
        sb2.append(this.f66866a);
        sb2.append(", title=");
        sb2.append(this.f66867b);
        sb2.append(", artworkUrl=");
        sb2.append(this.f66868c);
        sb2.append(", mediaEntity=");
        sb2.append(this.f66869d);
        sb2.append(", isActive=");
        sb2.append(this.f66870e);
        sb2.append(", isExplicit=");
        sb2.append(this.f66871f);
        sb2.append(", catalogId=");
        sb2.append(this.f66872g);
        sb2.append(", pinAction=");
        sb2.append(this.f66873h);
        sb2.append(", albumAdamId=");
        return C2446B.m3847a(sb2, this.f66874i, ")");
    }
}
