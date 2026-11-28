package p710j8;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: j8.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19327A {

    /* JADX INFO: renamed from: a */
    public final String f61809a;

    /* JADX INFO: renamed from: b */
    public final String f61810b;

    public C19327A(String str, String str2) {
        this.f61809a = str;
        this.f61810b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19327A)) {
            return false;
        }
        C19327A c19327a = (C19327A) obj;
        return C19981l.m26521c(this.f61809a, c19327a.f61809a) && C19981l.m26521c(this.f61810b, c19327a.f61810b);
    }

    public final int hashCode() {
        return this.f61810b.hashCode() + (this.f61809a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GenreOption(genreId=");
        sb2.append(this.f61809a);
        sb2.append(", displayName=");
        return C2446B.m3847a(sb2, this.f61810b, ")");
    }
}
