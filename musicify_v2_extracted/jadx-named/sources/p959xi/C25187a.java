package p959xi;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p1001zi.InterfaceC25939h;
import p980yi.AbstractC25459a0;
import p980yi.AbstractC25488p;
import p980yi.C25489p0;
import vi.InterfaceC23814c;
import vi.InterfaceC23818g;
import vi.InterfaceC23819h;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: xi.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25187a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final boolean m31307a(AbstractC25459a0 abstractC25459a0) {
        if (abstractC25459a0 instanceof InterfaceC23819h) {
            Field fieldM31309a = C25188b.m31309a(abstractC25459a0);
            if (!(fieldM31309a != null ? fieldM31309a.isAccessible() : true)) {
                return false;
            }
            Method methodM31310b = C25188b.m31310b(abstractC25459a0.getGetter());
            if (!(methodM31310b != null ? methodM31310b.isAccessible() : true)) {
                return false;
            }
            Method methodM31310b2 = C25188b.m31310b(((InterfaceC23819h) abstractC25459a0).mo26533e());
            if (!(methodM31310b2 != null ? methodM31310b2.isAccessible() : true)) {
                return false;
            }
        } else {
            Field fieldM31309a2 = C25188b.m31309a(abstractC25459a0);
            if (!(fieldM31309a2 != null ? fieldM31309a2.isAccessible() : true)) {
                return false;
            }
            Method methodM31310b3 = C25188b.m31310b(abstractC25459a0.getGetter());
            if (!(methodM31310b3 != null ? methodM31310b3.isAccessible() : true)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m31308b(InterfaceC23814c interfaceC23814c) {
        InterfaceC25939h<?> interfaceC25939hMo31585n;
        InterfaceC25939h<?> interfaceC25939hMo31587p;
        if (interfaceC23814c instanceof InterfaceC23819h) {
            InterfaceC23823l interfaceC23823l = (InterfaceC23823l) interfaceC23814c;
            Field fieldM31309a = C25188b.m31309a(interfaceC23823l);
            if (fieldM31309a != null) {
                fieldM31309a.setAccessible(true);
            }
            Method methodM31310b = C25188b.m31310b(interfaceC23823l.getGetter());
            if (methodM31310b != null) {
                methodM31310b.setAccessible(true);
            }
            Method methodM31310b2 = C25188b.m31310b(((InterfaceC23819h) interfaceC23814c).mo26533e());
            if (methodM31310b2 != null) {
                methodM31310b2.setAccessible(true);
                return;
            }
            return;
        }
        if (interfaceC23814c instanceof InterfaceC23823l) {
            InterfaceC23823l interfaceC23823l2 = (InterfaceC23823l) interfaceC23814c;
            Field fieldM31309a2 = C25188b.m31309a(interfaceC23823l2);
            if (fieldM31309a2 != null) {
                fieldM31309a2.setAccessible(true);
            }
            Method methodM31310b3 = C25188b.m31310b(interfaceC23823l2.getGetter());
            if (methodM31310b3 != null) {
                methodM31310b3.setAccessible(true);
                return;
            }
            return;
        }
        if (interfaceC23814c instanceof InterfaceC23823l.b) {
            Field fieldM31309a3 = C25188b.m31309a(((InterfaceC23823l.b) interfaceC23814c).mo30178g());
            if (fieldM31309a3 != null) {
                fieldM31309a3.setAccessible(true);
            }
            Method methodM31310b4 = C25188b.m31310b((InterfaceC23818g) interfaceC23814c);
            if (methodM31310b4 != null) {
                methodM31310b4.setAccessible(true);
                return;
            }
            return;
        }
        if (interfaceC23814c instanceof InterfaceC23819h.a) {
            Field fieldM31309a4 = C25188b.m31309a(((InterfaceC23819h.a) interfaceC23814c).mo30178g());
            if (fieldM31309a4 != null) {
                fieldM31309a4.setAccessible(true);
            }
            Method methodM31310b5 = C25188b.m31310b((InterfaceC23818g) interfaceC23814c);
            if (methodM31310b5 != null) {
                methodM31310b5.setAccessible(true);
                return;
            }
            return;
        }
        if (!(interfaceC23814c instanceof InterfaceC23818g)) {
            throw new UnsupportedOperationException("Unknown callable: " + interfaceC23814c + " (" + interfaceC23814c.getClass() + ')');
        }
        InterfaceC23818g interfaceC23818g = (InterfaceC23818g) interfaceC23814c;
        Method methodM31310b6 = C25188b.m31310b(interfaceC23818g);
        if (methodM31310b6 != null) {
            methodM31310b6.setAccessible(true);
        }
        AbstractC25488p abstractC25488pM31622a = C25489p0.m31622a(interfaceC23814c);
        Object objMo32297a = (abstractC25488pM31622a == null || (interfaceC25939hMo31587p = abstractC25488pM31622a.mo31587p()) == null) ? null : interfaceC25939hMo31587p.mo32297a();
        AccessibleObject accessibleObject = objMo32297a instanceof AccessibleObject ? (AccessibleObject) objMo32297a : null;
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        AbstractC25488p abstractC25488pM31622a2 = C25489p0.m31622a(interfaceC23818g);
        Member memberMo32297a = (abstractC25488pM31622a2 == null || (interfaceC25939hMo31585n = abstractC25488pM31622a2.mo31585n()) == null) ? null : interfaceC25939hMo31585n.mo32297a();
        Constructor constructor = memberMo32297a instanceof Constructor ? (Constructor) memberMo32297a : null;
        if (constructor != null) {
            constructor.setAccessible(true);
        }
    }
}
