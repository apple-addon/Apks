package S;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/I;", "Lo1/Y;", "LS/J;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class I extends p291o1.Y<J> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f18591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18592b;

    public I(G g10, float f10) {
        this.f18591a = g10;
        this.f18592b = f10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        J j10 = new J();
        j10.f18598L = this.f18591a;
        j10.f18599M = this.f18592b;
        return j10;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        J j10 = (J) cVar;
        j10.f18598L = this.f18591a;
        j10.f18599M = this.f18592b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i10 = (I) obj;
        return this.f18591a == i10.f18591a && this.f18592b == i10.f18592b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f18592b) + (this.f18591a.hashCode() * 31);
    }
}
