package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10075n;
import com.airbnb.epoxy.AbstractC10469w;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1455d;
import p128Fj.C1457f;
import p128Fj.C1470s;
import p128Fj.C1471t;
import p128Fj.InterfaceC1460i;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.airbnb.epoxy.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC10448q0<T extends AbstractC10469w<?>, V> implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10419e0<T, V> f38110a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC10421f0<T, V> f38111b;

    /* JADX INFO: renamed from: com.airbnb.epoxy.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC10469w<?> f38112a;

        /* JADX INFO: renamed from: b */
        public final int f38113b;

        /* JADX INFO: renamed from: c */
        public final Object f38114c;

        public a(AbstractC10469w model, Object obj, int i10) {
            C19981l.m26525g(model, "model");
            this.f38112a = model;
            this.f38113b = i10;
            this.f38114c = obj;
        }
    }

    /* JADX INFO: renamed from: com.airbnb.epoxy.q0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<View, InterfaceC1460i<? extends View>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewOnClickListenerC10448q0<T, V> f38115a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewOnClickListenerC10448q0<T, V> viewOnClickListenerC10448q0) {
            super(1);
            this.f38115a = viewOnClickListenerC10448q0;
        }

        @Override // p803oi.InterfaceC21233l
        public final InterfaceC1460i<? extends View> invoke(View view) {
            View it = view;
            C19981l.m26525g(it, "it");
            return C1471t.m2518J(C10075n.m14352L(new View[]{it}), it instanceof ViewGroup ? this.f38115a.m14965a(it) : C1455d.f4488a);
        }
    }

    public ViewOnClickListenerC10448q0(InterfaceC10419e0<T, V> interfaceC10419e0) {
        if (interfaceC10419e0 == null) {
            throw new IllegalArgumentException("Click listener cannot be null");
        }
        this.f38110a = interfaceC10419e0;
        this.f38111b = null;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1460i<View> m14965a(View view) {
        if (!(view instanceof ViewGroup)) {
            return C10075n.m14352L(new View[]{view});
        }
        ViewGroup viewGroup = (ViewGroup) view;
        C19981l.m26525g(viewGroup, "<this>");
        return C1471t.m2519K(new C1457f(new C10450r0(this, viewGroup), new b(this), C1470s.f4524a), view);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    /* JADX INFO: renamed from: b */
    public final a m14966b(View view) {
        C10392J c10392j;
        RecyclerView recyclerViewM14906a = C10402U.m14906a(view);
        C10392J c10392j2 = null;
        if (recyclerViewM14906a != null) {
            View viewM13447F = recyclerViewM14906a.m13447F(view);
            RecyclerView.AbstractC9399D abstractC9399DM13453N = viewM13447F == null ? null : recyclerViewM14906a.m13453N(viewM13447F);
            if (abstractC9399DM13453N != null && (abstractC9399DM13453N instanceof C10392J)) {
                c10392j = (C10392J) abstractC9399DM13453N;
            } else {
                c10392j = null;
            }
        } else {
            c10392j = null;
        }
        if (c10392j == null) {
            throw new IllegalStateException("Could not find RecyclerView holder for clicked view");
        }
        int iM13514c = c10392j.m13514c();
        if (iM13514c == -1) {
            return null;
        }
        Object objM14897u = c10392j.m14897u();
        C19981l.m26524f(objM14897u, "epoxyHolder.objectToBind()");
        if (objM14897u instanceof C10406Y) {
            for (C10392J c10392j3 : ((C10406Y) objM14897u).f38029b) {
                View view2 = c10392j3.f33718a;
                C19981l.m26524f(view2, "it.itemView");
                if (C1471t.m2523y(m14965a(view2), view)) {
                    c10392j2 = c10392j3;
                    break;
                }
            }
            C10392J c10392j4 = c10392j2;
            if (c10392j4 != null) {
                c10392j = c10392j4;
            }
        }
        c10392j.m14895s();
        AbstractC10469w abstractC10469w = c10392j.f37987u;
        C19981l.m26524f(abstractC10469w, "holderToUse.model");
        Object objM14897u2 = c10392j.m14897u();
        C19981l.m26524f(objM14897u2, "holderToUse.objectToBind()");
        return new a(abstractC10469w, objM14897u2, iM13514c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewOnClickListenerC10448q0)) {
            return false;
        }
        InterfaceC10419e0<T, V> interfaceC10419e0 = this.f38110a;
        if (interfaceC10419e0 == null ? ((ViewOnClickListenerC10448q0) obj).f38110a != null : !C19981l.m26521c(interfaceC10419e0, ((ViewOnClickListenerC10448q0) obj).f38110a)) {
            return false;
        }
        InterfaceC10421f0<T, V> interfaceC10421f0 = this.f38111b;
        if (interfaceC10421f0 != null) {
            return C19981l.m26521c(interfaceC10421f0, ((ViewOnClickListenerC10448q0) obj).f38111b);
        }
        return ((ViewOnClickListenerC10448q0) obj).f38111b == null;
    }

    public final int hashCode() {
        InterfaceC10419e0<T, V> interfaceC10419e0 = this.f38110a;
        int iHashCode = (interfaceC10419e0 != null ? interfaceC10419e0.hashCode() : 0) * 31;
        InterfaceC10421f0<T, V> interfaceC10421f0 = this.f38111b;
        return iHashCode + (interfaceC10421f0 != null ? interfaceC10421f0.hashCode() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Unit unit;
        C19981l.m26525g(view, "view");
        a aVarM14966b = m14966b(view);
        if (aVarM14966b == null) {
            return;
        }
        InterfaceC10419e0<T, V> interfaceC10419e0 = this.f38110a;
        if (interfaceC10419e0 != 0) {
            AbstractC10469w<?> abstractC10469w = aVarM14966b.f38112a;
            C19981l.m26523e(abstractC10469w, "null cannot be cast to non-null type T of com.airbnb.epoxy.WrappedEpoxyModelClickListener");
            interfaceC10419e0.mo222i(abstractC10469w, (V) aVarM14966b.f38114c, view, aVarM14966b.f38113b);
            unit = Unit.f64582a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Original click listener is null");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        C19981l.m26525g(view, "view");
        a aVarM14966b = m14966b(view);
        if (aVarM14966b == null) {
            return false;
        }
        InterfaceC10421f0<T, V> interfaceC10421f0 = this.f38111b;
        if (interfaceC10421f0 == 0) {
            throw new IllegalStateException("Original long click listener is null");
        }
        AbstractC10469w<?> abstractC10469w = aVarM14966b.f38112a;
        C19981l.m26523e(abstractC10469w, "null cannot be cast to non-null type T of com.airbnb.epoxy.WrappedEpoxyModelClickListener");
        return interfaceC10421f0.mo4253a(abstractC10469w, (V) aVarM14966b.f38114c, view, aVarM14966b.f38113b);
    }

    public ViewOnClickListenerC10448q0(InterfaceC10421f0<T, V> interfaceC10421f0) {
        this.f38111b = interfaceC10421f0;
        this.f38110a = null;
    }
}
