package p268mh;

import O0.i;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.Y;
import p308oi.l;

/* JADX INFO: renamed from: mh.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lmh/l;", "Lo1/Y;", "Lmh/k;", "haze_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class C5515l extends Y<C5514k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5525w f65589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f65590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<InterfaceC5518o, Unit> f65591c;

    /* JADX WARN: Multi-variable type inference failed */
    public C5515l(C5525w c5525w, x style, l<? super InterfaceC5518o, Unit> lVar) {
        kotlin.jvm.internal.l.g(style, "style");
        this.f65589a = c5525w;
        this.f65590b = style;
        this.f65591c = lVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new C5514k(this.f65589a, this.f65590b, this.f65591c);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        C5514k node = (C5514k) cVar;
        kotlin.jvm.internal.l.g(node, "node");
        node.f65564L = this.f65589a;
        x value = this.f65590b;
        kotlin.jvm.internal.l.g(value, "value");
        if (!kotlin.jvm.internal.l.c(node.f65569V, value)) {
            node.t2(node.f65569V, value);
            node.f65569V = value;
        }
        node.f65565M = this.f65591c;
        node.u0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5515l)) {
            return false;
        }
        C5515l c5515l = (C5515l) obj;
        return kotlin.jvm.internal.l.c(this.f65589a, c5515l.f65589a) && kotlin.jvm.internal.l.c(this.f65590b, c5515l.f65590b) && kotlin.jvm.internal.l.c(this.f65591c, c5515l.f65591c);
    }

    public final int hashCode() {
        C5525w c5525w = this.f65589a;
        int iHashCode = (this.f65590b.hashCode() + ((c5525w == null ? 0 : c5525w.hashCode()) * 31)) * 31;
        l<InterfaceC5518o, Unit> lVar = this.f65591c;
        return iHashCode + (lVar != null ? lVar.hashCode() : 0);
    }

    public final String toString() {
        return "HazeEffectNodeElement(state=" + this.f65589a + ", style=" + this.f65590b + ", block=" + this.f65591c + ")";
    }
}
