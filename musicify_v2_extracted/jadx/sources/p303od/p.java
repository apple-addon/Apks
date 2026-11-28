package p303od;

import Ad.k;
import Ad.n;
import Bd.g;
import Bd.j;
import Bd.r;
import Nj.C1727u0;
import com.fasterxml.jackson.core.b;
import com.fasterxml.jackson.core.d;
import com.fasterxml.jackson.core.l;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p133g1.c;
import p164hd.x;
import p282nd.e;
import p342qd.a;
import p422ud.C;
import p422ud.F;
import p422ud.o;
import p422ud.s;
import p459wd.h;
import p478xd.f;
import p478xd.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends l implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f67382f;
    private static final long serialVersionUID = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f67383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f67384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f67385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f67386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f67387e;

    static {
        k.J1(j.class);
        s sVar = new s();
        sVar.f76821a = new j<>(48, 48);
        sVar.f76822b = true;
        f67382f = new a(null, sVar, n.f463c, r.f1276x, Locale.getDefault(), b.f52460b);
    }

    public p() {
        a aVar;
        int i10 = 7;
        new ConcurrentHashMap(64, 0.6f, 2);
        o oVar = new o();
        System.currentTimeMillis();
        new AtomicReference(new c(i10));
        System.currentTimeMillis();
        new AtomicReference(new C1727u0(i10));
        oVar.f52467b = d.f52463e;
        oVar.f52468c = d.f52464f;
        oVar.f52469d = d.f52465g;
        oVar.f52466a = this;
        this.f67383a = oVar;
        h hVar = new h();
        Bd.p pVar = new Bd.p();
        g[] gVarArr = n.f462b;
        C c10 = new C();
        o oVar2 = new o();
        a aVar2 = f67382f;
        if (aVar2.f74269a == oVar2) {
            aVar = aVar2;
        } else {
            aVar = new a(oVar2, aVar2.f74270b, aVar2.f74271c, aVar2.f74272d, aVar2.f74273e, aVar2.f74274f);
        }
        hd.p.b bVar = hd.p.b.f59216e;
        x.a aVar3 = x.a.f59221c;
        F.a aVar4 = F.a.f76728f;
        p342qd.d dVar = new p342qd.d();
        dVar.f74276a = bVar;
        this.f67384b = new u(aVar, hVar, c10, pVar, dVar);
        this.f67387e = new e(aVar, hVar, c10, pVar, dVar);
        u uVar = this.f67384b;
        n nVar = n.SORT_PROPERTIES_ALPHABETICALLY;
        if (uVar.g(nVar)) {
            u uVar2 = this.f67384b;
            uVar2.getClass();
            int i11 = ~new n[]{nVar}[0].e();
            int i12 = uVar2.f74282a;
            int i13 = i11 & i12;
            this.f67384b = i13 != i12 ? new u(uVar2, i13, uVar2.f67405y) : uVar2;
            e eVar = this.f67387e;
            eVar.getClass();
            int i14 = ~new n[]{nVar}[0].e();
            int i15 = eVar.f74282a;
            int i16 = i14 & i15;
            this.f67387e = i16 != i15 ? new e(eVar, i16, eVar.f67369x) : eVar;
        }
        this.f67385c = new i.a();
        int i17 = p363rd.b.f74945b;
        new ConcurrentHashMap(64, 0.75f, 4);
        new HashMap(8);
        this.f67386d = f.f83811c;
    }

    public final void a(p226kd.b bVar, Object obj) throws IOException {
        Closeable closeable = null;
        u uVar = this.f67384b;
        uVar.getClass();
        v vVar = v.INDENT_OUTPUT;
        int i10 = uVar.f67405y;
        if (vVar.g(i10) && bVar.f52471a == null) {
            e eVar = uVar.f67404x;
            if (eVar != null) {
                eVar.getClass();
                eVar = new e(eVar);
            }
            if (eVar != null) {
                bVar.f52471a = eVar;
            }
        }
        boolean zG = v.WRITE_BIGDECIMAL_AS_PLAIN.g(i10);
        if (zG) {
            int iG = zG ? com.fasterxml.jackson.core.f.b.WRITE_BIGDECIMAL_AS_PLAIN.g() : 0;
            int i11 = iG;
            int i12 = bVar.f59779b;
            int i13 = (iG & i11) | ((~i11) & i12);
            int i14 = i12 ^ i13;
            if (i14 != 0) {
                bVar.f59779b = i13;
                bVar.getClass();
                if ((p185id.a.f59778e & i14) != 0) {
                    bVar.f59780c = com.fasterxml.jackson.core.f.b.WRITE_NUMBERS_AS_STRINGS.e(i13);
                    com.fasterxml.jackson.core.f.b bVar2 = com.fasterxml.jackson.core.f.b.ESCAPE_NON_ASCII;
                    if (bVar2.e(i14)) {
                        if (bVar2.e(i13)) {
                            bVar.f62825h = 127;
                        } else {
                            bVar.f62825h = 0;
                        }
                    }
                    com.fasterxml.jackson.core.f.b bVar3 = com.fasterxml.jackson.core.f.b.STRICT_DUPLICATE_DETECTION;
                    if (bVar3.e(i14)) {
                        if (bVar3.e(i13)) {
                            p226kd.c cVar = bVar.f59781d;
                            if (cVar.f62829d == null) {
                                cVar.f62829d = new p226kd.a(bVar);
                                bVar.f59781d = cVar;
                            }
                        } else {
                            p226kd.c cVar2 = bVar.f59781d;
                            cVar2.f62829d = null;
                            bVar.f59781d = cVar2;
                        }
                    }
                }
                bVar.f62827k = !com.fasterxml.jackson.core.f.b.QUOTE_FIELD_NAMES.e(i13);
            }
        }
        if (!uVar.j(v.CLOSE_CLOSEABLE) || !(obj instanceof Closeable)) {
            try {
                b(uVar).z(bVar, obj);
                bVar.close();
                return;
            } catch (Exception e10) {
                Annotation[] annotationArr = g.f1245a;
                bVar.P0(com.fasterxml.jackson.core.f.b.AUTO_CLOSE_JSON_CONTENT);
                try {
                    bVar.close();
                } catch (Exception e11) {
                    e10.addSuppressed(e11);
                }
                if (e10 instanceof IOException) {
                    throw ((IOException) e10);
                }
                g.q(e10);
                throw new RuntimeException(e10);
            }
        }
        Closeable closeable2 = (Closeable) obj;
        try {
            b(uVar).z(bVar, obj);
            try {
                closeable2.close();
                bVar.close();
            } catch (Exception e12) {
                e = e12;
                Annotation[] annotationArr2 = g.f1245a;
                bVar.P0(com.fasterxml.jackson.core.f.b.AUTO_CLOSE_JSON_CONTENT);
                try {
                    bVar.close();
                } catch (Exception e13) {
                    e.addSuppressed(e13);
                }
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (Exception e14) {
                        e.addSuppressed(e14);
                    }
                }
                if (e instanceof IOException) {
                    throw ((IOException) e);
                }
                g.q(e);
                throw new RuntimeException(e);
            }
        } catch (Exception e15) {
            e = e15;
            closeable = closeable2;
        }
    }

    public final i.a b(u uVar) {
        f fVar = this.f67386d;
        i.a aVar = (i.a) this.f67385c;
        aVar.getClass();
        return new i.a(aVar, uVar, fVar);
    }
}
