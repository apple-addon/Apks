package p447w1;

import O0.i;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.Y;
import p308oi.l;

/* JADX INFO: renamed from: w1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lw1/b;", "Lo1/Y;", "Lw1/f;", "Lw1/u;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C6547b extends Y<C6551f> implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f80129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l<L, Unit> f80130b;

    public C6547b(l lVar, boolean z10) {
        this.f80129a = z10;
        this.f80130b = lVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new C6551f(this.f80130b, this.f80129a, false);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        C6551f c6551f = (C6551f) cVar;
        c6551f.f80134L = this.f80129a;
        c6551f.f80136Q = this.f80130b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6547b)) {
            return false;
        }
        C6547b c6547b = (C6547b) obj;
        return this.f80129a == c6547b.f80129a && this.f80130b == c6547b.f80130b;
    }

    public final int hashCode() {
        return this.f80130b.hashCode() + (Boolean.hashCode(this.f80129a) * 31);
    }

    @Override // p447w1.u
    public final C6562q u() {
        C6562q c6562q = new C6562q();
        c6562q.f80180c = this.f80129a;
        this.f80130b.invoke(c6562q);
        return c6562q;
    }
}
