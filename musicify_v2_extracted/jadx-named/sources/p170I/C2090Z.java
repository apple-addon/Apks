package p170I;

import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p108F.AbstractC1216k;
import p108F.C1174A;
import p108F.C1175B;

/* JADX INFO: renamed from: I.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2090Z<T> implements InterfaceC2041A<T> {

    /* JADX INFO: renamed from: a */
    public final a<T> f6758a;

    /* JADX INFO: renamed from: I.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC2088Y<T, C2086X.a<T>> {
    }

    public C2090Z(a<T> aVar) {
        this.f6758a = aVar;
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
    @Override // p170I.InterfaceC2125l
    /* JADX INFO: renamed from: a */
    public final <V extends AbstractC2146s> InterfaceC2133n1<V> mo3389a(InterfaceC2077S0<T, V> interfaceC2077S0) {
        int[] iArr;
        Object[] objArr;
        a<T> aVar = this.f6758a;
        AbstractC1216k abstractC1216k = aVar.f6756c;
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
                            C2086X.a aVar2 = (C2086X.a) objArr2[i14];
                            c1174a.m1991e(i15);
                            c1175b.m2002i(i15, new Pair(interfaceC2077S0.mo3465a().invoke(aVar2.f471a), (InterfaceC2043B) aVar2.f472b));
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
        if (!abstractC1216k.m2117a(aVar.f6754a)) {
            c1174a.m1991e(aVar.f6754a);
        }
        int i16 = c1174a.f3647b;
        if (i16 != 0) {
            int[] iArr3 = c1174a.f3646a;
            C19981l.m26525g(iArr3, "<this>");
            Arrays.sort(iArr3, 0, i16);
        }
        return new C2154u1(c1174a, c1175b, aVar.f6754a, aVar.f6755b);
    }
}
