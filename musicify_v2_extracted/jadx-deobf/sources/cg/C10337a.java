package cg;

import bg.AbstractC10027f;
import bg.C10037p;
import bg.InterfaceC10022a;
import gg.C18769d;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import p150H.C1787a;
import p696ig.C19179E;
import p696ig.C19181G;
import p696ig.C19184J;
import p696ig.C19185K;
import p696ig.C19190d;
import p696ig.C19195i;
import p696ig.C19198l;
import p696ig.C19200n;
import p696ig.C19204r;

/* JADX INFO: renamed from: cg.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10337a {
    static {
        AbstractC10027f.b[] bVarArr = {new C10339c(InterfaceC10022a.class)};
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
        AbstractC10027f.b[] bVarArr2 = {new C10344h(InterfaceC10022a.class)};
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
        AbstractC10027f.b[] bVarArr3 = {new C10346j(InterfaceC10022a.class)};
        HashMap map3 = new HashMap();
        AbstractC10027f.b bVar3 = bVarArr3[0];
        boolean zContainsKey3 = map3.containsKey(bVar3.f36692a);
        Class<PrimitiveT> cls3 = bVar3.f36692a;
        if (zContainsKey3) {
            throw new IllegalArgumentException(C1787a.m3018d(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map3.put(cls3, bVar3);
        GenericDeclaration genericDeclaration3 = bVarArr3[0].f36692a;
        Collections.unmodifiableMap(map3);
        AbstractC10027f.b[] bVarArr4 = {new C10342f(InterfaceC10022a.class)};
        HashMap map4 = new HashMap();
        AbstractC10027f.b bVar4 = bVarArr4[0];
        boolean zContainsKey4 = map4.containsKey(bVar4.f36692a);
        Class<PrimitiveT> cls4 = bVar4.f36692a;
        if (zContainsKey4) {
            throw new IllegalArgumentException(C1787a.m3018d(cls4, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map4.put(cls4, bVar4);
        GenericDeclaration genericDeclaration4 = bVarArr4[0].f36692a;
        Collections.unmodifiableMap(map4);
        AbstractC10027f.b[] bVarArr5 = {new C10350n(InterfaceC10022a.class)};
        HashMap map5 = new HashMap();
        AbstractC10027f.b bVar5 = bVarArr5[0];
        boolean zContainsKey5 = map5.containsKey(bVar5.f36692a);
        Class<PrimitiveT> cls5 = bVar5.f36692a;
        if (zContainsKey5) {
            throw new IllegalArgumentException(C1787a.m3018d(cls5, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map5.put(cls5, bVar5);
        GenericDeclaration genericDeclaration5 = bVarArr5[0].f36692a;
        Collections.unmodifiableMap(map5);
        AbstractC10027f.b[] bVarArr6 = {new C10353q(InterfaceC10022a.class)};
        HashMap map6 = new HashMap();
        AbstractC10027f.b bVar6 = bVarArr6[0];
        boolean zContainsKey6 = map6.containsKey(bVar6.f36692a);
        Class<PrimitiveT> cls6 = bVar6.f36692a;
        if (zContainsKey6) {
            throw new IllegalArgumentException(C1787a.m3018d(cls6, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map6.put(cls6, bVar6);
        GenericDeclaration genericDeclaration6 = bVarArr6[0].f36692a;
        Collections.unmodifiableMap(map6);
        AbstractC10027f.b[] bVarArr7 = {new C10348l(InterfaceC10022a.class)};
        HashMap map7 = new HashMap();
        AbstractC10027f.b bVar7 = bVarArr7[0];
        boolean zContainsKey7 = map7.containsKey(bVar7.f36692a);
        Class<PrimitiveT> cls7 = bVar7.f36692a;
        if (zContainsKey7) {
            throw new IllegalArgumentException(C1787a.m3018d(cls7, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map7.put(cls7, bVar7);
        GenericDeclaration genericDeclaration7 = bVarArr7[0].f36692a;
        Collections.unmodifiableMap(map7);
        AbstractC10027f.b[] bVarArr8 = {new C10355s(InterfaceC10022a.class)};
        HashMap map8 = new HashMap();
        AbstractC10027f.b bVar8 = bVarArr8[0];
        boolean zContainsKey8 = map8.containsKey(bVar8.f36692a);
        Class<PrimitiveT> cls8 = bVar8.f36692a;
        if (zContainsKey8) {
            throw new IllegalArgumentException(C1787a.m3018d(cls8, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
        }
        map8.put(cls8, bVar8);
        GenericDeclaration genericDeclaration8 = bVarArr8[0].f36692a;
        Collections.unmodifiableMap(map8);
        int i11 = C19184J.CONFIG_NAME_FIELD_NUMBER;
        try {
            m14821a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14821a() throws GeneralSecurityException {
        C18769d.m24898a();
        C10037p.m14302f(new C10340d(C19190d.class, new C10339c(InterfaceC10022a.class)), true);
        C10037p.m14302f(new C10343g(C19195i.class, new C10342f(InterfaceC10022a.class)), true);
        C10037p.m14302f(new C10345i(C19198l.class, new C10344h(InterfaceC10022a.class)), true);
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            C10037p.m14302f(new C10347k(C19200n.class, new C10346j(InterfaceC10022a.class)), true);
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
        }
        C10037p.m14302f(new C10349m(C19204r.class, new C10348l(InterfaceC10022a.class)), true);
        C10037p.m14302f(new C10351o(C19179E.class, new C10350n(InterfaceC10022a.class)), true);
        C10037p.m14302f(new C10354r(C19181G.class, new C10353q(InterfaceC10022a.class)), true);
        C10037p.m14302f(new C10356t(C19185K.class, new C10355s(InterfaceC10022a.class)), true);
        C10037p.m14303g(new C10338b());
    }
}
