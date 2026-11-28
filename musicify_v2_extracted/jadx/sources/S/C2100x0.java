package S;

import kotlin.Metadata;

/* JADX INFO: renamed from: S.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/x0;", "Lo1/Y;", "LS/y0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2100x0 extends p291o1.Y<C2102y0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18890b;

    public C2100x0(float f10, boolean z10) {
        this.f18889a = f10;
        this.f18890b = z10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C2102y0 c2102y0 = new C2102y0();
        c2102y0.f18898L = this.f18889a;
        c2102y0.f18899M = this.f18890b;
        return c2102y0;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C2102y0 c2102y0 = (C2102y0) cVar;
        c2102y0.f18898L = this.f18889a;
        c2102y0.f18899M = this.f18890b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C2100x0 c2100x0 = obj instanceof C2100x0 ? (C2100x0) obj : null;
        return c2100x0 != null && this.f18889a == c2100x0.f18889a && this.f18890b == c2100x0.f18890b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18890b) + (Float.hashCode(this.f18889a) * 31);
    }
}
