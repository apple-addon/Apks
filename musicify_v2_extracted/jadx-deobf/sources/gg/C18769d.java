package gg;

import bg.AbstractC10027f;
import bg.C10037p;
import bg.InterfaceC10032k;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p150H.C1787a;
import p696ig.C19184J;
import p696ig.C19187a;
import p696ig.C19208v;

/* JADX INFO: renamed from: gg.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18769d {
    static {
        AbstractC10027f.b[] bVarArr = {new C18768c.a(InterfaceC10032k.class)};
        HashMap map = new HashMap();
        AbstractC10027f.b bVar = bVarArr[0];
        boolean zContainsKey = map.containsKey(bVar.f36692a);
        Class<PrimitiveT> cls = bVar.f36692a;
        if (zContainsKey) {
            throw new IllegalArgumentException(C1787a.m3018d(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map.put(cls, bVar);
        GenericDeclaration genericDeclaration = bVarArr[0].f36692a;
        Collections.unmodifiableMap(map);
        int i10 = C19184J.CONFIG_NAME_FIELD_NUMBER;
        try {
            m24898a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m24898a() throws GeneralSecurityException {
        C10037p.m14302f(new C18768c(C19208v.class, new C18768c.a(InterfaceC10032k.class)), true);
        C10037p.m14302f(new C18767b(C19187a.class, new C18766a(InterfaceC10032k.class)), true);
        C10037p.m14303g(new C18770e());
    }
}
