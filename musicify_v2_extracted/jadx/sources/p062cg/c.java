package p062cg;

import H.C1151a;
import com.google.crypto.tink.shaded.protobuf.P;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p040bg.a;
import p040bg.f;
import p040bg.k;
import p187ig.C5069d;
import p187ig.C5071f;
import p187ig.v;
import p208jg.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends f.b<a, C5069d> {
    @Override // bg.f.b
    public final Object a(P p8) throws GeneralSecurityException {
        C5069d c5069d = (C5069d) p8;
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
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        C5071f c5071fT = c5069d.t();
        f.b bVar2 = (f.b) mapUnmodifiableMap.get(n.class);
        if (bVar2 == null) {
            throw new IllegalArgumentException("Requested primitive class " + n.class.getCanonicalName() + " not supported.");
        }
        n nVar = (n) bVar2.a(c5071fT);
        f.b[] bVarArr2 = {new gg.c.a(k.class)};
        HashMap map2 = new HashMap();
        for (f.b bVar3 : bVarArr2) {
            boolean zContainsKey2 = map2.containsKey(bVar3.f36131a);
            Class<PrimitiveT> cls2 = bVar3.f36131a;
            if (zContainsKey2) {
                throw new IllegalArgumentException(C1151a.d(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map2.put(cls2, bVar3);
        }
        if (bVarArr2.length > 0) {
            GenericDeclaration genericDeclaration2 = bVarArr2[0].f36131a;
        }
        Map mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
        v vVarU = c5069d.u();
        f.b bVar4 = (f.b) mapUnmodifiableMap2.get(k.class);
        if (bVar4 != null) {
            return new p208jg.k(nVar, (k) bVar4.a(vVarU), c5069d.u().v().r());
        }
        throw new IllegalArgumentException("Requested primitive class " + k.class.getCanonicalName() + " not supported.");
    }
}
