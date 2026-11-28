package p173i1;

import O0.i;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Li1/r;", "Lo1/Y;", "Li1/s;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class r extends Y<C5061s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5045b f59524a;

    public r(C5045b c5045b) {
        this.f59524a = c5045b;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new C5061s(this.f59524a);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        C5061s c5061s = (C5061s) cVar;
        C5045b c5045b = c5061s.f59494M;
        C5045b c5045b2 = this.f59524a;
        if (l.c(c5045b, c5045b2)) {
            return;
        }
        c5061s.f59494M = c5045b2;
        if (c5061s.f59495Q) {
            c5061s.t2();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            return l.c(this.f59524a, ((r) obj).f59524a);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f59524a.hashCode() * 31);
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f59524a + ", overrideDescendants=false)";
    }
}
