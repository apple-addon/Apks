package com.airbnb.epoxy;

import android.view.View;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC10469w;

/* JADX INFO: renamed from: com.airbnb.epoxy.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10441p0<T extends AbstractC10469w<?>, V> implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10415d0<T, V> f38103a;

    public C10441p0(InterfaceC10415d0<T, V> interfaceC10415d0) {
        this.f38103a = interfaceC10415d0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10441p0) {
            return this.f38103a.equals(((C10441p0) obj).f38103a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f38103a.hashCode();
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
        int iM13514c;
        RecyclerView recyclerViewM14906a = C10402U.m14906a(compoundButton);
        C10392J c10392j = null;
        if (recyclerViewM14906a != null) {
            View viewM13447F = recyclerViewM14906a.m13447F(compoundButton);
            RecyclerView.AbstractC9399D abstractC9399DM13453N = viewM13447F == null ? null : recyclerViewM14906a.m13453N(viewM13447F);
            if (abstractC9399DM13453N != null && (abstractC9399DM13453N instanceof C10392J)) {
                c10392j = (C10392J) abstractC9399DM13453N;
            }
        }
        if (c10392j == null || (iM13514c = c10392j.m13514c()) == -1) {
            return;
        }
        c10392j.m14895s();
        this.f38103a.mo832d(c10392j.f37987u, (V) c10392j.m14897u(), compoundButton, z10, iM13514c);
    }
}
