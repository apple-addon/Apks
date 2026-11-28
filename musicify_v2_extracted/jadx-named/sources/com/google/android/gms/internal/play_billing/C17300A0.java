package com.google.android.gms.internal.play_billing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p195J3.C2507k;
import p195J3.C2519q;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17300A0 extends AbstractC17479p1 implements InterfaceC17349M1 {
    private static final C17300A0 zzb;
    private InterfaceC17502u1 zzd = C17368R1.f55469e;

    static {
        C17300A0 c17300a0 = new C17300A0();
        zzb = c17300a0;
        AbstractC17479p1.m22127e(C17300A0.class, c17300a0);
    }

    /* JADX INFO: renamed from: t */
    public static C17521z0 m21771t() {
        return (C17521z0) zzb.m22135j();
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
    /* JADX INFO: renamed from: u */
    public static void m21772u(C17300A0 c17300a0, ArrayList arrayList) {
        InterfaceC17502u1 interfaceC17502u1 = c17300a0.zzd;
        if (!interfaceC17502u1.mo21846c()) {
            int size = interfaceC17502u1.size();
            c17300a0.zzd = interfaceC17502u1.mo21819p(size + size);
        }
        List list = c17300a0.zzd;
        int size2 = arrayList.size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size2);
        } else if (list instanceof C17368R1) {
            C17368R1 c17368r1 = (C17368R1) list;
            int i10 = ((C17368R1) list).f55471c + size2;
            int length = c17368r1.f55470b.length;
            if (i10 > length) {
                if (length != 0) {
                    while (length < i10) {
                        length = C2507k.m4006a(length, 3, 2, 1, 10);
                    }
                    c17368r1.f55470b = Arrays.copyOf(c17368r1.f55470b, length);
                } else {
                    c17368r1.f55470b = new Object[Math.max(i10, 10)];
                }
            }
        }
        int size3 = list.size();
        int size4 = arrayList.size();
        for (int i11 = 0; i11 < size4; i11++) {
            Object obj = arrayList.get(i11);
            if (obj == null) {
                String strM4021d = C2519q.m4021d(list.size() - size3, "Element at index ", " is null.");
                int size5 = list.size();
                while (true) {
                    size5--;
                    if (size5 < size3) {
                        throw new NullPointerException(strM4021d);
                    }
                    list.remove(size5);
                }
            } else {
                list.add(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17479p1
    /* JADX INFO: renamed from: i */
    public final Object mo21773i(int i10) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new C17372S1(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C17517y0.class});
        }
        if (i11 == 3) {
            return new C17300A0();
        }
        if (i11 == 4) {
            return new C17521z0(zzb);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }
}
