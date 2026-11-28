package p459wd;

import p164hd.A;
import p303od.c;
import p440vd.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82309c;

    public d(b bVar, c cVar, String str) {
        super(bVar, cVar);
        this.f82309c = str;
    }

    @Override // p459wd.l, p440vd.d
    public final String b() {
        return this.f82309c;
    }

    @Override // p459wd.a, p440vd.d
    public A.a c() {
        return A.a.PROPERTY;
    }

    @Override // p459wd.a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public d a(c cVar) {
        return this.f82323b == cVar ? this : new d(this.f82322a, cVar, this.f82309c);
    }
}
