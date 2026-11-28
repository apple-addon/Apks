package p062cg;

import H.C1151a;
import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p040bg.f;
import p040bg.k;
import p148gg.c;
import p187ig.C5069d;
import p187ig.C5070e;
import p187ig.C5071f;
import p187ig.C5072g;
import p187ig.C5073h;
import p187ig.v;
import p187ig.w;
import p187ig.x;
import p187ig.y;
import p208jg.n;
import p208jg.r;
import p208jg.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends f<C5069d> {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends f.a<C5070e, C5069d> {
        public a() {
            super(C5070e.class);
        }

        @Override // bg.f.a
        public final C5069d a(P p8) throws GeneralSecurityException {
            C5070e c5070e = (C5070e) p8;
            f.b[] bVarArr = {new e(n.class)};
            HashMap map = new HashMap();
            for (f.b bVar : bVarArr) {
                boolean zContainsKey = map.containsKey(bVar.f36131a);
                Class<PrimitiveT> cls = bVar.f36131a;
                if (zContainsKey) {
                    throw new IllegalArgumentException(C1151a.d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                map.put(cls, bVar);
            }
            if (bVarArr.length > 0) {
                GenericDeclaration genericDeclaration = bVarArr[0].f36131a;
            }
            Collections.unmodifiableMap(map);
            C5072g c5072gP = c5070e.p();
            C5071f.b bVarX = C5071f.x();
            C5073h c5073hR = c5072gP.r();
            bVarX.h();
            C5071f.r((C5071f) bVarX.f55534b, c5073hR);
            byte[] bArrA = r.a(c5072gP.q());
            AbstractC4857h.f fVarF = AbstractC4857h.f(bArrA, 0, bArrA.length);
            bVarX.h();
            C5071f.s((C5071f) bVarX.f55534b, fVarF);
            bVarX.h();
            C5071f.q((C5071f) bVarX.f55534b);
            C5071f c5071fF = bVarX.f();
            f.b[] bVarArr2 = {new c.a(k.class)};
            HashMap map2 = new HashMap();
            for (f.b bVar2 : bVarArr2) {
                boolean zContainsKey2 = map2.containsKey(bVar2.f36131a);
                Class<PrimitiveT> cls2 = bVar2.f36131a;
                if (zContainsKey2) {
                    throw new IllegalArgumentException(C1151a.d(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                map2.put(cls2, bVar2);
            }
            if (bVarArr2.length > 0) {
                GenericDeclaration genericDeclaration2 = bVarArr2[0].f36131a;
            }
            Collections.unmodifiableMap(map2);
            w wVarQ = c5070e.q();
            v.b bVarX2 = v.x();
            bVarX2.h();
            v.q((v) bVarX2.f55534b);
            x xVarR = wVarQ.r();
            bVarX2.h();
            v.r((v) bVarX2.f55534b, xVarR);
            byte[] bArrA2 = r.a(wVarQ.q());
            AbstractC4857h.f fVarF2 = AbstractC4857h.f(bArrA2, 0, bArrA2.length);
            bVarX2.h();
            v.s((v) bVarX2.f55534b, fVarF2);
            v vVarF = bVarX2.f();
            C5069d.b bVarW = C5069d.w();
            bVarW.h();
            C5069d.r((C5069d) bVarW.f55534b, c5071fF);
            bVarW.h();
            C5069d.s((C5069d) bVarW.f55534b, vVarF);
            d.this.getClass();
            bVarW.h();
            C5069d.q((C5069d) bVarW.f55534b);
            return bVarW.f();
        }

        @Override // bg.f.a
        public final P b(AbstractC4857h abstractC4857h) throws C4874z {
            return C5070e.r(abstractC4857h, C4864o.a());
        }

        @Override // bg.f.a
        public final void c(P p8) throws GeneralSecurityException {
            C5070e c5070e = (C5070e) p8;
            f.b[] bVarArr = {new e(n.class)};
            HashMap map = new HashMap();
            for (f.b bVar : bVarArr) {
                boolean zContainsKey = map.containsKey(bVar.f36131a);
                Class<PrimitiveT> cls = bVar.f36131a;
                if (zContainsKey) {
                    throw new IllegalArgumentException(C1151a.d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                map.put(cls, bVar);
            }
            if (bVarArr.length > 0) {
                GenericDeclaration genericDeclaration = bVarArr[0].f36131a;
            }
            Collections.unmodifiableMap(map);
            C5072g c5072gP = c5070e.p();
            s.a(c5072gP.q());
            C5073h c5073hR = c5072gP.r();
            if (c5073hR.q() < 12 || c5073hR.q() > 16) {
                throw new GeneralSecurityException("invalid IV size");
            }
            f.b[] bVarArr2 = {new c.a(k.class)};
            HashMap map2 = new HashMap();
            for (f.b bVar2 : bVarArr2) {
                boolean zContainsKey2 = map2.containsKey(bVar2.f36131a);
                Class<PrimitiveT> cls2 = bVar2.f36131a;
                if (zContainsKey2) {
                    throw new IllegalArgumentException(C1151a.d(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                map2.put(cls2, bVar2);
            }
            if (bVarArr2.length > 0) {
                GenericDeclaration genericDeclaration2 = bVarArr2[0].f36131a;
            }
            Collections.unmodifiableMap(map2);
            w wVarQ = c5070e.q();
            if (wVarQ.q() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            c.g(wVarQ.r());
            s.a(c5070e.p().q());
        }
    }

    @Override // p040bg.f
    public final String a() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // p040bg.f
    public final f.a<C5070e, C5069d> c() {
        return new a();
    }

    @Override // p040bg.f
    public final y.c d() {
        return y.c.SYMMETRIC;
    }

    @Override // p040bg.f
    public final P e(AbstractC4857h abstractC4857h) throws C4874z {
        return C5069d.x(abstractC4857h, C4864o.a());
    }

    @Override // p040bg.f
    public final void f(P p8) throws GeneralSecurityException {
        C5069d c5069d = (C5069d) p8;
        s.c(c5069d.v());
        f.b[] bVarArr = {new e(n.class)};
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < 1; i10++) {
            f.b bVar = bVarArr[i10];
            boolean zContainsKey = map.containsKey(bVar.f36131a);
            Class<PrimitiveT> cls = bVar.f36131a;
            if (zContainsKey) {
                throw new IllegalArgumentException(C1151a.d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map.put(cls, bVar);
        }
        GenericDeclaration genericDeclaration = bVarArr[0].f36131a;
        Collections.unmodifiableMap(map);
        C5071f c5071fT = c5069d.t();
        s.c(c5071fT.w());
        s.a(c5071fT.u().size());
        C5073h c5073hV = c5071fT.v();
        if (c5073hV.q() < 12 || c5073hV.q() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
        f.b[] bVarArr2 = {new c.a(k.class)};
        HashMap map2 = new HashMap();
        f.b bVar2 = bVarArr2[0];
        boolean zContainsKey2 = map2.containsKey(bVar2.f36131a);
        Class<PrimitiveT> cls2 = bVar2.f36131a;
        if (zContainsKey2) {
            throw new IllegalArgumentException(C1151a.d(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map2.put(cls2, bVar2);
        GenericDeclaration genericDeclaration2 = bVarArr2[0].f36131a;
        Collections.unmodifiableMap(map2);
        v vVarU = c5069d.u();
        s.c(vVarU.w());
        if (vVarU.u().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        c.g(vVarU.v());
    }
}
