package com.google.android.gms.internal.play_billing;

import J3.C1346k;
import J3.C1358q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 extends AbstractC4802p1 implements M1 {
    private static final A0 zzb;
    private InterfaceC4821u1 zzd = R1.f54024e;

    static {
        A0 a10 = new A0();
        zzb = a10;
        AbstractC4802p1.e(A0.class, a10);
    }

    public static C4840z0 t() {
        return (C4840z0) zzb.j();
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
    public static void u(A0 a10, ArrayList arrayList) {
        InterfaceC4821u1 interfaceC4821u1 = a10.zzd;
        if (!interfaceC4821u1.c()) {
            int size = interfaceC4821u1.size();
            a10.zzd = interfaceC4821u1.p(size + size);
        }
        List list = a10.zzd;
        int size2 = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size2);
        } else if (list instanceof R1) {
            R1 r10 = (R1) list;
            int i10 = ((R1) list).f54026c + size2;
            int length = r10.f54025b.length;
            if (i10 > length) {
                if (length != 0) {
                    while (length < i10) {
                        length = C1346k.a(length, 3, 2, 1, 10);
                    }
                    r10.f54025b = Arrays.copyOf(r10.f54025b, length);
                } else {
                    r10.f54025b = new Object[Math.max(i10, 10)];
                }
            }
        }
        int size3 = list.size();
        int size4 = arrayList.size();
        for (int i11 = 0; i11 < size4; i11++) {
            Object obj = arrayList.get(i11);
            if (obj == null) {
                String strD = C1358q.d(list.size() - size3, "Element at index ", " is null.");
                int size5 = list.size();
                while (true) {
                    size5--;
                    if (size5 < size3) {
                        throw new NullPointerException(strD);
                    }
                    list.remove(size5);
                }
            } else {
                list.add(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4802p1
    public final Object i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new S1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C4836y0.class});
        }
        if (i11 == 3) {
            return new A0();
        }
        if (i11 == 4) {
            return new C4840z0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
