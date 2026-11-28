package p173i1;

import F9.j;
import O0.i;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p024b0.W1;
import p291o1.C5582q;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Li1/J;", "Lo1/Y;", "Li1/K;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class J extends Y<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5045b f59437a = W1.f34427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5582q f59438b;

    public J(C5582q c5582q) {
        this.f59438b = c5582q;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new K(this.f59437a, this.f59438b);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        K k10 = (K) cVar;
        C5045b c5045b = k10.f59494M;
        C5045b c5045b2 = this.f59437a;
        if (!l.c(c5045b, c5045b2)) {
            k10.f59494M = c5045b2;
            if (k10.f59495Q) {
                k10.t2();
            }
        }
        k10.f59493L = this.f59438b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j10 = (J) obj;
        return l.c(this.f59437a, j10.f59437a) && l.c(this.f59438b, j10.f59438b);
    }

    public final int hashCode() {
        int iB = j.b(this.f59437a.f59477b * 31, 31, false);
        C5582q c5582q = this.f59438b;
        return iB + (c5582q != null ? c5582q.hashCode() : 0);
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + this.f59437a + ", overrideDescendants=false, touchBoundsExpansion=" + this.f59438b + ')';
    }
}
