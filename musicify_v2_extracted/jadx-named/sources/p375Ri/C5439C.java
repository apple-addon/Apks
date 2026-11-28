package p375Ri;

import bi.C10084w;
import bi.C10085x;
import bi.C10087z;
import dj.C18167f;
import dj.C18169h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p037Bf.C0382d;
import p085Dj.C0905b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p354Qi.C4819i;
import p435Ui.EnumC6839B;
import p435Ui.InterfaceC6846g;
import p435Ui.InterfaceC6859t;
import p583cj.C10371e;
import p782nj.C20889d;
import p782nj.C20896k;
import p803oi.InterfaceC21233l;
import tj.C23360c;
import tj.InterfaceC23365h;
import tj.InterfaceC23367j;

/* JADX INFO: renamed from: Ri.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5439C extends AbstractC5456U {

    /* JADX INFO: renamed from: n */
    public final InterfaceC6859t f18549n;

    /* JADX INFO: renamed from: o */
    public final C5483z f18550o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC23367j<Set<String>> f18551p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC23365h<a, InterfaceC1138e> f18552q;

    /* JADX INFO: renamed from: Ri.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C18167f f18553a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC6846g f18554b;

        public a(C18167f name, InterfaceC6846g interfaceC6846g) {
            C19981l.m26525g(name, "name");
            this.f18553a = name;
            this.f18554b = interfaceC6846g;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return C19981l.m26521c(this.f18553a, ((a) obj).f18553a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f18553a.hashCode();
        }
    }

    /* JADX INFO: renamed from: Ri.C$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: Ri.C$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public final InterfaceC1138e f18555a;

            public a(InterfaceC1138e interfaceC1138e) {
                this.f18555a = interfaceC1138e;
            }
        }

        /* JADX INFO: renamed from: Ri.C$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26016b extends b {

            /* JADX INFO: renamed from: a */
            public static final C26016b f18556a = new C26016b();
        }

        /* JADX INFO: renamed from: Ri.C$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends b {

            /* JADX INFO: renamed from: a */
            public static final c f18557a = new c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5439C(C4819i c4819i, InterfaceC6859t interfaceC6859t, C5483z ownerDescriptor) {
        super(c4819i, null);
        C19981l.m26525g(ownerDescriptor, "ownerDescriptor");
        this.f18549n = interfaceC6859t;
        this.f18550o = ownerDescriptor;
        C23360c c23360c = c4819i.f16106a.f16071a;
        C5437A c5437a = new C5437A(c4819i, this);
        c23360c.getClass();
        this.f18551p = new C23360c.f(c23360c, c5437a);
        this.f18552q = c23360c.m29659f(new C5438B(this, 0, c4819i));
    }

    @Override // p375Ri.AbstractC5448L, p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public final Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return C10085x.f36819a;
    }

    @Override // p375Ri.AbstractC5448L, p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: d */
    public final Collection<InterfaceC1150k> mo3318d(C20889d kindFilter, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(kindFilter, "kindFilter");
        if (!kindFilter.m27460a(C20889d.f67769l | C20889d.f67762e)) {
            return C10085x.f36819a;
        }
        Collection<InterfaceC1150k> collectionInvoke = this.f18576d.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionInvoke) {
            InterfaceC1150k interfaceC1150k = (InterfaceC1150k) obj;
            if (interfaceC1150k instanceof InterfaceC1138e) {
                C18167f name = ((InterfaceC1138e) interfaceC1150k).getName();
                C19981l.m26524f(name, "getName(...)");
                if (interfaceC21233l.invoke(name).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public final InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return m8072v(name, null);
    }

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
    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: h */
    public final Set mo8066h(C20889d kindFilter, C20896k c20896k) {
        C19981l.m26525g(kindFilter, "kindFilter");
        if (!kindFilter.m27460a(C20889d.f67762e)) {
            return C10087z.f36821a;
        }
        Set<String> setInvoke = this.f18551p.invoke();
        InterfaceC21233l interfaceC21233l = c20896k;
        if (setInvoke != null) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = setInvoke.iterator();
            while (it.hasNext()) {
                hashSet.add(C18167f.m24182o((String) it.next()));
            }
            return hashSet;
        }
        if (c20896k == null) {
            interfaceC21233l = C0905b.f2979a;
        }
        this.f18549n.mo5228B(interfaceC21233l);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C10084w c10084w = C10084w.f36818a;
        while (c10084w.hasNext()) {
            InterfaceC6846g interfaceC6846g = (InterfaceC6846g) c10084w.next();
            interfaceC6846g.getClass();
            C18167f name = EnumC6839B.SOURCE == null ? null : interfaceC6846g.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: i */
    public final Set mo8067i(C20889d kindFilter, C20896k c20896k) {
        C19981l.m26525g(kindFilter, "kindFilter");
        return C10087z.f36821a;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: k */
    public final InterfaceC5460c mo8068k() {
        return InterfaceC5460c.a.f18612a;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: m */
    public final void mo8069m(LinkedHashSet linkedHashSet, C18167f name) {
        C19981l.m26525g(name, "name");
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: o */
    public final Set mo8070o(C20889d kindFilter) {
        C19981l.m26525g(kindFilter, "kindFilter");
        return C10087z.f36821a;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: q */
    public final InterfaceC1150k mo8071q() {
        return this.f18550o;
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC1138e m8072v(C18167f name, InterfaceC6846g interfaceC6846g) {
        C18167f c18167f = C18169h.f58418a;
        C19981l.m26525g(name, "name");
        String strM24185e = name.m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        if (strM24185e.length() <= 0 || name.f58415b) {
            return null;
        }
        Set<String> setInvoke = this.f18551p.invoke();
        if (interfaceC6846g == null && setInvoke != null && !setInvoke.contains(name.m24185e())) {
            return null;
        }
        return this.f18552q.invoke(new a(name, interfaceC6846g));
    }

    /* JADX INFO: renamed from: w */
    public final C10371e m8073w() {
        return C0382d.m653d(this.f18574b.f16106a.f16074d.m9948c().f76157c);
    }
}
