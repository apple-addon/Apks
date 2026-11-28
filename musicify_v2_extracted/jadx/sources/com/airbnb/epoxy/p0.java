package com.airbnb.epoxy;

import android.view.View;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3245w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p0<T extends AbstractC3245w<?>, V> implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0<T, V> f37515a;

    public p0(d0<T, V> d0Var) {
        this.f37515a = d0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p0) {
            return this.f37515a.equals(((p0) obj).f37515a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f37515a.hashCode();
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
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        int iC;
        RecyclerView recyclerViewA = U.a(compoundButton);
        J j10 = null;
        if (recyclerViewA != null) {
            View viewF = recyclerViewA.F(compoundButton);
            RecyclerView.D dN = viewF == null ? null : recyclerViewA.N(viewF);
            if (dN != null && (dN instanceof J)) {
                j10 = (J) dN;
            }
        }
        if (j10 == null || (iC = j10.c()) == -1) {
            return;
        }
        j10.s();
        this.f37515a.d(j10.f37401u, (V) j10.u(), compoundButton, z10, iC);
    }
}
