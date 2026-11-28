package cg;

import bg.AbstractC10027f;
import bg.InterfaceC10032k;
import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import gg.C18768c;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p150H.C1787a;
import p696ig.C19190d;
import p696ig.C19191e;
import p696ig.C19192f;
import p696ig.C19193g;
import p696ig.C19194h;
import p696ig.C19208v;
import p696ig.C19209w;
import p696ig.C19210x;
import p696ig.C19211y;
import p717jg.C19559r;
import p717jg.C19560s;
import p717jg.InterfaceC19555n;

/* JADX INFO: renamed from: cg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10340d extends AbstractC10027f<C19190d> {

    /* JADX INFO: renamed from: cg.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC10027f.a<C19191e, C19190d> {
        public a() {
            super(C19191e.class);
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: a */
        public final C19190d mo14273a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19191e c19191e = (C19191e) interfaceC17722P;
            AbstractC10027f.b[] bVarArr = {new C10341e(InterfaceC19555n.class)};
            HashMap map = new HashMap();
            for (AbstractC10027f.b bVar : bVarArr) {
                boolean zContainsKey = map.containsKey(bVar.f36692a);
                Class<PrimitiveT> cls = bVar.f36692a;
                if (zContainsKey) {
                    throw new IllegalArgumentException(C1787a.m3018d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                map.put(cls, bVar);
            }
            if (bVarArr.length > 0) {
                GenericDeclaration genericDeclaration = bVarArr[0].f36692a;
            }
            Collections.unmodifiableMap(map);
            C19193g c19193gM25490p = c19191e.m25490p();
            C19192f.b bVarM25497x = C19192f.m25497x();
            C19194h c19194hM25503r = c19193gM25490p.m25503r();
            bVarM25497x.m23008h();
            C19192f.m25494r((C19192f) bVarM25497x.f57008b, c19194hM25503r);
            byte[] bArrM25939a = C19559r.m25939a(c19193gM25490p.m25502q());
            AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArrM25939a, 0, bArrM25939a.length);
            bVarM25497x.m23008h();
            C19192f.m25495s((C19192f) bVarM25497x.f57008b, fVarM22794f);
            bVarM25497x.m23008h();
            C19192f.m25493q((C19192f) bVarM25497x.f57008b);
            C19192f c19192fM23006f = bVarM25497x.m23006f();
            AbstractC10027f.b[] bVarArr2 = {new C18768c.a(InterfaceC10032k.class)};
            HashMap map2 = new HashMap();
            for (AbstractC10027f.b bVar2 : bVarArr2) {
                boolean zContainsKey2 = map2.containsKey(bVar2.f36692a);
                Class<PrimitiveT> cls2 = bVar2.f36692a;
                if (zContainsKey2) {
                    throw new IllegalArgumentException(C1787a.m3018d(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                map2.put(cls2, bVar2);
            }
            if (bVarArr2.length > 0) {
                GenericDeclaration genericDeclaration2 = bVarArr2[0].f36692a;
            }
            Collections.unmodifiableMap(map2);
            C19209w c19209wM25491q = c19191e.m25491q();
            C19208v.b bVarM25572x = C19208v.m25572x();
            bVarM25572x.m23008h();
            C19208v.m25568q((C19208v) bVarM25572x.f57008b);
            C19210x c19210xM25580r = c19209wM25491q.m25580r();
            bVarM25572x.m23008h();
            C19208v.m25569r((C19208v) bVarM25572x.f57008b, c19210xM25580r);
            byte[] bArrM25939a2 = C19559r.m25939a(c19209wM25491q.m25579q());
            AbstractC17746h.f fVarM22794f2 = AbstractC17746h.m22794f(bArrM25939a2, 0, bArrM25939a2.length);
            bVarM25572x.m23008h();
            C19208v.m25570s((C19208v) bVarM25572x.f57008b, fVarM22794f2);
            C19208v c19208vM23006f = bVarM25572x.m23006f();
            C19190d.b bVarM25484w = C19190d.m25484w();
            bVarM25484w.m23008h();
            C19190d.m25482r((C19190d) bVarM25484w.f57008b, c19192fM23006f);
            bVarM25484w.m23008h();
            C19190d.m25483s((C19190d) bVarM25484w.f57008b, c19208vM23006f);
            C10340d.this.getClass();
            bVarM25484w.m23008h();
            C19190d.m25481q((C19190d) bVarM25484w.f57008b);
            return bVarM25484w.m23006f();
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC17722P mo14274b(AbstractC17746h abstractC17746h) throws C17777z {
            return C19191e.m25489r(abstractC17746h, C17760o.m22927a());
        }

        @Override // bg.AbstractC10027f.a
        /* JADX INFO: renamed from: c */
        public final void mo14275c(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
            C19191e c19191e = (C19191e) interfaceC17722P;
            AbstractC10027f.b[] bVarArr = {new C10341e(InterfaceC19555n.class)};
            HashMap map = new HashMap();
            for (AbstractC10027f.b bVar : bVarArr) {
                boolean zContainsKey = map.containsKey(bVar.f36692a);
                Class<PrimitiveT> cls = bVar.f36692a;
                if (zContainsKey) {
                    throw new IllegalArgumentException(C1787a.m3018d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                map.put(cls, bVar);
            }
            if (bVarArr.length > 0) {
                GenericDeclaration genericDeclaration = bVarArr[0].f36692a;
            }
            Collections.unmodifiableMap(map);
            C19193g c19193gM25490p = c19191e.m25490p();
            C19560s.m25940a(c19193gM25490p.m25502q());
            C19194h c19194hM25503r = c19193gM25490p.m25503r();
            if (c19194hM25503r.m25505q() < 12 || c19194hM25503r.m25505q() > 16) {
                throw new GeneralSecurityException("invalid IV size");
            }
            AbstractC10027f.b[] bVarArr2 = {new C18768c.a(InterfaceC10032k.class)};
            HashMap map2 = new HashMap();
            for (AbstractC10027f.b bVar2 : bVarArr2) {
                boolean zContainsKey2 = map2.containsKey(bVar2.f36692a);
                Class<PrimitiveT> cls2 = bVar2.f36692a;
                if (zContainsKey2) {
                    throw new IllegalArgumentException(C1787a.m3018d(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                map2.put(cls2, bVar2);
            }
            if (bVarArr2.length > 0) {
                GenericDeclaration genericDeclaration2 = bVarArr2[0].f36692a;
            }
            Collections.unmodifiableMap(map2);
            C19209w c19209wM25491q = c19191e.m25491q();
            if (c19209wM25491q.m25579q() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            C18768c.m24897g(c19209wM25491q.m25580r());
            C19560s.m25940a(c19191e.m25490p().m25502q());
        }
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: a */
    public final String mo14267a() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: c */
    public final AbstractC10027f.a<C19191e, C19190d> mo14269c() {
        return new a();
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: d */
    public final C19211y.c mo14270d() {
        return C19211y.c.SYMMETRIC;
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: e */
    public final InterfaceC17722P mo14271e(AbstractC17746h abstractC17746h) throws C17777z {
        return C19190d.m25485x(abstractC17746h, C17760o.m22927a());
    }

    @Override // bg.AbstractC10027f
    /* JADX INFO: renamed from: f */
    public final void mo14272f(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19190d c19190d = (C19190d) interfaceC17722P;
        C19560s.m25942c(c19190d.m25488v());
        AbstractC10027f.b[] bVarArr = {new C10341e(InterfaceC19555n.class)};
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < 1; i10++) {
            AbstractC10027f.b bVar = bVarArr[i10];
            boolean zContainsKey = map.containsKey(bVar.f36692a);
            Class<PrimitiveT> cls = bVar.f36692a;
            if (zContainsKey) {
                throw new IllegalArgumentException(C1787a.m3018d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map.put(cls, bVar);
        }
        GenericDeclaration genericDeclaration = bVarArr[0].f36692a;
        Collections.unmodifiableMap(map);
        C19192f c19192fM25486t = c19190d.m25486t();
        C19560s.m25942c(c19192fM25486t.m25500w());
        C19560s.m25940a(c19192fM25486t.m25498u().size());
        C19194h c19194hM25499v = c19192fM25486t.m25499v();
        if (c19194hM25499v.m25505q() < 12 || c19194hM25499v.m25505q() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
        AbstractC10027f.b[] bVarArr2 = {new C18768c.a(InterfaceC10032k.class)};
        HashMap map2 = new HashMap();
        AbstractC10027f.b bVar2 = bVarArr2[0];
        boolean zContainsKey2 = map2.containsKey(bVar2.f36692a);
        Class<PrimitiveT> cls2 = bVar2.f36692a;
        if (zContainsKey2) {
            throw new IllegalArgumentException(C1787a.m3018d(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map2.put(cls2, bVar2);
        GenericDeclaration genericDeclaration2 = bVarArr2[0].f36692a;
        Collections.unmodifiableMap(map2);
        C19208v c19208vM25487u = c19190d.m25487u();
        C19560s.m25942c(c19208vM25487u.m25576w());
        if (c19208vM25487u.m25574u().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        C18768c.m24897g(c19208vM25487u.m25575v());
    }
}
