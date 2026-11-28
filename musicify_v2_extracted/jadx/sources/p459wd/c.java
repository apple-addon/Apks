package p459wd;

import p164hd.A;
import p440vd.b;
import p440vd.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82308c;

    public c(b bVar, p303od.c cVar, String str) {
        super(bVar, cVar);
        this.f82308c = str;
    }

    @Override // p440vd.d
    public final d a(p303od.c cVar) {
        return this.f82323b == cVar ? this : new c(this.f82322a, cVar, this.f82308c);
    }

    @Override // p459wd.l, p440vd.d
    public final String b() {
        return this.f82308c;
    }

    @Override // p440vd.d
    public final A.a c() {
        return A.a.EXTERNAL_PROPERTY;
    }
}
