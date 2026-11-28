package Xg;

import J3.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26385b;

    public a(String str, String str2) {
        this.f26384a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f26385b = str2;
    }

    @Override // Xg.d
    public final String a() {
        return this.f26384a;
    }

    @Override // Xg.d
    public final String b() {
        return this.f26385b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f26384a.equals(dVar.a()) && this.f26385b.equals(dVar.b());
    }

    public final int hashCode() {
        return this.f26385b.hashCode() ^ ((this.f26384a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f26384a);
        sb2.append(", version=");
        return B.a(sb2, this.f26385b, "}");
    }
}
