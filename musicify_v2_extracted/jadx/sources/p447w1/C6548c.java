package p447w1;

import O0.i;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.Y;
import p308oi.l;

/* JADX INFO: renamed from: w1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lw1/c;", "Lo1/Y;", "Lw1/f;", "Lw1/u;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C6548c extends Y<C6551f> implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<L, Unit> f80131a;

    /* JADX WARN: Multi-variable type inference failed */
    public C6548c(l<? super L, Unit> lVar) {
        this.f80131a = lVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new C6551f(this.f80131a, false, true);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        ((C6551f) cVar).f80136Q = this.f80131a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6548c) {
            return this.f80131a == ((C6548c) obj).f80131a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f80131a.hashCode();
    }

    @Override // p447w1.u
    public final C6562q u() {
        C6562q c6562q = new C6562q();
        c6562q.f80180c = false;
        c6562q.f80181d = true;
        this.f80131a.invoke(c6562q);
        return c6562q;
    }
}
