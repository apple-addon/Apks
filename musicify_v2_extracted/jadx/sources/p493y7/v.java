package p493y7;

import F9.h;
import H.C1151a;
import I.W;
import J3.B;
import V0.C2558y;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f85071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f85073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85074d;

    public v(int i10, long j10, long j11, String contentDescription) {
        l.g(contentDescription, "contentDescription");
        this.f85071a = j10;
        this.f85072b = i10;
        this.f85073c = j11;
        this.f85074d = contentDescription;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return C2558y.c(this.f85071a, vVar.f85071a) && this.f85072b == vVar.f85072b && C2558y.c(this.f85073c, vVar.f85073c) && l.c(this.f85074d, vVar.f85074d);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return this.f85074d.hashCode() + h.b(W.a(this.f85072b, Long.hashCode(this.f85071a) * 31, 31), 31, this.f85073c);
    }

    public final String toString() {
        String strI = C2558y.i(this.f85071a);
        String strI2 = C2558y.i(this.f85073c);
        StringBuilder sbH = C1151a.h("SwipeActionVisuals(background=", strI, ", iconRes=");
        sbH.append(this.f85072b);
        sbH.append(", iconColor=");
        sbH.append(strI2);
        sbH.append(", contentDescription=");
        return B.a(sbH, this.f85074d, ")");
    }
}
