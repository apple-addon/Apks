package mc;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2446B;

/* JADX INFO: renamed from: mc.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20608E implements InterfaceC20626a, InterfaceC20649x, InterfaceC20648w {

    /* JADX INFO: renamed from: a */
    public final String f66860a;

    /* JADX INFO: renamed from: b */
    public final String f66861b;

    /* JADX INFO: renamed from: c */
    public final String f66862c;

    /* JADX INFO: renamed from: d */
    public final MediaEntity f66863d;

    /* JADX INFO: renamed from: e */
    public final String f66864e;

    /* JADX INFO: renamed from: f */
    public final String f66865f;

    public C20608E(String str, String str2, String str3, MediaEntity mediaEntity, String str4, String str5) {
        this.f66860a = str;
        this.f66861b = str2;
        this.f66862c = str3;
        this.f66863d = mediaEntity;
        this.f66864e = str4;
        this.f66865f = str5;
    }

    @Override // mc.InterfaceC20626a
    /* JADX INFO: renamed from: a */
    public final MediaEntity mo27167a() {
        return this.f66863d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20608E)) {
            return false;
        }
        C20608E c20608e = (C20608E) obj;
        return this.f66860a.equals(c20608e.f66860a) && C19981l.m26521c(this.f66861b, c20608e.f66861b) && C19981l.m26521c(this.f66862c, c20608e.f66862c) && this.f66863d.equals(c20608e.f66863d) && C19981l.m26521c(this.f66864e, c20608e.f66864e) && C19981l.m26521c(this.f66865f, c20608e.f66865f);
    }

    @Override // mc.InterfaceC20626a
    public final String getArtworkUrl() {
        return this.f66862c;
    }

    @Override // mc.InterfaceC20648w
    public final String getCaption() {
        return this.f66865f;
    }

    @Override // mc.InterfaceC20649x
    public final String getSubtitle() {
        return this.f66864e;
    }

    @Override // mc.InterfaceC20626a
    public final String getTitle() {
        return this.f66861b;
    }

    public final int hashCode() {
        int iHashCode = this.f66860a.hashCode() * 31;
        String str = this.f66861b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66862c;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((this.f66863d.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, true), 31, false);
        String str3 = this.f66864e;
        int iHashCode3 = (iM2296b + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f66865f;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // mc.InterfaceC20626a
    public final boolean isActive() {
        return true;
    }

    @Override // mc.InterfaceC20626a
    public final boolean isExplicit() {
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NowPlayingSlotEntity(id=");
        sb2.append(this.f66860a);
        sb2.append(", title=");
        sb2.append(this.f66861b);
        sb2.append(", artworkUrl=");
        sb2.append(this.f66862c);
        sb2.append(", mediaEntity=");
        sb2.append(this.f66863d);
        sb2.append(", isActive=true, isExplicit=false, subtitle=");
        sb2.append(this.f66864e);
        sb2.append(", caption=");
        return C2446B.m3847a(sb2, this.f66865f, ")");
    }
}
