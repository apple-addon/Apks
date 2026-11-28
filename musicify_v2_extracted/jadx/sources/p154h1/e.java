package p154h1;

import O0.i;
import R1.r;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lh1/e;", "Lo1/Y;", "Lh1/g;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e extends Y<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f59018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f59019b;

    public e(a aVar, b bVar) {
        this.f59018a = aVar;
        this.f59019b = bVar;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new g(this.f59018a, this.f59019b);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        g gVar = (g) cVar;
        gVar.f59020L = this.f59018a;
        b bVar = gVar.f59021M;
        if (bVar.f59007a == gVar) {
            bVar.f59007a = null;
        }
        b bVar2 = this.f59019b;
        if (bVar2 == null) {
            gVar.f59021M = new b();
        } else if (!bVar2.equals(bVar)) {
            gVar.f59021M = bVar2;
        }
        if (gVar.f14366H) {
            b bVar3 = gVar.f59021M;
            bVar3.f59007a = gVar;
            bVar3.f59008b = null;
            gVar.f59022Q = null;
            bVar3.f59009c = new r(gVar, 1);
            gVar.f59021M.f59010d = gVar.f2();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return l.c(eVar.f59018a, this.f59018a) && l.c(eVar.f59019b, this.f59019b);
    }

    public final int hashCode() {
        int iHashCode = this.f59018a.hashCode() * 31;
        b bVar = this.f59019b;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }
}
