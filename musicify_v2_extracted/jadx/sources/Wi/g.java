package Wi;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements u.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f<Object, f.a<Object>> f25095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList<Object> f25096b;

    public g(f<Object, f.a<Object>> fVar, ArrayList<Object> arrayList) {
        this.f25095a = fVar;
        this.f25096b = arrayList;
    }

    @Override // Wi.u.c
    public final u.a b(p087dj.b bVar, Ji.b bVar2) {
        return this.f25095a.q(bVar, bVar2, this.f25096b);
    }

    @Override // Wi.u.c
    public final void a() {
    }
}
