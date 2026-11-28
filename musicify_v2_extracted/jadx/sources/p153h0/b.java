package p153h0;

import Ck.W;
import O0.i;
import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import p068d0.a;
import p291o1.Y;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lh0/b;", "Lo1/Y;", "Lh0/c;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b extends Y<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p<a, Context, Unit> f58976a;

    /* JADX WARN: Multi-variable type inference failed */
    public b(p<? super a, ? super Context, Unit> pVar) {
        this.f58976a = pVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        c cVar = new c();
        cVar.f58977Q = this.f58976a;
        W w = new W(cVar, 5);
        a aVar = new a();
        aVar.f58975L = w;
        cVar.r2(aVar);
        return cVar;
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        ((c) cVar).f58977Q = this.f58976a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f58976a == ((b) obj).f58976a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f58976a.hashCode();
    }
}
