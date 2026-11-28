package p661h;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1452a;
import p128Fj.C1467p;
import p681i.AbstractC19021a;
import p725k2.C19644d;
import p843r2.C22901b;

/* JADX INFO: renamed from: h.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18836e {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f60511a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f60512b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f60513c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final ArrayList f60514d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final transient LinkedHashMap f60515e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f60516f = new LinkedHashMap();

    /* JADX INFO: renamed from: g */
    public final Bundle f60517g = new Bundle();

    /* JADX INFO: renamed from: h.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<O> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18833b<O> f60518a;

        /* JADX INFO: renamed from: b */
        public final AbstractC19021a<?, O> f60519b;

        public a(AbstractC19021a contract, InterfaceC18833b callback) {
            C19981l.m26525g(callback, "callback");
            C19981l.m26525g(contract, "contract");
            this.f60518a = callback;
            this.f60519b = contract;
        }
    }

    /* JADX INFO: renamed from: h.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final AbstractC9187u f60520a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f60521b = new ArrayList();

        public b(AbstractC9187u abstractC9187u) {
            this.f60520a = abstractC9187u;
        }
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
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v2 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    /* JADX INFO: renamed from: a */
    public final boolean m25081a(int r4, int r5, android.content.Intent r6) {
        /*
            r3 = this;
            java.util.LinkedHashMap r0 = r3.f60511a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r0.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L10
            r3 = 0
            return r3
        L10:
            java.util.LinkedHashMap r0 = r3.f60515e
            java.lang.Object r0 = r0.get(r4)
            h.e$a r0 = (p661h.AbstractC18836e.a) r0
            if (r0 == 0) goto L1d
            h.b<O> r1 = r0.f60518a
            goto L1e
        L1d:
            r1 = 0
        L1e:
            if (r1 == 0) goto L37
            java.util.ArrayList r1 = r3.f60514d
            boolean r2 = r1.contains(r4)
            if (r2 == 0) goto L37
            h.b<O> r3 = r0.f60518a
            i.a<?, O> r0 = r0.f60519b
            java.lang.Object r5 = r0.mo12221c(r5, r6)
            r3.mo1509c(r5)
            r1.remove(r4)
            goto L46
        L37:
            java.util.LinkedHashMap r0 = r3.f60516f
            r0.remove(r4)
            h.a r0 = new h.a
            r0.<init>(r5, r6)
            android.os.Bundle r3 = r3.f60517g
            r3.putParcelable(r4, r0)
        L46:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p661h.AbstractC18836e.m25081a(int, int, android.content.Intent):boolean");
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo24218b(int i10, AbstractC19021a abstractC19021a, Object obj, C19644d.a aVar);

    /* JADX INFO: renamed from: c */
    public final C18838g m25082c(final String key, InterfaceC9131C interfaceC9131C, final AbstractC19021a contract, final InterfaceC18833b callback) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(contract, "contract");
        C19981l.m26525g(callback, "callback");
        AbstractC9187u lifecycle = interfaceC9131C.getLifecycle();
        if (lifecycle.mo12770b().m12827a(AbstractC9187u.b.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + interfaceC9131C + " is attempting to register while current state is " + lifecycle.mo12770b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        m25084e(key);
        LinkedHashMap linkedHashMap = this.f60513c;
        b bVar = (b) linkedHashMap.get(key);
        if (bVar == null) {
            bVar = new b(lifecycle);
        }
        InterfaceC9129A interfaceC9129A = new InterfaceC9129A() { // from class: h.d
            @Override // androidx.lifecycle.InterfaceC9129A
            /* JADX INFO: renamed from: i */
            public final void mo205i(InterfaceC9131C interfaceC9131C2, AbstractC9187u.a aVar) {
                AbstractC9187u.a aVar2 = AbstractC9187u.a.ON_START;
                AbstractC18836e abstractC18836e = this.f60507a;
                String str = key;
                if (aVar2 != aVar) {
                    if (AbstractC9187u.a.ON_STOP == aVar) {
                        abstractC18836e.f60515e.remove(str);
                        return;
                    } else {
                        if (AbstractC9187u.a.ON_DESTROY == aVar) {
                            abstractC18836e.m25085f(str);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = abstractC18836e.f60515e;
                InterfaceC18833b interfaceC18833b = callback;
                AbstractC19021a abstractC19021a = contract;
                linkedHashMap2.put(str, new AbstractC18836e.a(abstractC19021a, interfaceC18833b));
                LinkedHashMap linkedHashMap3 = abstractC18836e.f60516f;
                if (linkedHashMap3.containsKey(str)) {
                    Object obj = linkedHashMap3.get(str);
                    linkedHashMap3.remove(str);
                    interfaceC18833b.mo1509c(obj);
                }
                Bundle bundle = abstractC18836e.f60517g;
                C18832a c18832a = (C18832a) C22901b.m29227a(bundle, str, C18832a.class);
                if (c18832a != null) {
                    bundle.remove(str);
                    interfaceC18833b.mo1509c(abstractC19021a.mo12221c(c18832a.f60505a, c18832a.f60506b));
                }
            }
        };
        bVar.f60520a.mo12769a(interfaceC9129A);
        bVar.f60521b.add(interfaceC9129A);
        linkedHashMap.put(key, bVar);
        return new C18838g(this, key, contract);
    }

    /* JADX INFO: renamed from: d */
    public final C18839h m25083d(String key, AbstractC19021a abstractC19021a, InterfaceC18833b interfaceC18833b) {
        C19981l.m26525g(key, "key");
        m25084e(key);
        this.f60515e.put(key, new a(abstractC19021a, interfaceC18833b));
        LinkedHashMap linkedHashMap = this.f60516f;
        if (linkedHashMap.containsKey(key)) {
            Object obj = linkedHashMap.get(key);
            linkedHashMap.remove(key);
            interfaceC18833b.mo1509c(obj);
        }
        Bundle bundle = this.f60517g;
        C18832a c18832a = (C18832a) C22901b.m29227a(bundle, key, C18832a.class);
        if (c18832a != null) {
            bundle.remove(key);
            interfaceC18833b.mo1509c(abstractC19021a.mo12221c(c18832a.f60505a, c18832a.f60506b));
        }
        return new C18839h(this, key, abstractC19021a);
    }

    /* JADX INFO: renamed from: e */
    public final void m25084e(String str) {
        LinkedHashMap linkedHashMap = this.f60512b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : (C1452a) C1467p.m2507w(C18837f.f60522a)) {
            int iIntValue = number.intValue();
            LinkedHashMap linkedHashMap2 = this.f60511a;
            if (!linkedHashMap2.containsKey(Integer.valueOf(iIntValue))) {
                int iIntValue2 = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue2), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue2));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: renamed from: f */
    public final void m25085f(String key) {
        Integer num;
        C19981l.m26525g(key, "key");
        if (!this.f60514d.contains(key) && (num = (Integer) this.f60512b.remove(key)) != null) {
            this.f60511a.remove(num);
        }
        this.f60515e.remove(key);
        LinkedHashMap linkedHashMap = this.f60516f;
        if (linkedHashMap.containsKey(key)) {
            Objects.toString(linkedHashMap.get(key));
            linkedHashMap.remove(key);
        }
        Bundle bundle = this.f60517g;
        if (bundle.containsKey(key)) {
            Objects.toString((C18832a) C22901b.m29227a(bundle, key, C18832a.class));
            bundle.remove(key);
        }
        LinkedHashMap linkedHashMap2 = this.f60513c;
        b bVar = (b) linkedHashMap2.get(key);
        if (bVar != null) {
            ArrayList arrayList = bVar.f60521b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                bVar.f60520a.mo12772d((InterfaceC9129A) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(key);
        }
    }
}
