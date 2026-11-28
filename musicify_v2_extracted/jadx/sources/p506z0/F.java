package p506z0;

import Ag.b;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.modalbottomsheet.d;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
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
    public static final void a(final P0<?> p8, final p<? super InterfaceC6988n, ? super Integer, Unit> pVar, InterfaceC6988n interfaceC6988n, final int i10) {
        I1 i11;
        boolean z10;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(-149765515);
        J0 j0T = c6994qI.T();
        c6994qI.A0(BR.inviter_email_id, C7003v.f86190b);
        Object objA = c6994qI.A();
        if (l.c(objA, InterfaceC6988n.a.f86081a)) {
            i11 = null;
        } else {
            l.e(objA, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            i11 = (I1) objA;
        }
        O0 o10 = p8.f85909a;
        I1 i1C = o10.c(p8, i11);
        boolean zEquals = i1C.equals(i11);
        if (!zEquals) {
            c6994qI.t(i1C);
        }
        if (!c6994qI.f86139S) {
            k1 k1Var = c6994qI.f86127G;
            Object objB = k1Var.b(k1Var.f86055g, k1Var.f86050b);
            l.e(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            J0 j10 = (J0) objB;
            if (!(c6994qI.j() && zEquals) && (p8.f85914f || !j0T.containsKey(o10))) {
                j0T = j0T.L0(o10, i1C);
            } else if ((zEquals && !c6994qI.w) || !c6994qI.w) {
                j0T = j10;
            }
            if (c6994qI.f86164y || j10 != j0T) {
                z10 = true;
            }
            if (z10 && !c6994qI.f86139S) {
                c6994qI.q0(j0T);
            }
            boolean z11 = c6994qI.w;
            b bVar = c6994qI.f86163x;
            bVar.c(z11 ? 1 : 0);
            c6994qI.w = z10;
            c6994qI.f86131K = j0T;
            c6994qI.y0(BR.isActionDisabled, 0, C7003v.f86191c, j0T);
            pVar.invoke(c6994qI, Integer.valueOf((i10 >> 3) & 14));
            c6994qI.Y(false);
            c6994qI.Y(false);
            c6994qI.w = bVar.b() != 0;
            c6994qI.f86131K = null;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: z0.E
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        int iM = o.m(i10 | 1);
                        F.a(p8, pVar, (InterfaceC6988n) obj, iM);
                        return Unit.f62964a;
                    }
                };
            }
        }
        if (p8.f85914f || !j0T.containsKey(o10)) {
            j0T = j0T.L0(o10, i1C);
        }
        c6994qI.f86130J = true;
        z10 = false;
        if (z10) {
            c6994qI.q0(j0T);
        }
        boolean z12 = c6994qI.w;
        b bVar2 = c6994qI.f86163x;
        bVar2.c(z12 ? 1 : 0);
        c6994qI.w = z10;
        c6994qI.f86131K = j0T;
        c6994qI.y0(BR.isActionDisabled, 0, C7003v.f86191c, j0T);
        pVar.invoke(c6994qI, Integer.valueOf((i10 >> 3) & 14));
        c6994qI.Y(false);
        c6994qI.Y(false);
        c6994qI.w = bVar2.b() != 0;
        c6994qI.f86131K = null;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: z0.E
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM = o.m(i10 | 1);
                    F.a(p8, pVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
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
    public static final void b(P0<?>[] p0Arr, p<? super InterfaceC6988n, ? super Integer, Unit> pVar, InterfaceC6988n interfaceC6988n, int i10) {
        J0 j0F;
        boolean z10;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(415205898);
        J0 j0T = c6994qI.T();
        c6994qI.A0(BR.inviter_email_id, C7003v.f86190b);
        boolean z11 = c6994qI.f86139S;
        C7010y0 c7010y0 = C7003v.f86192d;
        if (z11) {
            J0 j0B = H.b(p0Arr, j0T, H0.l.f5949d);
            H0.l.a aVarR = j0T.r();
            aVarR.putAll(j0B);
            j0F = aVarR.f();
            c6994qI.A0(BR.isActivated, c7010y0);
            c6994qI.k0();
            c6994qI.H0(j0F);
            c6994qI.k0();
            c6994qI.H0(j0B);
            c6994qI.Y(false);
            c6994qI.f86130J = true;
        } else {
            k1 k1Var = c6994qI.f86127G;
            Object objH = k1Var.h(k1Var.f86055g, 0);
            l.e(objH, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            J0 j10 = (J0) objH;
            k1 k1Var2 = c6994qI.f86127G;
            Object objH2 = k1Var2.h(k1Var2.f86055g, 1);
            l.e(objH2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            J0 j11 = (J0) objH2;
            J0 j0B2 = H.b(p0Arr, j0T, j11);
            if (!c6994qI.j() || c6994qI.f86164y || !j11.equals(j0B2)) {
                H0.l.a aVarR2 = j0T.r();
                aVarR2.putAll(j0B2);
                j0F = aVarR2.f();
                c6994qI.A0(BR.isActivated, c7010y0);
                c6994qI.k0();
                c6994qI.H0(j0F);
                c6994qI.k0();
                c6994qI.H0(j0B2);
                c6994qI.Y(false);
                if (c6994qI.f86164y || !l.c(j0F, j10)) {
                    z10 = true;
                }
                if (z10 && !c6994qI.f86139S) {
                    c6994qI.q0(j0F);
                }
                boolean z12 = c6994qI.w;
                b bVar = c6994qI.f86163x;
                bVar.c(z12 ? 1 : 0);
                c6994qI.w = z10;
                c6994qI.f86131K = j0F;
                c6994qI.y0(BR.isActionDisabled, 0, C7003v.f86191c, j0F);
                pVar.invoke(c6994qI, Integer.valueOf((i10 >> 3) & 14));
                c6994qI.Y(false);
                c6994qI.Y(false);
                c6994qI.w = bVar.b() != 0;
                c6994qI.f86131K = null;
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new d(p0Arr, pVar, i10, 2);
                }
            }
            c6994qI.l = c6994qI.f86127G.s() + c6994qI.l;
            j0F = j10;
        }
        z10 = false;
        if (z10) {
            c6994qI.q0(j0F);
        }
        boolean z13 = c6994qI.w;
        b bVar2 = c6994qI.f86163x;
        bVar2.c(z13 ? 1 : 0);
        c6994qI.w = z10;
        c6994qI.f86131K = j0F;
        c6994qI.y0(BR.isActionDisabled, 0, C7003v.f86191c, j0F);
        pVar.invoke(c6994qI, Integer.valueOf((i10 >> 3) & 14));
        c6994qI.Y(false);
        c6994qI.Y(false);
        c6994qI.w = bVar2.b() != 0;
        c6994qI.f86131K = null;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new d(p0Arr, pVar, i10, 2);
        }
    }
}
