package mc;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2446B;

/* JADX INFO: renamed from: mc.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20612I implements InterfaceC20626a, InterfaceC20649x, InterfaceC20648w {

    /* JADX INFO: renamed from: a */
    public final String f66889a;

    /* JADX INFO: renamed from: b */
    public final String f66890b;

    /* JADX INFO: renamed from: c */
    public final String f66891c;

    /* JADX INFO: renamed from: d */
    public final MediaEntity f66892d;

    /* JADX INFO: renamed from: e */
    public final boolean f66893e;

    /* JADX INFO: renamed from: f */
    public final boolean f66894f;

    /* JADX INFO: renamed from: g */
    public final String f66895g;

    /* JADX INFO: renamed from: h */
    public final String f66896h;

    /* JADX INFO: renamed from: i */
    public final String f66897i;

    public C20612I(String str, String str2, String str3, MediaEntity mediaEntity, boolean z10, boolean z11, String str4, String str5, String str6) {
        this.f66889a = str;
        this.f66890b = str2;
        this.f66891c = str3;
        this.f66892d = mediaEntity;
        this.f66893e = z10;
        this.f66894f = z11;
        this.f66895g = str4;
        this.f66896h = str5;
        this.f66897i = str6;
    }

    @Override // mc.InterfaceC20626a
    /* JADX INFO: renamed from: a */
    public final MediaEntity mo27167a() {
        return this.f66892d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20612I)) {
            return false;
        }
        C20612I c20612i = (C20612I) obj;
        return C19981l.m26521c(this.f66889a, c20612i.f66889a) && C19981l.m26521c(this.f66890b, c20612i.f66890b) && C19981l.m26521c(this.f66891c, c20612i.f66891c) && C19981l.m26521c(this.f66892d, c20612i.f66892d) && this.f66893e == c20612i.f66893e && this.f66894f == c20612i.f66894f && C19981l.m26521c(this.f66895g, c20612i.f66895g) && C19981l.m26521c(this.f66896h, c20612i.f66896h) && C19981l.m26521c(this.f66897i, c20612i.f66897i);
    }

    @Override // mc.InterfaceC20626a
    public final String getArtworkUrl() {
        return this.f66891c;
    }

    @Override // mc.InterfaceC20648w
    public final String getCaption() {
        return this.f66896h;
    }

    @Override // mc.InterfaceC20649x
    public final String getSubtitle() {
        return this.f66895g;
    }

    @Override // mc.InterfaceC20626a
    public final String getTitle() {
        return this.f66890b;
    }

    public final int hashCode() {
        int iHashCode = this.f66889a.hashCode() * 31;
        String str = this.f66890b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66891c;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((this.f66892d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f66893e), 31, this.f66894f);
        String str3 = this.f66895g;
        int iHashCode3 = (iM2296b + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f66896h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f66897i;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @Override // mc.InterfaceC20626a
    public final boolean isActive() {
        return this.f66893e;
    }

    @Override // mc.InterfaceC20626a
    public final boolean isExplicit() {
        return this.f66894f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RecommendationsEntity(id=");
        sb2.append(this.f66889a);
        sb2.append(", title=");
        sb2.append(this.f66890b);
        sb2.append(", artworkUrl=");
        sb2.append(this.f66891c);
        sb2.append(", mediaEntity=");
        sb2.append(this.f66892d);
        sb2.append(", isActive=");
        sb2.append(this.f66893e);
        sb2.append(", isExplicit=");
        sb2.append(this.f66894f);
        sb2.append(", subtitle=");
        sb2.append(this.f66895g);
        sb2.append(", caption=");
        sb2.append(this.f66896h);
        sb2.append(", catalogId=");
        return C2446B.m3847a(sb2, this.f66897i, ")");
    }
}
