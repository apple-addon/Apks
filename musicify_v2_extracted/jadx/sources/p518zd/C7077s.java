package p518zd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.k;
import java.io.IOException;
import java.lang.reflect.Modifier;
import p164hd.A;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.n;
import p303od.w;
import p422ud.g;
import p440vd.d;
import p478xd.h;

/* JADX INFO: renamed from: zd.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class C7077s extends U<Object> implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f87419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l<Object> f87420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f87421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f87422f;

    /* JADX INFO: renamed from: zd.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f87423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f87424b;

        public a(d dVar, Object obj) {
            this.f87423a = dVar;
            this.f87424b = obj;
        }

        @Override // p440vd.d
        public final d a(c cVar) {
            throw new UnsupportedOperationException();
        }

        @Override // p440vd.d
        public final String b() {
            return this.f87423a.b();
        }

        @Override // p440vd.d
        public final A.a c() {
            return this.f87423a.c();
        }

        @Override // p440vd.d
        public final p264md.a e(f fVar, p264md.a aVar) throws IOException {
            aVar.f65459a = this.f87424b;
            return this.f87423a.e(fVar, aVar);
        }

        @Override // p440vd.d
        public final p264md.a f(f fVar, p264md.a aVar) throws IOException {
            return this.f87423a.f(fVar, aVar);
        }
    }

    public C7077s(g gVar, l<?> lVar) {
        super(gVar.V0());
        this.f87419c = gVar;
        this.f87420d = lVar;
        this.f87421e = null;
        this.f87422f = true;
    }

    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        boolean z10 = this.f87422f;
        c cVar2 = this.f87421e;
        l<?> lVar = this.f87420d;
        if (lVar == null) {
            p303od.g gVarV0 = this.f87419c.V0();
            if (wVar.f67407a.g(n.USE_STATIC_TYPING) || Modifier.isFinal(gVarV0.f67370b.getModifiers())) {
                l<?> lVarK = wVar.k(gVarV0, cVar);
                Class<?> cls = gVarV0.f67370b;
                boolean zM = false;
                if (!cls.isPrimitive() ? cls == String.class || cls == Integer.class || cls == Boolean.class || cls == Double.class : cls == Integer.TYPE || cls == Boolean.TYPE || cls == Double.TYPE) {
                    zM = Bd.g.m(lVarK);
                }
                if (cVar2 != cVar || lVar != lVarK || zM != z10) {
                    return new C7077s(this, cVar, lVarK, zM);
                }
            }
        } else {
            l<?> lVarQ = wVar.q(lVar, cVar);
            if (cVar2 != cVar || lVar != lVarQ) {
                return new C7077s(this, cVar, lVarQ, z10);
            }
        }
        return this;
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        g gVar = this.f87419c;
        try {
            Object objK1 = gVar.k1(obj);
            if (objK1 == null) {
                wVar.h(fVar);
                return;
            }
            l<Object> lVarL = this.f87420d;
            if (lVarL == null) {
                lVarL = wVar.l(objK1.getClass(), this.f87421e);
            }
            lVarL.f(objK1, fVar, wVar);
        } catch (Exception e10) {
            U.n(wVar, e10, obj, gVar.getName() + "()");
            throw null;
        }
    }

    @Override // p303od.l
    public final void g(Object obj, f fVar, w wVar, d dVar) throws IOException {
        g gVar = this.f87419c;
        try {
            Object objK1 = gVar.k1(obj);
            if (objK1 == null) {
                wVar.h(fVar);
                return;
            }
            l<Object> lVarM = this.f87420d;
            if (lVarM == null) {
                lVarM = wVar.m(objK1.getClass(), this.f87421e);
            } else if (this.f87422f) {
                p264md.a aVarE = dVar.e(fVar, dVar.d(obj, k.VALUE_STRING));
                lVarM.f(objK1, fVar, wVar);
                dVar.f(fVar, aVarE);
                return;
            }
            lVarM.g(objK1, fVar, wVar, new a(dVar, obj));
        } catch (Exception e10) {
            U.n(wVar, e10, obj, gVar.getName() + "()");
            throw null;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(@JsonValue serializer for method ");
        g gVar = this.f87419c;
        sb2.append(gVar.h1());
        sb2.append("#");
        sb2.append(gVar.getName());
        sb2.append(")");
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7077s(C7077s c7077s, c cVar, l<?> lVar, boolean z10) {
        Class cls = c7077s.f87388a;
        super(cls == null ? Object.class : cls);
        this.f87419c = c7077s.f87419c;
        this.f87420d = lVar;
        this.f87421e = cVar;
        this.f87422f = z10;
    }
}
