package Sb;

import V0.C2558y;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.m4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2241m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H0.h f20316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<Unit> f20317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20319d;

    public C2241m4() {
        throw null;
    }

    public C2241m4(H0.h hVar, p308oi.a aVar, long j10, float f10) {
        this.f20316a = hVar;
        this.f20317b = aVar;
        this.f20318c = j10;
        this.f20319d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2241m4)) {
            return false;
        }
        C2241m4 c2241m4 = (C2241m4) obj;
        return kotlin.jvm.internal.l.c(this.f20316a, c2241m4.f20316a) && kotlin.jvm.internal.l.c(this.f20317b, c2241m4.f20317b) && C2558y.c(this.f20318c, c2241m4.f20318c) && O1.f.e(this.f20319d, c2241m4.f20319d);
    }

    public final int hashCode() {
        H0.h hVar = this.f20316a;
        int iHashCode = (hVar == null ? 0 : hVar.hashCode()) * 31;
        p308oi.a<Unit> aVar = this.f20317b;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        int i10 = C2558y.f23312j;
        return Float.hashCode(this.f20319d) + F9.h.b(iHashCode2, 31, this.f20318c);
    }

    public final String toString() {
        String strI = C2558y.i(this.f20318c);
        String strG = O1.f.g(this.f20319d);
        StringBuilder sb2 = new StringBuilder("SwipeAction(actionIcon=");
        sb2.append(this.f20316a);
        sb2.append(", clickAction=");
        sb2.append(this.f20317b);
        sb2.append(", actionBackgroundColor=");
        sb2.append(strI);
        sb2.append(", actionWidth=");
        return J3.B.a(sb2, strG, ")");
    }
}
