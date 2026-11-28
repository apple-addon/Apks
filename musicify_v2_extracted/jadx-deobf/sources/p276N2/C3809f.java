package p276N2;

import androidx.datastore.preferences.protobuf.AbstractC8930h;
import androidx.datastore.preferences.protobuf.AbstractC8957w;
import androidx.datastore.preferences.protobuf.C8923d0;
import androidx.datastore.preferences.protobuf.C8925e0;
import androidx.datastore.preferences.protobuf.C8959y;
import androidx.datastore.preferences.protobuf.InterfaceC8894D;
import androidx.datastore.preferences.protobuf.InterfaceC8908S;
import androidx.datastore.preferences.protobuf.InterfaceC8915Z;
import androidx.datastore.preferences.protobuf.InterfaceC8917a0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: N2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3809f extends AbstractC8957w<C3809f, a> implements InterfaceC8908S {
    private static final C3809f DEFAULT_INSTANCE;
    private static volatile InterfaceC8915Z<C3809f> PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private C8959y.c<String> strings_ = C8923d0.f31107d;

    /* JADX INFO: renamed from: N2.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC8957w.a<C3809f, a> implements InterfaceC8908S {
        public a() {
            super(C3809f.DEFAULT_INSTANCE);
        }
    }

    static {
        C3809f c3809f = new C3809f();
        DEFAULT_INSTANCE = c3809f;
        AbstractC8957w.m12072m(C3809f.class, c3809f);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: o */
    public static void m5785o(C3809f c3809f, Iterable iterable) {
        C8959y.c<String> cVar = c3809f.strings_;
        if (!cVar.mo11807j()) {
            int size = cVar.size();
            c3809f.strings_ = cVar.mo11733k(size == 0 ? 10 : size * 2);
        }
        List list = c3809f.strings_;
        Charset charset = C8959y.f31224a;
        iterable.getClass();
        if (!(iterable instanceof InterfaceC8894D)) {
            if (iterable instanceof InterfaceC8917a0) {
                list.addAll((Collection) iterable);
                return;
            }
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
            }
            int size2 = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size2) + " is null.";
                    for (int size3 = list.size() - 1; size3 >= size2; size3--) {
                        list.remove(size3);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
            return;
        }
        List<?> listM11724h = ((InterfaceC8894D) iterable).m11724h();
        InterfaceC8894D interfaceC8894D = (InterfaceC8894D) list;
        int size4 = list.size();
        for (Object obj2 : listM11724h) {
            if (obj2 == null) {
                String str2 = "Element at index " + (interfaceC8894D.size() - size4) + " is null.";
                for (int size5 = interfaceC8894D.size() - 1; size5 >= size4; size5--) {
                    interfaceC8894D.remove(size5);
                }
                throw new NullPointerException(str2);
            }
            if (obj2 instanceof AbstractC8930h) {
                interfaceC8894D.m11726z();
            } else if (obj2 instanceof byte[]) {
                byte[] bArr = (byte[]) obj2;
                AbstractC8930h.m11846f(bArr, 0, bArr.length);
                interfaceC8894D.m11726z();
            } else {
                interfaceC8894D.add((String) obj2);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public static C3809f m5786p() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: r */
    public static a m5787r() {
        return (a) ((AbstractC8957w.a) DEFAULT_INSTANCE.mo5782f(AbstractC8957w.f.NEW_BUILDER));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8957w
    /* JADX INFO: renamed from: f */
    public final Object mo5782f(AbstractC8957w.f fVar) {
        InterfaceC8915Z bVar;
        switch (C3807d.f12825a[fVar.ordinal()]) {
            case 1:
                return new C3809f();
            case 2:
                return new a();
            case 3:
                return new C8925e0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC8915Z<C3809f> interfaceC8915Z = PARSER;
                if (interfaceC8915Z != null) {
                    return interfaceC8915Z;
                }
                synchronized (C3809f.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC8957w.b();
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: q */
    public final C8959y.c m5788q() {
        return this.strings_;
    }
}
