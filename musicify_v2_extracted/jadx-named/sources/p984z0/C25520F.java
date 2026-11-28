package p984z0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.modalbottomsheet.C15968d;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p016Ag.C0134b;
import p151H0.C1856l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25520F {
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
    /* JADX INFO: renamed from: a */
    public static final void m31681a(final C25545P0<?> c25545p0, final InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC25531I1 interfaceC25531I1;
        boolean z10;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-149765515);
        InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
        c25613qMo31819i.m31900A0(C13449BR.inviter_email_id, C25628v.f88105b);
        Object objMo31795A = c25613qMo31819i.mo31795A();
        if (C19981l.m26521c(objMo31795A, InterfaceC25604n.a.f87992a)) {
            interfaceC25531I1 = null;
        } else {
            C19981l.m26523e(objMo31795A, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            interfaceC25531I1 = (InterfaceC25531I1) objMo31795A;
        }
        AbstractC25543O0 abstractC25543O0 = c25545p0.f87815a;
        InterfaceC25531I1 interfaceC25531I1M31703c = abstractC25543O0.m31703c(c25545p0, interfaceC25531I1);
        boolean zEquals = interfaceC25531I1M31703c.equals(interfaceC25531I1);
        if (!zEquals) {
            c25613qMo31819i.mo31830t(interfaceC25531I1M31703c);
        }
        if (!c25613qMo31819i.f88052S) {
            C25597k1 c25597k1 = c25613qMo31819i.f88040G;
            Object objM31767b = c25597k1.m31767b(c25597k1.f87964g, c25597k1.f87959b);
            C19981l.m26523e(objM31767b, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC25533J0 interfaceC25533J0 = (InterfaceC25533J0) objM31767b;
            if (!(c25613qMo31819i.mo31820j() && zEquals) && (c25545p0.f87820f || !interfaceC25533J0M31912T.containsKey(abstractC25543O0))) {
                interfaceC25533J0M31912T = interfaceC25533J0M31912T.mo3075L0(abstractC25543O0, interfaceC25531I1M31703c);
            } else if ((zEquals && !c25613qMo31819i.f88077w) || !c25613qMo31819i.f88077w) {
                interfaceC25533J0M31912T = interfaceC25533J0;
            }
            if (c25613qMo31819i.f88079y || interfaceC25533J0 != interfaceC25533J0M31912T) {
                z10 = true;
            }
            if (z10 && !c25613qMo31819i.f88052S) {
                c25613qMo31819i.m31935q0(interfaceC25533J0M31912T);
            }
            boolean z11 = c25613qMo31819i.f88077w;
            C0134b c0134b = c25613qMo31819i.f88078x;
            c0134b.m312c(z11 ? 1 : 0);
            c25613qMo31819i.f88077w = z10;
            c25613qMo31819i.f88044K = interfaceC25533J0M31912T;
            c25613qMo31819i.m31940y0(C13449BR.isActionDisabled, 0, C25628v.f88106c, interfaceC25533J0M31912T);
            interfaceC21237p.invoke(c25613qMo31819i, Integer.valueOf((i10 >> 3) & 14));
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.f88077w = c0134b.m311b() != 0;
            c25613qMo31819i.f88044K = null;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: z0.E
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C25520F.m31681a(c25545p0, interfaceC21237p, (InterfaceC25604n) obj, iM16738m);
                        return Unit.f64582a;
                    }
                };
            }
        }
        if (c25545p0.f87820f || !interfaceC25533J0M31912T.containsKey(abstractC25543O0)) {
            interfaceC25533J0M31912T = interfaceC25533J0M31912T.mo3075L0(abstractC25543O0, interfaceC25531I1M31703c);
        }
        c25613qMo31819i.f88043J = true;
        z10 = false;
        if (z10) {
            c25613qMo31819i.m31935q0(interfaceC25533J0M31912T);
        }
        boolean z12 = c25613qMo31819i.f88077w;
        C0134b c0134b2 = c25613qMo31819i.f88078x;
        c0134b2.m312c(z12 ? 1 : 0);
        c25613qMo31819i.f88077w = z10;
        c25613qMo31819i.f88044K = interfaceC25533J0M31912T;
        c25613qMo31819i.m31940y0(C13449BR.isActionDisabled, 0, C25628v.f88106c, interfaceC25533J0M31912T);
        interfaceC21237p.invoke(c25613qMo31819i, Integer.valueOf((i10 >> 3) & 14));
        c25613qMo31819i.m31917Y(false);
        c25613qMo31819i.m31917Y(false);
        c25613qMo31819i.f88077w = c0134b2.m311b() != 0;
        c25613qMo31819i.f88044K = null;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: z0.E
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C25520F.m31681a(c25545p0, interfaceC21237p, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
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
    /* JADX INFO: renamed from: b */
    public static final void m31682b(C25545P0<?>[] c25545p0Arr, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC25533J0 interfaceC25533J0Mo1604f;
        boolean z10;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(415205898);
        InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
        c25613qMo31819i.m31900A0(C13449BR.inviter_email_id, C25628v.f88105b);
        boolean z11 = c25613qMo31819i.f88052S;
        C25638y0 c25638y0 = C25628v.f88107d;
        if (z11) {
            InterfaceC25533J0 interfaceC25533J0M31689b = C25526H.m31689b(c25545p0Arr, interfaceC25533J0M31912T, C1856l.f5995d);
            C1856l.a aVarMo3077r = interfaceC25533J0M31912T.mo3077r();
            aVarMo3077r.putAll(interfaceC25533J0M31689b);
            interfaceC25533J0Mo1604f = aVarMo3077r.mo1604f();
            c25613qMo31819i.m31900A0(C13449BR.isActivated, c25638y0);
            c25613qMo31819i.m31929k0();
            c25613qMo31819i.m31907H0(interfaceC25533J0Mo1604f);
            c25613qMo31819i.m31929k0();
            c25613qMo31819i.m31907H0(interfaceC25533J0M31689b);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.f88043J = true;
        } else {
            C25597k1 c25597k1 = c25613qMo31819i.f88040G;
            Object objM31773h = c25597k1.m31773h(c25597k1.f87964g, 0);
            C19981l.m26523e(objM31773h, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC25533J0 interfaceC25533J0 = (InterfaceC25533J0) objM31773h;
            C25597k1 c25597k2 = c25613qMo31819i.f88040G;
            Object objM31773h2 = c25597k2.m31773h(c25597k2.f87964g, 1);
            C19981l.m26523e(objM31773h2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC25533J0 interfaceC25533J1 = (InterfaceC25533J0) objM31773h2;
            InterfaceC25533J0 interfaceC25533J0M31689b2 = C25526H.m31689b(c25545p0Arr, interfaceC25533J0M31912T, interfaceC25533J1);
            if (!c25613qMo31819i.mo31820j() || c25613qMo31819i.f88079y || !interfaceC25533J1.equals(interfaceC25533J0M31689b2)) {
                C1856l.a aVarMo3077r2 = interfaceC25533J0M31912T.mo3077r();
                aVarMo3077r2.putAll(interfaceC25533J0M31689b2);
                interfaceC25533J0Mo1604f = aVarMo3077r2.mo1604f();
                c25613qMo31819i.m31900A0(C13449BR.isActivated, c25638y0);
                c25613qMo31819i.m31929k0();
                c25613qMo31819i.m31907H0(interfaceC25533J0Mo1604f);
                c25613qMo31819i.m31929k0();
                c25613qMo31819i.m31907H0(interfaceC25533J0M31689b2);
                c25613qMo31819i.m31917Y(false);
                if (c25613qMo31819i.f88079y || !C19981l.m26521c(interfaceC25533J0Mo1604f, interfaceC25533J0)) {
                    z10 = true;
                }
                if (z10 && !c25613qMo31819i.f88052S) {
                    c25613qMo31819i.m31935q0(interfaceC25533J0Mo1604f);
                }
                boolean z12 = c25613qMo31819i.f88077w;
                C0134b c0134b = c25613qMo31819i.f88078x;
                c0134b.m312c(z12 ? 1 : 0);
                c25613qMo31819i.f88077w = z10;
                c25613qMo31819i.f88044K = interfaceC25533J0Mo1604f;
                c25613qMo31819i.m31940y0(C13449BR.isActionDisabled, 0, C25628v.f88106c, interfaceC25533J0Mo1604f);
                interfaceC21237p.invoke(c25613qMo31819i, Integer.valueOf((i10 >> 3) & 14));
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.f88077w = c0134b.m311b() != 0;
                c25613qMo31819i.f88044K = null;
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new C15968d(c25545p0Arr, interfaceC21237p, i10, 2);
                }
            }
            c25613qMo31819i.f88066l = c25613qMo31819i.f88040G.m31784s() + c25613qMo31819i.f88066l;
            interfaceC25533J0Mo1604f = interfaceC25533J0;
        }
        z10 = false;
        if (z10) {
            c25613qMo31819i.m31935q0(interfaceC25533J0Mo1604f);
        }
        boolean z13 = c25613qMo31819i.f88077w;
        C0134b c0134b2 = c25613qMo31819i.f88078x;
        c0134b2.m312c(z13 ? 1 : 0);
        c25613qMo31819i.f88077w = z10;
        c25613qMo31819i.f88044K = interfaceC25533J0Mo1604f;
        c25613qMo31819i.m31940y0(C13449BR.isActionDisabled, 0, C25628v.f88106c, interfaceC25533J0Mo1604f);
        interfaceC21237p.invoke(c25613qMo31819i, Integer.valueOf((i10 >> 3) & 14));
        c25613qMo31819i.m31917Y(false);
        c25613qMo31819i.m31917Y(false);
        c25613qMo31819i.f88077w = c0134b2.m311b() != 0;
        c25613qMo31819i.f88044K = null;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15968d(c25545p0Arr, interfaceC21237p, i10, 2);
        }
    }
}
