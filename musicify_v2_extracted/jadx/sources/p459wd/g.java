package p459wd;

import Ad.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82310c;

    public g(p303od.g gVar, n nVar) {
        super(gVar, nVar);
        String name = gVar.f67370b.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            this.f82310c = ".";
        } else {
            this.f82310c = name.substring(0, iLastIndexOf + 1);
            name.substring(0, iLastIndexOf);
        }
    }

    @Override // p459wd.f, p440vd.b
    public final String a(Object obj) {
        String name = obj.getClass().getName();
        String str = this.f82310c;
        return name.startsWith(str) ? name.substring(str.length() - 1) : name;
    }
}
