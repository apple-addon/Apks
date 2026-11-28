package p183Ic;

import java.security.MessageDigest;
import p622ed.C18269b;

/* JADX INFO: renamed from: Ic.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2364i implements InterfaceC2361f {

    /* JADX INFO: renamed from: b */
    public final C18269b f7674b = new C18269b();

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
    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        int i10 = 0;
        while (true) {
            C18269b c18269b = this.f7674b;
            if (i10 >= c18269b.f3600c) {
                return;
            }
            C2363h c2363h = (C2363h) c18269b.m2095h(i10);
            V vM2099l = this.f7674b.m2099l(i10);
            C2363h.b<T> bVar = c2363h.f7671b;
            if (c2363h.f7673d == null) {
                c2363h.f7673d = c2363h.f7672c.getBytes(InterfaceC2361f.f7667a);
            }
            bVar.mo3732a(c2363h.f7673d, vM2099l, messageDigest);
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final <T> T m3733c(C2363h<T> c2363h) {
        C18269b c18269b = this.f7674b;
        return c18269b.containsKey(c2363h) ? (T) c18269b.get(c2363h) : c2363h.f7670a;
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (obj instanceof C2364i) {
            return this.f7674b.equals(((C2364i) obj).f7674b);
        }
        return false;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return this.f7674b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f7674b + '}';
    }
}
