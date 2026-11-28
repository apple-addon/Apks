package R1;

import kotlin.Metadata;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LR1/f;", "Lo1/Y;", "LR1/i;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class f extends Y<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b.k f16401a;

    public f(b.k kVar) {
        this.f16401a = kVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new i(this.f16401a);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        i iVar = (i) cVar;
        b.k kVar = this.f16401a;
        iVar.f16407L = kVar;
        if (iVar.f14366H) {
            kVar.invoke(iVar.f16408M);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            return this.f16401a == ((f) obj).f16401a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f16401a.hashCode();
    }
}
