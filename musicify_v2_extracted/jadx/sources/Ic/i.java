package Ic;

import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p103ed.b f7594b = new p103ed.b();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        int i10 = 0;
        while (true) {
            p103ed.b bVar = this.f7594b;
            if (i10 >= bVar.f3590c) {
                return;
            }
            h hVar = (h) bVar.h(i10);
            V vL = this.f7594b.l(i10);
            h.b<T> bVar2 = hVar.f7591b;
            if (hVar.f7593d == null) {
                hVar.f7593d = hVar.f7592c.getBytes(f.f7587a);
            }
            bVar2.a(hVar.f7593d, vL, messageDigest);
            i10++;
        }
    }

    public final <T> T c(h<T> hVar) {
        p103ed.b bVar = this.f7594b;
        return bVar.containsKey(hVar) ? (T) bVar.get(hVar) : hVar.f7590a;
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f7594b.equals(((i) obj).f7594b);
        }
        return false;
    }

    @Override // Ic.f
    public final int hashCode() {
        return this.f7594b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f7594b + '}';
    }
}
