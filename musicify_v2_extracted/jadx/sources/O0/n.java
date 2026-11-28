package O0;

import H.C1151a;
import kotlin.Metadata;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LO0/n;", "Lo1/Y;", "LO0/o;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class n extends Y<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14387a = 1.0f;

    @Override // p291o1.Y
    public final i.c a() {
        o oVar = new o();
        oVar.f14388L = this.f14387a;
        return oVar;
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        ((o) cVar).f14388L = this.f14387a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && Float.compare(this.f14387a, ((n) obj).f14387a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f14387a);
    }

    public final String toString() {
        return C1151a.e(new StringBuilder("ZIndexElement(zIndex="), this.f14387a, ')');
    }
}
