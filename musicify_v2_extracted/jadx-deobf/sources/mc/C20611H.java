package mc;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: mc.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20611H implements InterfaceC20626a, InterfaceC20649x, InterfaceC20648w {

    /* JADX INFO: renamed from: a */
    public final String f66883a;

    /* JADX INFO: renamed from: b */
    public final String f66884b;

    /* JADX INFO: renamed from: c */
    public final String f66885c;

    /* JADX INFO: renamed from: d */
    public final MediaEntity f66886d;

    /* JADX INFO: renamed from: e */
    public final boolean f66887e;

    /* JADX INFO: renamed from: f */
    public final String f66888f;

    public C20611H(String str, String str2, String str3, MediaEntity mediaEntity, boolean z10, String str4) {
        this.f66883a = str;
        this.f66884b = str2;
        this.f66885c = str3;
        this.f66886d = mediaEntity;
        this.f66887e = z10;
        this.f66888f = str4;
    }

    @Override // mc.InterfaceC20626a
    /* JADX INFO: renamed from: a */
    public final MediaEntity mo27167a() {
        return this.f66886d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20611H)) {
            return false;
        }
        C20611H c20611h = (C20611H) obj;
        return this.f66883a.equals(c20611h.f66883a) && this.f66884b.equals(c20611h.f66884b) && C19981l.m26521c(this.f66885c, c20611h.f66885c) && this.f66886d.equals(c20611h.f66886d) && this.f66887e == c20611h.f66887e && C19981l.m26521c(this.f66888f, c20611h.f66888f);
    }

    @Override // mc.InterfaceC20626a
    public final String getArtworkUrl() {
        return this.f66885c;
    }

    @Override // mc.InterfaceC20648w
    public final String getCaption() {
        return null;
    }

    @Override // mc.InterfaceC20649x
    public final String getSubtitle() {
        return this.f66888f;
    }

    @Override // mc.InterfaceC20626a
    public final String getTitle() {
        return this.f66884b;
    }

    public final int hashCode() {
        int iM3853a = C2448C.m3853a(this.f66883a.hashCode() * 31, 31, this.f66884b);
        String str = this.f66885c;
        int iM2296b = C1364j.m2296b(C1364j.m2296b((this.f66886d.hashCode() + ((iM3853a + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31, false), 31, this.f66887e);
        String str2 = this.f66888f;
        return (iM2296b + (str2 != null ? str2.hashCode() : 0)) * 31;
    }

    @Override // mc.InterfaceC20626a
    public final boolean isActive() {
        return false;
    }

    @Override // mc.InterfaceC20626a
    public final boolean isExplicit() {
        return this.f66887e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RecentlyPlayedEntity(id=");
        sb2.append(this.f66883a);
        sb2.append(", title=");
        sb2.append(this.f66884b);
        sb2.append(", artworkUrl=");
        sb2.append(this.f66885c);
        sb2.append(", mediaEntity=");
        sb2.append(this.f66886d);
        sb2.append(", isActive=false, isExplicit=");
        sb2.append(this.f66887e);
        sb2.append(", subtitle=");
        return C2446B.m3847a(sb2, this.f66888f, ", caption=null)");
    }
}
