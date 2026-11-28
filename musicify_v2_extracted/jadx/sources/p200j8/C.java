package p200j8;

import J3.B;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f60244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f60245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60248e;

    public C(B coordinate, String str, String displayName, String title, String subtitle) {
        l.g(coordinate, "coordinate");
        l.g(displayName, "displayName");
        l.g(title, "title");
        l.g(subtitle, "subtitle");
        this.f60244a = coordinate;
        this.f60245b = str;
        this.f60246c = displayName;
        this.f60247d = title;
        this.f60248e = subtitle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        return l.c(this.f60244a, c10.f60244a) && l.c(this.f60245b, c10.f60245b) && l.c(this.f60246c, c10.f60246c) && l.c(this.f60247d, c10.f60247d) && l.c(this.f60248e, c10.f60248e);
    }

    public final int hashCode() {
        return this.f60248e.hashCode() + J3.C.a(J3.C.a(J3.C.a(this.f60244a.hashCode() * 31, 31, this.f60245b), 31, this.f60246c), 31, this.f60247d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LocationOption(coordinate=");
        sb2.append(this.f60244a);
        sb2.append(", geoHash=");
        sb2.append(this.f60245b);
        sb2.append(", displayName=");
        sb2.append(this.f60246c);
        sb2.append(", title=");
        sb2.append(this.f60247d);
        sb2.append(", subtitle=");
        return B.a(sb2, this.f60248e, ")");
    }
}
