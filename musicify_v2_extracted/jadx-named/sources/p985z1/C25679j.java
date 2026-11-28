package p985z1;

import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p195J3.C2533x;

/* JADX INFO: renamed from: z1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25679j {

    /* JADX INFO: renamed from: a */
    public final C25678i f88294a;

    /* JADX INFO: renamed from: b */
    public final int f88295b;

    /* JADX INFO: renamed from: c */
    public final int f88296c;

    public C25679j(C25678i c25678i, int i10, int i11) {
        this.f88294a = c25678i;
        this.f88295b = i10;
        this.f88296c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C25679j)) {
            return false;
        }
        C25679j c25679j = (C25679j) obj;
        return C19981l.m26521c(this.f88294a, c25679j.f88294a) && this.f88295b == c25679j.f88295b && this.f88296c == c25679j.f88296c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f88296c) + C2084W.m3470a(this.f88295b, this.f88294a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BulletSpanWithLevel(bullet=");
        sb2.append(this.f88294a);
        sb2.append(", indentationLevel=");
        sb2.append(this.f88295b);
        sb2.append(", start=");
        return C2533x.m4043d(sb2, this.f88296c, ')');
    }
}
