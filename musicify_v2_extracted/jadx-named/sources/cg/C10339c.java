package cg;

import bg.AbstractC10027f;
import bg.InterfaceC10022a;
import bg.InterfaceC10032k;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import gg.C18768c;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p150H.C1787a;
import p696ig.C19190d;
import p696ig.C19192f;
import p696ig.C19208v;
import p717jg.C19552k;
import p717jg.InterfaceC19555n;

/* JADX INFO: renamed from: cg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10339c extends AbstractC10027f.b<InterfaceC10022a, C19190d> {
    @Override // bg.AbstractC10027f.b
    /* JADX INFO: renamed from: a */
    public final Object mo14276a(InterfaceC17722P interfaceC17722P) throws GeneralSecurityException {
        C19190d c19190d = (C19190d) interfaceC17722P;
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
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        C19192f c19192fM25486t = c19190d.m25486t();
        AbstractC10027f.b bVar2 = (AbstractC10027f.b) mapUnmodifiableMap.get(InterfaceC19555n.class);
        if (bVar2 == null) {
            throw new IllegalArgumentException("Requested primitive class " + InterfaceC19555n.class.getCanonicalName() + " not supported.");
        }
        InterfaceC19555n interfaceC19555n = (InterfaceC19555n) bVar2.mo14276a(c19192fM25486t);
        AbstractC10027f.b[] bVarArr2 = {new C18768c.a(InterfaceC10032k.class)};
        HashMap map2 = new HashMap();
        for (AbstractC10027f.b bVar3 : bVarArr2) {
            boolean zContainsKey2 = map2.containsKey(bVar3.f36692a);
            Class<PrimitiveT> cls2 = bVar3.f36692a;
            if (zContainsKey2) {
                throw new IllegalArgumentException(C1787a.m3018d(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
            }
            map2.put(cls2, bVar3);
        }
        if (bVarArr2.length > 0) {
            GenericDeclaration genericDeclaration2 = bVarArr2[0].f36692a;
        }
        Map mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
        C19208v c19208vM25487u = c19190d.m25487u();
        AbstractC10027f.b bVar4 = (AbstractC10027f.b) mapUnmodifiableMap2.get(InterfaceC10032k.class);
        if (bVar4 != null) {
            return new C19552k(interfaceC19555n, (InterfaceC10032k) bVar4.mo14276a(c19208vM25487u), c19190d.m25487u().m25575v().m25583r());
        }
        throw new IllegalArgumentException("Requested primitive class " + InterfaceC10032k.class.getCanonicalName() + " not supported.");
    }
}
