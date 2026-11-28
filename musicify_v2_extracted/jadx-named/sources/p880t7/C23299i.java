package p880t7;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1364j;
import p134G4.C1505A;
import p295O1.C4292f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: t7.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23299i {

    /* JADX INFO: renamed from: a */
    public final String f77900a;

    /* JADX INFO: renamed from: b */
    public final float f77901b;

    /* JADX INFO: renamed from: c */
    public final boolean f77902c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21222a<Unit> f77903d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21222a<Unit> f77904e;

    public C23299i() {
        throw null;
    }

    public C23299i(String str, float f10, boolean z10, InterfaceC21222a onRevealed, InterfaceC21222a onGaveUp) {
        C19981l.m26525g(onRevealed, "onRevealed");
        C19981l.m26525g(onGaveUp, "onGaveUp");
        this.f77900a = str;
        this.f77901b = f10;
        this.f77902c = z10;
        this.f77903d = onRevealed;
        this.f77904e = onGaveUp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23299i)) {
            return false;
        }
        C23299i c23299i = (C23299i) obj;
        return C19981l.m26521c(this.f77900a, c23299i.f77900a) && C4292f.m6472e(this.f77901b, c23299i.f77901b) && this.f77902c == c23299i.f77902c && C19981l.m26521c(this.f77903d, c23299i.f77903d) && C19981l.m26521c(this.f77904e, c23299i.f77904e);
    }

    public final int hashCode() {
        return this.f77904e.hashCode() + ((this.f77903d.hashCode() + C1364j.m2296b(C1361g.m2290b(this.f77901b, this.f77900a.hashCode() * 31, 31), 31, this.f77902c)) * 31);
    }

    public final String toString() {
        String strM6473g = C4292f.m6473g(this.f77901b);
        StringBuilder sb2 = new StringBuilder("RowRevealRequest(rowKey=");
        C1505A.m2596c(sb2, this.f77900a, ", scrollOffset=", strM6473g, ", isPageSettled=");
        sb2.append(this.f77902c);
        sb2.append(", onRevealed=");
        sb2.append(this.f77903d);
        sb2.append(", onGaveUp=");
        sb2.append(this.f77904e);
        sb2.append(")");
        return sb2.toString();
    }
}
