package mc;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2446B;

/* JADX INFO: renamed from: mc.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20610G implements InterfaceC20626a, InterfaceC20649x, InterfaceC20648w {

    /* JADX INFO: renamed from: a */
    public final String f66875a;

    /* JADX INFO: renamed from: b */
    public final String f66876b;

    /* JADX INFO: renamed from: c */
    public final String f66877c;

    /* JADX INFO: renamed from: d */
    public final MediaEntity f66878d;

    /* JADX INFO: renamed from: e */
    public final boolean f66879e;

    /* JADX INFO: renamed from: f */
    public final boolean f66880f;

    /* JADX INFO: renamed from: g */
    public final String f66881g;

    /* JADX INFO: renamed from: h */
    public final String f66882h;

    public C20610G(String str, String str2, String str3, MediaEntity mediaEntity, boolean z10, boolean z11, String str4, String str5) {
        this.f66875a = str;
        this.f66876b = str2;
        this.f66877c = str3;
        this.f66878d = mediaEntity;
        this.f66879e = z10;
        this.f66880f = z11;
        this.f66881g = str4;
        this.f66882h = str5;
    }

    @Override // mc.InterfaceC20626a
    /* JADX INFO: renamed from: a */
    public final MediaEntity mo27167a() {
        return this.f66878d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20610G)) {
            return false;
        }
        C20610G c20610g = (C20610G) obj;
        return C19981l.m26521c(this.f66875a, c20610g.f66875a) && C19981l.m26521c(this.f66876b, c20610g.f66876b) && C19981l.m26521c(this.f66877c, c20610g.f66877c) && C19981l.m26521c(this.f66878d, c20610g.f66878d) && this.f66879e == c20610g.f66879e && this.f66880f == c20610g.f66880f && C19981l.m26521c(this.f66881g, c20610g.f66881g) && C19981l.m26521c(this.f66882h, c20610g.f66882h);
    }

    @Override // mc.InterfaceC20626a
    public final String getArtworkUrl() {
        return this.f66877c;
    }

    @Override // mc.InterfaceC20648w
    public final String getCaption() {
        return this.f66882h;
    }

    @Override // mc.InterfaceC20649x
    public final String getSubtitle() {
        return this.f66881g;
    }

    @Override // mc.InterfaceC20626a
    public final String getTitle() {
        return this.f66876b;
    }

    public final int hashCode() {
        int iHashCode = this.f66875a.hashCode() * 31;
        String str = this.f66876b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66877c;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((this.f66878d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.f66879e), 31, this.f66880f);
        String str3 = this.f66881g;
        int iHashCode3 = (iM2296b + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f66882h;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // mc.InterfaceC20626a
    public final boolean isActive() {
        return this.f66879e;
    }

    @Override // mc.InterfaceC20626a
    public final boolean isExplicit() {
        return this.f66880f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RadioEntity(id=");
        sb2.append(this.f66875a);
        sb2.append(", title=");
        sb2.append(this.f66876b);
        sb2.append(", artworkUrl=");
        sb2.append(this.f66877c);
        sb2.append(", mediaEntity=");
        sb2.append(this.f66878d);
        sb2.append(", isActive=");
        sb2.append(this.f66879e);
        sb2.append(", isExplicit=");
        sb2.append(this.f66880f);
        sb2.append(", subtitle=");
        sb2.append(this.f66881g);
        sb2.append(", caption=");
        return C2446B.m3847a(sb2, this.f66882h, ")");
    }
}
