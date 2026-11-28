package p978yg;

import android.os.Build;
import p195J3.C2501h;

/* JADX INFO: renamed from: yg.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25402E extends AbstractC25404G.c {

    /* JADX INFO: renamed from: a */
    public final String f87179a;

    /* JADX INFO: renamed from: b */
    public final String f87180b;

    /* JADX INFO: renamed from: c */
    public final boolean f87181c;

    public C25402E(boolean z10) {
        String str = Build.VERSION.RELEASE;
        String str2 = Build.VERSION.CODENAME;
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f87179a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f87180b = str2;
        this.f87181c = z10;
    }

    @Override // p978yg.AbstractC25404G.c
    /* JADX INFO: renamed from: a */
    public final boolean mo31433a() {
        return this.f87181c;
    }

    @Override // p978yg.AbstractC25404G.c
    /* JADX INFO: renamed from: b */
    public final String mo31434b() {
        return this.f87180b;
    }

    @Override // p978yg.AbstractC25404G.c
    /* JADX INFO: renamed from: c */
    public final String mo31435c() {
        return this.f87179a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC25404G.c)) {
            return false;
        }
        AbstractC25404G.c cVar = (AbstractC25404G.c) obj;
        return this.f87179a.equals(cVar.mo31435c()) && this.f87180b.equals(cVar.mo31434b()) && this.f87181c == cVar.mo31433a();
    }

    public final int hashCode() {
        return (this.f87181c ? 1231 : 1237) ^ ((((this.f87179a.hashCode() ^ 1000003) * 1000003) ^ this.f87180b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OsData{osRelease=");
        sb2.append(this.f87179a);
        sb2.append(", osCodeName=");
        sb2.append(this.f87180b);
        sb2.append(", isRooted=");
        return C2501h.m3991b(sb2, this.f87181c, "}");
    }
}
