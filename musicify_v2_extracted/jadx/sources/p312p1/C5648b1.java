package p312p1;

import O0.i;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p291o1.Y;

/* JADX INFO: renamed from: p1.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lp1/b1;", "Lo1/Y;", "Lp1/d1;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C5648b1 extends Y<d1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67886a;

    public C5648b1(String str) {
        this.f67886a = str;
    }

    @Override // p291o1.Y
    public final i.c a() {
        d1 d1Var = new d1();
        d1Var.f67901L = this.f67886a;
        return d1Var;
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        ((d1) cVar).f67901L = this.f67886a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5648b1)) {
            return false;
        }
        return l.c(this.f67886a, ((C5648b1) obj).f67886a);
    }

    public final int hashCode() {
        return this.f67886a.hashCode();
    }
}
