package p040bg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.P;
import java.lang.reflect.GenericDeclaration;
import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import p187ig.A;
import p187ig.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f36144a = Logger.getLogger(p.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f36145b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f36146c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f36147d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f36148e;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        Class<?> a();

        Set<Class<?>> b();

        d c(Class cls) throws GeneralSecurityException;

        d d();
    }

    static {
        new ConcurrentHashMap();
        f36148e = new ConcurrentHashMap();
    }

    public static synchronized void a(String str, Class<?> cls, boolean z10) throws GeneralSecurityException {
        ConcurrentHashMap concurrentHashMap = f36145b;
        if (concurrentHashMap.containsKey(str)) {
            a aVar = (a) concurrentHashMap.get(str);
            if (aVar.a().equals(cls)) {
                if (z10 && !((Boolean) f36147d.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type " + str);
                }
                return;
            }
            f36144a.warning("Attempted overwrite of a registered key manager for key type " + str);
            throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + aVar.a().getName() + ", cannot be re-registered with " + cls.getName());
        }
    }

    public static synchronized a b(String str) throws GeneralSecurityException {
        ConcurrentHashMap concurrentHashMap;
        concurrentHashMap = f36145b;
        if (!concurrentHashMap.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (a) concurrentHashMap.get(str);
    }

    public static Object c(String str, byte[] bArr) throws GeneralSecurityException {
        AbstractC4857h.f fVar = AbstractC4857h.f55442b;
        return d(str, AbstractC4857h.f(bArr, 0, bArr.length), p040bg.a.class);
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
    public static <P> P d(String str, AbstractC4857h abstractC4857h, Class<P> cls) throws GeneralSecurityException {
        a aVarB = b(str);
        if (aVarB.b().contains(cls)) {
            d dVarC = aVarB.c(cls);
            f<KeyProtoT> fVar = dVarC.f36122a;
            try {
                P pE = fVar.e(abstractC4857h);
                GenericDeclaration genericDeclaration = dVarC.f36123b;
                if (Void.class.equals(genericDeclaration)) {
                    throw new GeneralSecurityException("Cannot create a primitive for Void");
                }
                fVar.f(pE);
                return (P) fVar.b(pE, genericDeclaration);
            } catch (C4874z e10) {
                throw new GeneralSecurityException("Failures parsing proto of type ".concat(fVar.f36127a.getName()), e10);
            }
        }
        StringBuilder sb2 = new StringBuilder("Primitive type ");
        sb2.append(cls.getName());
        sb2.append(" not supported by key manager of type ");
        sb2.append(aVarB.a());
        sb2.append(", supported primitives: ");
        Set<Class<?>> setB = aVarB.b();
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = true;
        for (Class<?> cls2 : setB) {
            if (!z10) {
                sb3.append(", ");
            }
            sb3.append(cls2.getCanonicalName());
            z10 = false;
        }
        sb2.append(sb3.toString());
        throw new GeneralSecurityException(sb2.toString());
    }

    public static synchronized y e(A a10) throws GeneralSecurityException {
        d dVarD;
        dVarD = b(a10.v()).d();
        if (!((Boolean) f36147d.get(a10.v())).booleanValue()) {
            throw new GeneralSecurityException("newKey-operation not permitted for key type " + a10.v());
        }
        return dVarD.a(a10.w());
    }

    public static synchronized <KeyProtoT extends P> void f(f<KeyProtoT> fVar, boolean z10) throws GeneralSecurityException {
        try {
            String strA = fVar.a();
            a(strA, fVar.getClass(), z10);
            ConcurrentHashMap concurrentHashMap = f36145b;
            if (!concurrentHashMap.containsKey(strA)) {
                concurrentHashMap.put(strA, new n(fVar));
                f36146c.put(strA, new o());
            }
            f36147d.put(strA, Boolean.valueOf(z10));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized <B, P> void g(m<B, P> mVar) throws GeneralSecurityException {
        try {
            Class<P> clsC = mVar.c();
            ConcurrentHashMap concurrentHashMap = f36148e;
            if (concurrentHashMap.containsKey(clsC)) {
                m mVar2 = (m) concurrentHashMap.get(clsC);
                if (!mVar.getClass().equals(mVar2.getClass())) {
                    f36144a.warning("Attempted overwrite of a registered SetWrapper for type " + clsC);
                    throw new GeneralSecurityException("SetWrapper for primitive (" + clsC.getName() + ") is already registered to be " + mVar2.getClass().getName() + ", cannot be re-registered with " + mVar.getClass().getName());
                }
            }
            concurrentHashMap.put(clsC, mVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
