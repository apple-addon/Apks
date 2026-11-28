package eg;

import bg.AbstractC10027f;
import bg.C10037p;
import bg.InterfaceC10024c;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p150H.C1787a;
import p696ig.C19184J;
import p696ig.C19202p;

/* JADX INFO: renamed from: eg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18302c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f58853a = 0;

    static {
        AbstractC10027f.b[] bVarArr = {new C18300a(InterfaceC10024c.class)};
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
            C10037p.m14302f(new C18301b(C19202p.class, new C18300a(InterfaceC10024c.class)), true);
            C10037p.m14303g(new C18303d());
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }
}
