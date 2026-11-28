package p192j0;

import O0.i;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lj0/a;", "Lo1/Y;", "Lj0/c;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a extends Y<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<Unit> f59968a;

    public a(p308oi.a<Unit> aVar) {
        this.f59968a = aVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new c(this.f59968a);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        ((c) cVar).f59970Q = this.f59968a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f59968a == ((a) obj).f59968a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f59968a.hashCode();
    }
}
