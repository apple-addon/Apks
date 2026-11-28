package p507z1;

import I.W;
import J3.C1366x;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z1.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7022j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7021i f86376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86378c;

    public C7022j(C7021i c7021i, int i10, int i11) {
        this.f86376a = c7021i;
        this.f86377b = i10;
        this.f86378c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7022j)) {
            return false;
        }
        C7022j c7022j = (C7022j) obj;
        return l.c(this.f86376a, c7022j.f86376a) && this.f86377b == c7022j.f86377b && this.f86378c == c7022j.f86378c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f86378c) + W.a(this.f86377b, this.f86376a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BulletSpanWithLevel(bullet=");
        sb2.append(this.f86376a);
        sb2.append(", indentationLevel=");
        sb2.append(this.f86377b);
        sb2.append(", start=");
        return C1366x.d(sb2, this.f86378c, ')');
    }
}
