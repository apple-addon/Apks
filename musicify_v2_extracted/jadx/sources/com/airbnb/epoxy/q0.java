package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3245w;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q0<T extends AbstractC3245w<?>, V> implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0<T, V> f37522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0<T, V> f37523b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC3245w<?> f37524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f37525b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f37526c;

        public a(AbstractC3245w model, Object obj, int i10) {
            kotlin.jvm.internal.l.g(model, "model");
            this.f37524a = model;
            this.f37525b = i10;
            this.f37526c = obj;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<View, Fj.i<? extends View>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q0<T, V> f37527a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(q0<T, V> q0Var) {
            super(1);
            this.f37527a = q0Var;
        }

        @Override // p308oi.l
        public final Fj.i<? extends View> invoke(View view) {
            View it = view;
            kotlin.jvm.internal.l.g(it, "it");
            return Fj.t.J(p042bi.n.L(new View[]{it}), it instanceof ViewGroup ? this.f37527a.a(it) : Fj.d.f4468a);
        }
    }

    public q0(e0<T, V> e0Var) {
        if (e0Var == null) {
            throw new IllegalArgumentException("Click listener cannot be null");
        }
        this.f37522a = e0Var;
        this.f37523b = null;
    }

    public final Fj.i<View> a(View view) {
        if (!(view instanceof ViewGroup)) {
            return p042bi.n.L(new View[]{view});
        }
        ViewGroup viewGroup = (ViewGroup) view;
        kotlin.jvm.internal.l.g(viewGroup, "<this>");
        return Fj.t.K(new Fj.f(new r0(this, viewGroup), new b(this), Fj.s.f4504a), view);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001b  */
    public final a b(View view) {
        J j10;
        RecyclerView recyclerViewA = U.a(view);
        J j11 = null;
        if (recyclerViewA != null) {
            View viewF = recyclerViewA.F(view);
            RecyclerView.D dN = viewF == null ? null : recyclerViewA.N(viewF);
            if (dN != null && (dN instanceof J)) {
                j10 = (J) dN;
            } else {
                j10 = null;
            }
        } else {
            j10 = null;
        }
        if (j10 == null) {
            throw new IllegalStateException("Could not find RecyclerView holder for clicked view");
        }
        int iC = j10.c();
        if (iC == -1) {
            return null;
        }
        Object objU = j10.u();
        kotlin.jvm.internal.l.f(objU, "epoxyHolder.objectToBind()");
        if (objU instanceof Y) {
            for (J j12 : ((Y) objU).f37441b) {
                View view2 = j12.f33215a;
                kotlin.jvm.internal.l.f(view2, "it.itemView");
                if (Fj.t.y(a(view2), view)) {
                    j11 = j12;
                    break;
                }
            }
            J j13 = j11;
            if (j13 != null) {
                j10 = j13;
            }
        }
        j10.s();
        AbstractC3245w abstractC3245w = j10.f37401u;
        kotlin.jvm.internal.l.f(abstractC3245w, "holderToUse.model");
        Object objU2 = j10.u();
        kotlin.jvm.internal.l.f(objU2, "holderToUse.objectToBind()");
        return new a(abstractC3245w, objU2, iC);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        e0<T, V> e0Var = this.f37522a;
        if (e0Var == null ? ((q0) obj).f37522a != null : !kotlin.jvm.internal.l.c(e0Var, ((q0) obj).f37522a)) {
            return false;
        }
        f0<T, V> f0Var = this.f37523b;
        if (f0Var != null) {
            return kotlin.jvm.internal.l.c(f0Var, ((q0) obj).f37523b);
        }
        return ((q0) obj).f37523b == null;
    }

    public final int hashCode() {
        e0<T, V> e0Var = this.f37522a;
        int iHashCode = (e0Var != null ? e0Var.hashCode() : 0) * 31;
        f0<T, V> f0Var = this.f37523b;
        return iHashCode + (f0Var != null ? f0Var.hashCode() : 0);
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
        kotlin.jvm.internal.l.g(view, "view");
        a aVarB = b(view);
        if (aVarB == null) {
            return;
        }
        e0<T, V> e0Var = this.f37522a;
        if (e0Var != 0) {
            AbstractC3245w<?> abstractC3245w = aVarB.f37524a;
            kotlin.jvm.internal.l.e(abstractC3245w, "null cannot be cast to non-null type T of com.airbnb.epoxy.WrappedEpoxyModelClickListener");
            e0Var.i(abstractC3245w, (V) aVarB.f37526c, view, aVarB.f37525b);
            unit = Unit.f62964a;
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
        kotlin.jvm.internal.l.g(view, "view");
        a aVarB = b(view);
        if (aVarB == null) {
            return false;
        }
        f0<T, V> f0Var = this.f37523b;
        if (f0Var == 0) {
            throw new IllegalStateException("Original long click listener is null");
        }
        AbstractC3245w<?> abstractC3245w = aVarB.f37524a;
        kotlin.jvm.internal.l.e(abstractC3245w, "null cannot be cast to non-null type T of com.airbnb.epoxy.WrappedEpoxyModelClickListener");
        return f0Var.a(abstractC3245w, (V) aVarB.f37526c, view, aVarB.f37525b);
    }

    public q0(f0<T, V> f0Var) {
        this.f37523b = f0Var;
        this.f37522a = null;
    }
}
