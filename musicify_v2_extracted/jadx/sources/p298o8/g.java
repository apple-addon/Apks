package p298o8;

import F9.j;
import F9.k;
import J3.C;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f67088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f67089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f67090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f67091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f67092f;

    public g(String id2, String positionUUID, T t9, String str, boolean z10, long j10) {
        l.g(id2, "id");
        l.g(positionUUID, "positionUUID");
        this.f67087a = id2;
        this.f67088b = positionUUID;
        this.f67089c = t9;
        this.f67090d = str;
        this.f67091e = z10;
        this.f67092f = j10;
    }

    public static g a(g gVar, String str, String str2, long j10, int i10) {
        if ((i10 & 2) != 0) {
            str = gVar.f67088b;
        }
        String positionUUID = str;
        if ((i10 & 8) != 0) {
            str2 = gVar.f67090d;
        }
        String str3 = str2;
        boolean z10 = (i10 & 16) != 0 ? gVar.f67091e : true;
        if ((i10 & 32) != 0) {
            j10 = gVar.f67092f;
        }
        String id2 = gVar.f67087a;
        l.g(id2, "id");
        l.g(positionUUID, "positionUUID");
        return new g(id2, positionUUID, gVar.f67089c, str3, z10, j10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return l.c(this.f67087a, gVar.f67087a) && l.c(this.f67088b, gVar.f67088b) && l.c(this.f67089c, gVar.f67089c) && l.c(this.f67090d, gVar.f67090d) && this.f67091e == gVar.f67091e && this.f67092f == gVar.f67092f;
    }

    public final int hashCode() {
        int iA = C.a(this.f67087a.hashCode() * 31, 31, this.f67088b);
        T t9 = this.f67089c;
        int iHashCode = (iA + (t9 == null ? 0 : t9.hashCode())) * 31;
        String str = this.f67090d;
        return Long.hashCode(this.f67092f) + j.b((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.f67091e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RGANode(id=");
        sb2.append(this.f67087a);
        sb2.append(", positionUUID=");
        sb2.append(this.f67088b);
        sb2.append(", value=");
        sb2.append(this.f67089c);
        sb2.append(", predecessorPositionUUID=");
        sb2.append(this.f67090d);
        sb2.append(", tombstone=");
        sb2.append(this.f67091e);
        sb2.append(", timestamp=");
        return k.b(this.f67092f, ")", sb2);
    }
}
