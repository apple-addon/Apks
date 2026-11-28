package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p151H0.C1852h;
import p195J3.C2446B;
import p295O1.C4292f;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sb.m4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6099m4 {

    /* JADX INFO: renamed from: a */
    public final C1852h f20577a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<Unit> f20578b;

    /* JADX INFO: renamed from: c */
    public final long f20579c;

    /* JADX INFO: renamed from: d */
    public final float f20580d;

    public C6099m4() {
        throw null;
    }

    public C6099m4(C1852h c1852h, InterfaceC21222a interfaceC21222a, long j10, float f10) {
        this.f20577a = c1852h;
        this.f20578b = interfaceC21222a;
        this.f20579c = j10;
        this.f20580d = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6099m4)) {
            return false;
        }
        C6099m4 c6099m4 = (C6099m4) obj;
        return C19981l.m26521c(this.f20577a, c6099m4.f20577a) && C19981l.m26521c(this.f20578b, c6099m4.f20578b) && C7017y.m9470c(this.f20579c, c6099m4.f20579c) && C4292f.m6472e(this.f20580d, c6099m4.f20580d);
    }

    public final int hashCode() {
        C1852h c1852h = this.f20577a;
        int iHashCode = (c1852h == null ? 0 : c1852h.hashCode()) * 31;
        InterfaceC21222a<Unit> interfaceC21222a = this.f20578b;
        int iHashCode2 = (iHashCode + (interfaceC21222a != null ? interfaceC21222a.hashCode() : 0)) * 31;
        int i10 = C7017y.f23613j;
        return Float.hashCode(this.f20580d) + C1362h.m2292b(iHashCode2, 31, this.f20579c);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f20579c);
        String strM6473g = C4292f.m6473g(this.f20580d);
        StringBuilder sb2 = new StringBuilder("SwipeAction(actionIcon=");
        sb2.append(this.f20577a);
        sb2.append(", clickAction=");
        sb2.append(this.f20578b);
        sb2.append(", actionBackgroundColor=");
        sb2.append(strM9476i);
        sb2.append(", actionWidth=");
        return C2446B.m3847a(sb2, strM6473g, ")");
    }
}
