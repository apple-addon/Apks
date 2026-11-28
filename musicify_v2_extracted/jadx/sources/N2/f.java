package N2;

import androidx.datastore.preferences.protobuf.AbstractC2835h;
import androidx.datastore.preferences.protobuf.AbstractC2849w;
import androidx.datastore.preferences.protobuf.C2851y;
import androidx.datastore.preferences.protobuf.D;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.Z;
import androidx.datastore.preferences.protobuf.a0;
import androidx.datastore.preferences.protobuf.d0;
import androidx.datastore.preferences.protobuf.e0;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC2849w<f, a> implements S {
    private static final f DEFAULT_INSTANCE;
    private static volatile Z<f> PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private C2851y.c<String> strings_ = d0.f30652d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2849w.a<f, a> implements S {
        public a() {
            super(f.DEFAULT_INSTANCE);
        }
    }

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        AbstractC2849w.m(f.class, fVar);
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
    public static void o(f fVar, Iterable iterable) {
        C2851y.c<String> cVar = fVar.strings_;
        if (!cVar.j()) {
            int size = cVar.size();
            fVar.strings_ = cVar.k(size == 0 ? 10 : size * 2);
        }
        List list = fVar.strings_;
        Charset charset = C2851y.f30768a;
        iterable.getClass();
        if (!(iterable instanceof D)) {
            if (iterable instanceof a0) {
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
        List<?> listH = ((D) iterable).h();
        D d10 = (D) list;
        int size4 = list.size();
        for (Object obj2 : listH) {
            if (obj2 == null) {
                String str2 = "Element at index " + (d10.size() - size4) + " is null.";
                for (int size5 = d10.size() - 1; size5 >= size4; size5--) {
                    d10.remove(size5);
                }
                throw new NullPointerException(str2);
            }
            if (obj2 instanceof AbstractC2835h) {
                d10.z();
            } else if (obj2 instanceof byte[]) {
                byte[] bArr = (byte[]) obj2;
                AbstractC2835h.f(bArr, 0, bArr.length);
                d10.z();
            } else {
                d10.add((String) obj2);
            }
        }
    }

    public static f p() {
        return DEFAULT_INSTANCE;
    }

    public static a r() {
        return (a) ((AbstractC2849w.a) DEFAULT_INSTANCE.f(AbstractC2849w.f.NEW_BUILDER));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2849w
    public final Object f(AbstractC2849w.f fVar) {
        Z bVar;
        switch (d.f12671a[fVar.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new a();
            case 3:
                return new e0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Z<f> z10 = PARSER;
                if (z10 != null) {
                    return z10;
                }
                synchronized (f.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC2849w.b();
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

    public final C2851y.c q() {
        return this.strings_;
    }
}
