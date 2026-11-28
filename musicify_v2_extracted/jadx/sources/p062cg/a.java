package p062cg;

import H.C1151a;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import p040bg.f;
import p040bg.p;
import p148gg.d;
import p187ig.C5069d;
import p187ig.C5074i;
import p187ig.C5077l;
import p187ig.E;
import p187ig.G;
import p187ig.J;
import p187ig.K;
import p187ig.n;
import p187ig.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    static {
        f.b[] bVarArr = {new c(p040bg.a.class)};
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
        f.b[] bVarArr2 = {new h(p040bg.a.class)};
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
        f.b[] bVarArr3 = {new j(p040bg.a.class)};
        HashMap map3 = new HashMap();
        f.b bVar3 = bVarArr3[0];
        boolean zContainsKey3 = map3.containsKey(bVar3.f36131a);
        Class<PrimitiveT> cls3 = bVar3.f36131a;
        if (zContainsKey3) {
            throw new IllegalArgumentException(C1151a.d(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map3.put(cls3, bVar3);
        GenericDeclaration genericDeclaration3 = bVarArr3[0].f36131a;
        Collections.unmodifiableMap(map3);
        f.b[] bVarArr4 = {new f(p040bg.a.class)};
        HashMap map4 = new HashMap();
        f.b bVar4 = bVarArr4[0];
        boolean zContainsKey4 = map4.containsKey(bVar4.f36131a);
        Class<PrimitiveT> cls4 = bVar4.f36131a;
        if (zContainsKey4) {
            throw new IllegalArgumentException(C1151a.d(cls4, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map4.put(cls4, bVar4);
        GenericDeclaration genericDeclaration4 = bVarArr4[0].f36131a;
        Collections.unmodifiableMap(map4);
        f.b[] bVarArr5 = {new n(p040bg.a.class)};
        HashMap map5 = new HashMap();
        f.b bVar5 = bVarArr5[0];
        boolean zContainsKey5 = map5.containsKey(bVar5.f36131a);
        Class<PrimitiveT> cls5 = bVar5.f36131a;
        if (zContainsKey5) {
            throw new IllegalArgumentException(C1151a.d(cls5, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map5.put(cls5, bVar5);
        GenericDeclaration genericDeclaration5 = bVarArr5[0].f36131a;
        Collections.unmodifiableMap(map5);
        f.b[] bVarArr6 = {new q(p040bg.a.class)};
        HashMap map6 = new HashMap();
        f.b bVar6 = bVarArr6[0];
        boolean zContainsKey6 = map6.containsKey(bVar6.f36131a);
        Class<PrimitiveT> cls6 = bVar6.f36131a;
        if (zContainsKey6) {
            throw new IllegalArgumentException(C1151a.d(cls6, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map6.put(cls6, bVar6);
        GenericDeclaration genericDeclaration6 = bVarArr6[0].f36131a;
        Collections.unmodifiableMap(map6);
        f.b[] bVarArr7 = {new l(p040bg.a.class)};
        HashMap map7 = new HashMap();
        f.b bVar7 = bVarArr7[0];
        boolean zContainsKey7 = map7.containsKey(bVar7.f36131a);
        Class<PrimitiveT> cls7 = bVar7.f36131a;
        if (zContainsKey7) {
            throw new IllegalArgumentException(C1151a.d(cls7, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map7.put(cls7, bVar7);
        GenericDeclaration genericDeclaration7 = bVarArr7[0].f36131a;
        Collections.unmodifiableMap(map7);
        f.b[] bVarArr8 = {new s(p040bg.a.class)};
        HashMap map8 = new HashMap();
        f.b bVar8 = bVarArr8[0];
        boolean zContainsKey8 = map8.containsKey(bVar8.f36131a);
        Class<PrimitiveT> cls8 = bVar8.f36131a;
        if (zContainsKey8) {
            throw new IllegalArgumentException(C1151a.d(cls8, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map8.put(cls8, bVar8);
        GenericDeclaration genericDeclaration8 = bVarArr8[0].f36131a;
        Collections.unmodifiableMap(map8);
        int i11 = J.CONFIG_NAME_FIELD_NUMBER;
        try {
            a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    public static void a() throws GeneralSecurityException {
        d.a();
        p.f(new d(C5069d.class, new c(p040bg.a.class)), true);
        p.f(new g(C5074i.class, new f(p040bg.a.class)), true);
        p.f(new i(C5077l.class, new h(p040bg.a.class)), true);
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            p.f(new k(n.class, new j(p040bg.a.class)), true);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        p.f(new m(r.class, new l(p040bg.a.class)), true);
        p.f(new o(E.class, new n(p040bg.a.class)), true);
        p.f(new r(G.class, new q(p040bg.a.class)), true);
        p.f(new t(K.class, new s(p040bg.a.class)), true);
        p.g(new b());
    }
}
