package p501yg;

import J3.C1340h;
import android.os.Build;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends G.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f85285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f85286c;

    public E(boolean z10) {
        String str = Build.VERSION.RELEASE;
        String str2 = Build.VERSION.CODENAME;
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f85284a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f85285b = str2;
        this.f85286c = z10;
    }

    @Override // yg.G.c
    public final boolean a() {
        return this.f85286c;
    }

    @Override // yg.G.c
    public final String b() {
        return this.f85285b;
    }

    @Override // yg.G.c
    public final String c() {
        return this.f85284a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof G.c)) {
            return false;
        }
        G.c cVar = (G.c) obj;
        return this.f85284a.equals(cVar.c()) && this.f85285b.equals(cVar.b()) && this.f85286c == cVar.a();
    }

    public final int hashCode() {
        return (this.f85286c ? 1231 : 1237) ^ ((((this.f85284a.hashCode() ^ 1000003) * 1000003) ^ this.f85285b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OsData{osRelease=");
        sb2.append(this.f85284a);
        sb2.append(", osCodeName=");
        sb2.append(this.f85285b);
        sb2.append(", isRooted=");
        return C1340h.b(sb2, this.f85286c, "}");
    }
}
