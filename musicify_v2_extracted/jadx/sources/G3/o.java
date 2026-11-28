package G3;

import java.util.TreeSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeSet<h> f4615a = new TreeSet<>(new n());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4616b;

    @Override // G3.a.b
    public final void a(h hVar) {
        this.f4615a.remove(hVar);
        this.f4616b -= hVar.f4583c;
    }

    @Override // G3.a.b
    public final void b(r rVar, s sVar, s sVar2) {
        a(sVar);
        c(rVar, sVar2);
    }

    @Override // G3.a.b
    public final void c(r rVar, s sVar) {
        this.f4615a.add(sVar);
        this.f4616b += sVar.f4583c;
        while (this.f4616b > 104857600) {
            TreeSet<h> treeSet = this.f4615a;
            if (treeSet.isEmpty()) {
                return;
            }
            h hVarFirst = treeSet.first();
            synchronized (rVar) {
                rVar.l(hVarFirst);
            }
        }
    }
}
