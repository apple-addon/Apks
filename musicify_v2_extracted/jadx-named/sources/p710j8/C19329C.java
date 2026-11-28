package p710j8;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: renamed from: j8.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19329C {

    /* JADX INFO: renamed from: a */
    public final C19328B f61815a;

    /* JADX INFO: renamed from: b */
    public final String f61816b;

    /* JADX INFO: renamed from: c */
    public final String f61817c;

    /* JADX INFO: renamed from: d */
    public final String f61818d;

    /* JADX INFO: renamed from: e */
    public final String f61819e;

    public C19329C(C19328B coordinate, String str, String displayName, String title, String subtitle) {
        C19981l.m26525g(coordinate, "coordinate");
        C19981l.m26525g(displayName, "displayName");
        C19981l.m26525g(title, "title");
        C19981l.m26525g(subtitle, "subtitle");
        this.f61815a = coordinate;
        this.f61816b = str;
        this.f61817c = displayName;
        this.f61818d = title;
        this.f61819e = subtitle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19329C)) {
            return false;
        }
        C19329C c19329c = (C19329C) obj;
        return C19981l.m26521c(this.f61815a, c19329c.f61815a) && C19981l.m26521c(this.f61816b, c19329c.f61816b) && C19981l.m26521c(this.f61817c, c19329c.f61817c) && C19981l.m26521c(this.f61818d, c19329c.f61818d) && C19981l.m26521c(this.f61819e, c19329c.f61819e);
    }

    public final int hashCode() {
        return this.f61819e.hashCode() + C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(this.f61815a.hashCode() * 31, 31, this.f61816b), 31, this.f61817c), 31, this.f61818d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LocationOption(coordinate=");
        sb2.append(this.f61815a);
        sb2.append(", geoHash=");
        sb2.append(this.f61816b);
        sb2.append(", displayName=");
        sb2.append(this.f61817c);
        sb2.append(", title=");
        sb2.append(this.f61818d);
        sb2.append(", subtitle=");
        return C2446B.m3847a(sb2, this.f61819e, ")");
    }
}
