package p483xi;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p445vi.c;
import p445vi.g;
import p445vi.h;
import p445vi.l;
import p503yi.AbstractC6943p;
import p503yi.a0;
import p503yi.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean a(a0 a0Var) {
        if (a0Var instanceof h) {
            Field fieldA = b.a(a0Var);
            if (!(fieldA != null ? fieldA.isAccessible() : true)) {
                return false;
            }
            Method methodB = b.b(a0Var.getGetter());
            if (!(methodB != null ? methodB.isAccessible() : true)) {
                return false;
            }
            Method methodB2 = b.b(((h) a0Var).e());
            if (!(methodB2 != null ? methodB2.isAccessible() : true)) {
                return false;
            }
        } else {
            Field fieldA2 = b.a(a0Var);
            if (!(fieldA2 != null ? fieldA2.isAccessible() : true)) {
                return false;
            }
            Method methodB3 = b.b(a0Var.getGetter());
            if (!(methodB3 != null ? methodB3.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }

    public static final void b(c cVar) {
        p523zi.h<?> hVarN;
        p523zi.h<?> hVarP;
        if (cVar instanceof h) {
            l lVar = (l) cVar;
            Field fieldA = b.a(lVar);
            if (fieldA != null) {
                fieldA.setAccessible(true);
            }
            Method methodB = b.b(lVar.getGetter());
            if (methodB != null) {
                methodB.setAccessible(true);
            }
            Method methodB2 = b.b(((h) cVar).e());
            if (methodB2 != null) {
                methodB2.setAccessible(true);
                return;
            }
            return;
        }
        if (cVar instanceof l) {
            l lVar2 = (l) cVar;
            Field fieldA2 = b.a(lVar2);
            if (fieldA2 != null) {
                fieldA2.setAccessible(true);
            }
            Method methodB3 = b.b(lVar2.getGetter());
            if (methodB3 != null) {
                methodB3.setAccessible(true);
                return;
            }
            return;
        }
        if (cVar instanceof l.b) {
            Field fieldA3 = b.a(((l.b) cVar).g());
            if (fieldA3 != null) {
                fieldA3.setAccessible(true);
            }
            Method methodB4 = b.b((g) cVar);
            if (methodB4 != null) {
                methodB4.setAccessible(true);
                return;
            }
            return;
        }
        if (cVar instanceof h.a) {
            Field fieldA4 = b.a(((h.a) cVar).g());
            if (fieldA4 != null) {
                fieldA4.setAccessible(true);
            }
            Method methodB5 = b.b((g) cVar);
            if (methodB5 != null) {
                methodB5.setAccessible(true);
                return;
            }
            return;
        }
        if (!(cVar instanceof g)) {
            throw new UnsupportedOperationException("Unknown callable: " + cVar + " (" + cVar.getClass() + ')');
        }
        g gVar = (g) cVar;
        Method methodB6 = b.b(gVar);
        if (methodB6 != null) {
            methodB6.setAccessible(true);
        }
        AbstractC6943p abstractC6943pA = p0.a(cVar);
        Object objA = (abstractC6943pA == null || (hVarP = abstractC6943pA.p()) == null) ? null : hVarP.a();
        AccessibleObject accessibleObject = objA instanceof AccessibleObject ? (AccessibleObject) objA : null;
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        AbstractC6943p abstractC6943pA2 = p0.a(gVar);
        Member memberA = (abstractC6943pA2 == null || (hVarN = abstractC6943pA2.n()) == null) ? null : hVarN.a();
        Constructor constructor = memberA instanceof Constructor ? (Constructor) memberA : null;
        if (constructor != null) {
            constructor.setAccessible(true);
        }
    }
}
