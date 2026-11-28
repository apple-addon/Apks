package bg;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17722P;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import p696ig.C19175A;
import p696ig.C19211y;

/* JADX INFO: renamed from: bg.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10037p {

    /* JADX INFO: renamed from: a */
    public static final Logger f36705a = Logger.getLogger(C10037p.class.getName());

    /* JADX INFO: renamed from: b */
    public static final ConcurrentHashMap f36706b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    public static final ConcurrentHashMap f36707c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d */
    public static final ConcurrentHashMap f36708d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    public static final ConcurrentHashMap f36709e;

    /* JADX INFO: renamed from: bg.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        Class<?> mo14293a();

        /* JADX INFO: renamed from: b */
        Set<Class<?>> mo14294b();

        /* JADX INFO: renamed from: c */
        C10025d mo14295c(Class cls) throws GeneralSecurityException;

        /* JADX INFO: renamed from: d */
        C10025d mo14296d();
    }

    static {
        new ConcurrentHashMap();
        f36709e = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m14297a(String str, Class<?> cls, boolean z10) throws GeneralSecurityException {
        ConcurrentHashMap concurrentHashMap = f36706b;
        if (concurrentHashMap.containsKey(str)) {
            a aVar = (a) concurrentHashMap.get(str);
            if (aVar.mo14293a().equals(cls)) {
                if (z10 && !((Boolean) f36708d.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                }
                return;
            }
            f36705a.warning("Attempted overwrite of a registered key manager for key type " + str);
            throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + aVar.mo14293a().getName() + ", cannot be re-registered with " + cls.getName());
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized a m14298b(String str) throws GeneralSecurityException {
        ConcurrentHashMap concurrentHashMap;
        concurrentHashMap = f36706b;
        if (!concurrentHashMap.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (a) concurrentHashMap.get(str);
    }

    /* JADX INFO: renamed from: c */
    public static Object m14299c(String str, byte[] bArr) throws GeneralSecurityException {
        AbstractC17746h.f fVar = AbstractC17746h.f56916b;
        return m14300d(str, AbstractC17746h.m22794f(bArr, 0, bArr.length), InterfaceC10022a.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: d */
    public static <P> P m14300d(String str, AbstractC17746h abstractC17746h, Class<P> cls) throws GeneralSecurityException {
        a aVarM14298b = m14298b(str);
        if (aVarM14298b.mo14294b().contains(cls)) {
            C10025d c10025dMo14295c = aVarM14298b.mo14295c(cls);
            AbstractC10027f<KeyProtoT> abstractC10027f = c10025dMo14295c.f36683a;
            try {
                InterfaceC17722P interfaceC17722PMo14271e = abstractC10027f.mo14271e(abstractC17746h);
                GenericDeclaration genericDeclaration = c10025dMo14295c.f36684b;
                if (Void.class.equals(genericDeclaration)) {
                    throw new GeneralSecurityException("Cannot create a primitive for Void");
                }
                abstractC10027f.mo14272f(interfaceC17722PMo14271e);
                return (P) abstractC10027f.m14268b(interfaceC17722PMo14271e, genericDeclaration);
            } catch (C17777z e10) {
                throw new GeneralSecurityException("Failures parsing proto of type ".concat(abstractC10027f.f36688a.getName()), e10);
            }
        }
        StringBuilder sb2 = new StringBuilder("Primitive type ");
        sb2.append(cls.getName());
        sb2.append(" not supported by key manager of type ");
        sb2.append(aVarM14298b.mo14293a());
        sb2.append(", supported primitives: ");
        Set<Class<?>> setMo14294b = aVarM14298b.mo14294b();
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = true;
        for (Class<?> cls2 : setMo14294b) {
            if (!z10) {
                sb3.append(", ");
            }
            sb3.append(cls2.getCanonicalName());
            z10 = false;
        }
        sb2.append(sb3.toString());
        throw new GeneralSecurityException(sb2.toString());
    }

    /* JADX INFO: renamed from: e */
    public static synchronized C19211y m14301e(C19175A c19175a) throws GeneralSecurityException {
        C10025d c10025dMo14296d;
        c10025dMo14296d = m14298b(c19175a.m25402v()).mo14296d();
        if (!((Boolean) f36708d.get(c19175a.m25402v())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + c19175a.m25402v());
        }
        return c10025dMo14296d.m14265a(c19175a.m25403w());
    }

    /* JADX INFO: renamed from: f */
    public static synchronized <KeyProtoT extends InterfaceC17722P> void m14302f(AbstractC10027f<KeyProtoT> abstractC10027f, boolean z10) throws GeneralSecurityException {
        try {
            String strMo14267a = abstractC10027f.mo14267a();
            m14297a(strMo14267a, abstractC10027f.getClass(), z10);
            ConcurrentHashMap concurrentHashMap = f36706b;
            if (!concurrentHashMap.containsKey(strMo14267a)) {
                concurrentHashMap.put(strMo14267a, new C10035n(abstractC10027f));
                f36707c.put(strMo14267a, new C10036o());
            }
            f36708d.put(strMo14267a, Boolean.valueOf(z10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static synchronized <B, P> void m14303g(InterfaceC10034m<B, P> interfaceC10034m) throws GeneralSecurityException {
        try {
            Class<P> clsMo14292c = interfaceC10034m.mo14292c();
            ConcurrentHashMap concurrentHashMap = f36709e;
            if (concurrentHashMap.containsKey(clsMo14292c)) {
                InterfaceC10034m interfaceC10034m2 = (InterfaceC10034m) concurrentHashMap.get(clsMo14292c);
                if (!interfaceC10034m.getClass().equals(interfaceC10034m2.getClass())) {
                    f36705a.warning("Attempted overwrite of a registered SetWrapper for type " + clsMo14292c);
                    throw new GeneralSecurityException("SetWrapper for primitive (" + clsMo14292c.getName() + ") is already registered to be " + interfaceC10034m2.getClass().getName() + ", cannot be re-registered with " + interfaceC10034m.getClass().getName());
                }
            }
            concurrentHashMap.put(clsMo14292c, interfaceC10034m);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
