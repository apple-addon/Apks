package p170I;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;
import p019Aj.AbstractC0144C;
import p108F.AbstractC1216k;
import p108F.C1174A;
import p108F.C1175B;

/* JADX INFO: renamed from: I.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2086X<T> implements InterfaceC2041A<T> {

    /* JADX INFO: renamed from: a */
    public final b<T> f6752a;

    /* JADX INFO: renamed from: I.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC0144C {
        public a() {
            throw null;
        }

        public a(Object obj) {
            C2045C c2045c = C2047D.f6662d;
            this.f471a = obj;
            this.f472b = c2045c;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(aVar.f471a, this.f471a) && C19981l.m26521c((InterfaceC2043B) aVar.f472b, (InterfaceC2043B) this.f472b);
        }

        public final int hashCode() {
            Object obj = this.f471a;
            return ((InterfaceC2043B) this.f472b).hashCode() + C2084W.m3470a(0, (obj != null ? obj.hashCode() : 0) * 31, 31);
        }
    }

    /* JADX INFO: renamed from: I.X$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends AbstractC2088Y<T, a<T>> {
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
        /* JADX INFO: renamed from: b */
        public final a m3473b(int i10, Object obj) {
            a aVar = new a(obj);
            this.f6756c.m2002i(i10, aVar);
            return aVar;
        }
    }

    public C2086X(b<T> bVar) {
        this.f6752a = bVar;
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
    @Override // p170I.InterfaceC2041A, p170I.InterfaceC2125l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final <V extends AbstractC2146s> C2151t1<V> mo3389a(InterfaceC2077S0<T, V> interfaceC2077S0) {
        int[] iArr;
        Object[] objArr;
        b<T> bVar = this.f6752a;
        AbstractC1216k abstractC1216k = bVar.f6756c;
        C1174A c1174a = new C1174A(abstractC1216k.f3653e + 2);
        C1175B c1175b = new C1175B(abstractC1216k.f3653e);
        int[] iArr2 = abstractC1216k.f3650b;
        Object[] objArr2 = abstractC1216k.f3651c;
        long[] jArr = abstractC1216k.f3649a;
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
                            c1174a.m1991e(i15);
                            c1175b.m2002i(i15, new C2148s1((AbstractC2146s) interfaceC2077S0.mo3465a().invoke(aVar.f471a), (InterfaceC2043B) aVar.f472b));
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
        if (!abstractC1216k.m2117a(0)) {
            c1174a.m1990d();
        }
        if (!abstractC1216k.m2117a(bVar.f6754a)) {
            c1174a.m1991e(bVar.f6754a);
        }
        int i16 = c1174a.f3647b;
        if (i16 != 0) {
            int[] iArr3 = c1174a.f3646a;
            C19981l.m26525g(iArr3, "<this>");
            Arrays.sort(iArr3, 0, i16);
        }
        return new C2151t1<>(c1174a, c1175b, bVar.f6754a, bVar.f6755b, C2047D.f6662d);
    }
}
