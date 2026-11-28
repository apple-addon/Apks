package p148gg;

import H.C1151a;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p040bg.f;
import p040bg.k;
import p040bg.p;
import p187ig.C5066a;
import p187ig.J;
import p187ig.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    static {
        f.b[] bVarArr = {new c.a(k.class)};
        HashMap map = new HashMap();
        f.b bVar = bVarArr[0];
        boolean zContainsKey = map.containsKey(bVar.f36131a);
        Class<PrimitiveT> cls = bVar.f36131a;
        if (zContainsKey) {
            throw new IllegalArgumentException(C1151a.d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map.put(cls, bVar);
        GenericDeclaration genericDeclaration = bVarArr[0].f36131a;
        Collections.unmodifiableMap(map);
        int i10 = J.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() throws GeneralSecurityException {
        p.f(new c(v.class, new c.a(k.class)), true);
        p.f(new b(C5066a.class, new a(k.class)), true);
        p.g(new e());
    }
}
