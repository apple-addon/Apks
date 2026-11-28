package p153h0;

import O0.i;
import U0.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p291o1.Y;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lh0/f;", "Lo1/Y;", "Lh0/g;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class f extends Y<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p<c, Continuation<? super Unit>, Object> f58979a;

    /* JADX WARN: Multi-variable type inference failed */
    public f(p<? super c, ? super Continuation<? super Unit>, ? extends Object> pVar) {
        this.f58979a = pVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new g(this.f58979a);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        ((g) cVar).f58980Q = this.f58979a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            return this.f58979a == ((f) obj).f58979a;
        }
        return false;
    }

    public final int hashCode() {
        p<c, Continuation<? super Unit>, Object> pVar = this.f58979a;
        if (pVar != null) {
            return pVar.hashCode();
        }
        return 0;
    }
}
