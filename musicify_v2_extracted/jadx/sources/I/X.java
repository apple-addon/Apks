package I;

import F.AbstractC1103k;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X<T> implements A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b<T> f6687a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Aj.C {
        public a() {
            throw null;
        }

        public a(Object obj) {
            C c10 = D.f6597d;
            this.f499a = obj;
            this.f500b = c10;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(aVar.f499a, this.f499a) && kotlin.jvm.internal.l.c((B) aVar.f500b, (B) this.f500b);
        }

        public final int hashCode() {
            Object obj = this.f499a;
            return ((B) this.f500b).hashCode() + W.a(0, (obj != null ? obj.hashCode() : 0) * 31, 31);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends Y<T, a<T>> {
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
        public final a b(int i10, Object obj) {
            a aVar = new a(obj);
            this.f6691c.i(i10, aVar);
            return aVar;
        }
    }

    public X(b<T> bVar) {
        this.f6687a = bVar;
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
    @Override // I.A, I.InterfaceC1249l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final <V extends AbstractC1262s> t1<V> a(S0<T, V> s10) {
        int[] iArr;
        Object[] objArr;
        b<T> bVar = this.f6687a;
        AbstractC1103k abstractC1103k = bVar.f6691c;
        F.A a10 = new F.A(abstractC1103k.f3643e + 2);
        F.B b10 = new F.B(abstractC1103k.f3643e);
        int[] iArr2 = abstractC1103k.f3640b;
        Object[] objArr2 = abstractC1103k.f3641c;
        long[] jArr = abstractC1103k.f3639a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8;
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((255 & j10) < 128) {
                            int i14 = (i10 << 3) + i13;
                            int i15 = iArr2[i14];
                            a aVar = (a) objArr2[i14];
                            a10.e(i15);
                            b10.i(i15, new s1((AbstractC1262s) s10.a().invoke(aVar.f499a), (B) aVar.f500b));
                        }
                        j10 >>= i11;
                        i13++;
                        i11 = i11;
                        iArr2 = iArr2;
                        objArr2 = objArr2;
                    }
                    iArr = iArr2;
                    objArr = objArr2;
                    if (i12 != i11) {
                        break;
                    }
                } else {
                    iArr = iArr2;
                    objArr = objArr2;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                iArr2 = iArr;
                objArr2 = objArr;
            }
        }
        if (!abstractC1103k.a(0)) {
            a10.d();
        }
        if (!abstractC1103k.a(bVar.f6689a)) {
            a10.e(bVar.f6689a);
        }
        int i16 = a10.f3637b;
        if (i16 != 0) {
            int[] iArr3 = a10.f3636a;
            kotlin.jvm.internal.l.g(iArr3, "<this>");
            Arrays.sort(iArr3, 0, i16);
        }
        return new t1<>(a10, b10, bVar.f6689a, bVar.f6690b, D.f6597d);
    }
}
