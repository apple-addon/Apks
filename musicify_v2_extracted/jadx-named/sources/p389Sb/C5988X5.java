package p389Sb;

import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p134G4.C1505A;
import p138G8.C1592m;
import p195J3.C2448C;
import p438V0.C7017y;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.X5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5988X5 {

    /* JADX INFO: renamed from: a */
    public final String f20209a;

    /* JADX INFO: renamed from: b */
    public final long f20210b;

    /* JADX INFO: renamed from: c */
    public final C25665X f20211c;

    /* JADX INFO: renamed from: d */
    public final int f20212d;

    public C5988X5(String text, long j10, C25665X style, int i10) {
        C19981l.m26525g(text, "text");
        C19981l.m26525g(style, "style");
        this.f20209a = text;
        this.f20210b = j10;
        this.f20211c = style;
        this.f20212d = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5988X5)) {
            return false;
        }
        C5988X5 c5988x5 = (C5988X5) obj;
        return C19981l.m26521c(this.f20209a, c5988x5.f20209a) && C7017y.m9470c(this.f20210b, c5988x5.f20210b) && C19981l.m26521c(this.f20211c, c5988x5.f20211c) && this.f20212d == c5988x5.f20212d;
    }

    public final int hashCode() {
        int iHashCode = this.f20209a.hashCode() * 31;
        int i10 = C7017y.f23613j;
        return Integer.hashCode(this.f20212d) + C2448C.m3854c(C1362h.m2292b(iHashCode, 31, this.f20210b), 31, this.f20211c);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f20210b);
        StringBuilder sb2 = new StringBuilder("TrackTextStyle(text=");
        C1505A.m2596c(sb2, this.f20209a, ", textColor=", strM9476i, ", style=");
        sb2.append(this.f20211c);
        sb2.append(", maxLines=");
        return C1592m.m2677b(this.f20212d, ")", sb2);
    }
}
