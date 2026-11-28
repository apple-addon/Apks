package M3;

import java.util.List;
import p509z3.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f12013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<I> f12014b;

    public c(a aVar, List list) {
        this.f12013a = aVar;
        this.f12014b = list;
    }

    @Override // M3.i
    public final V3.k.a<g> a(f fVar, d dVar) {
        this.f12013a.getClass();
        return new Q3.b(new h(fVar, dVar), this.f12014b);
    }

    @Override // M3.i
    public final V3.k.a<g> createPlaylistParser() {
        return new Q3.b(this.f12013a.createPlaylistParser(), this.f12014b);
    }
}
