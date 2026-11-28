package p106eg;

import H.C1151a;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import p040bg.f;
import p040bg.p;
import p187ig.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f57332a = 0;

    static {
        f.b[] bVarArr = {new a(p040bg.c.class)};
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
            p.f(new b(p187ig.p.class, new a(p040bg.c.class)), true);
            p.g(new d());
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }
}
