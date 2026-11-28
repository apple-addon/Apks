package Hd;

import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class x<T> implements Ed.h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f6296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ed.c f6298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ed.g<T, byte[]> f6299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f6300e;

    public x(l lVar, String str, Ed.c cVar, Ed.g gVar, y yVar) {
        this.f6296a = lVar;
        this.f6297b = str;
        this.f6298c = cVar;
        this.f6299d = gVar;
        this.f6300e = yVar;
    }

    public final void a(Ed.a aVar, Ed.j jVar) {
        Integer num;
        l lVar = this.f6296a;
        String str = this.f6297b;
        Ed.g<T, byte[]> gVar = this.f6299d;
        if (gVar == null) {
            throw new NullPointerException("Null transformer");
        }
        k kVar = new k(lVar, str, aVar, gVar, this.f6298c);
        y yVar = this.f6300e;
        Ed.a aVar2 = kVar.f6270c;
        l lVarE = kVar.f6268a.e(aVar2.f3362c);
        j.a aVar3 = new j.a();
        aVar3.f6263f = new HashMap();
        aVar3.f6261d = Long.valueOf(yVar.f6302a.b());
        aVar3.f6262e = Long.valueOf(yVar.f6303b.b());
        String str2 = kVar.f6269b;
        if (str2 == null) {
            throw new NullPointerException("Null transportName");
        }
        aVar3.f6258a = str2;
        aVar3.f6260c = new o(kVar.f6272e, kVar.f6271d.apply(aVar2.f3361b));
        aVar3.f6259b = aVar2.f3360a;
        Ed.b bVar = aVar2.f3363d;
        if (bVar != null && (num = bVar.f3364a) != null) {
            aVar3.f6264g = num;
        }
        aVar2.getClass();
        yVar.f6304c.a(lVarE, aVar3.b(), jVar);
    }
}
