package p152h;

import Fj.p;
import android.os.Bundle;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p171i.a;
import p215k2.d;
import p352r2.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f58951a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f58952b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f58953c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f58954d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient LinkedHashMap f58955e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f58956f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f58957g = new Bundle();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p152h.b<O> f58958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p171i.a<?, O> f58959b;

        public a(p171i.a contract, p152h.b callback) {
            l.g(callback, "callback");
            l.g(contract, "contract");
            this.f58958a = callback;
            this.f58959b = contract;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2922u f58960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f58961b = new ArrayList();

        public b(AbstractC2922u abstractC2922u) {
            this.f58960a = abstractC2922u;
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
    public final boolean a(int r4, int r5, android.content.Intent r6) {
        /*
            r3 = this;
            java.util.LinkedHashMap r0 = r3.f58951a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r0.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L10
            r3 = 0
            return r3
        L10:
            java.util.LinkedHashMap r0 = r3.f58955e
            java.lang.Object r0 = r0.get(r4)
            h.e$a r0 = (h.e.a) r0
            if (r0 == 0) goto L1d
            h.b<O> r1 = r0.f58958a
            goto L1e
        L1d:
            r1 = 0
        L1e:
            if (r1 == 0) goto L37
            java.util.ArrayList r1 = r3.f58954d
            boolean r2 = r1.contains(r4)
            if (r2 == 0) goto L37
            h.b<O> r3 = r0.f58958a
            i.a<?, O> r0 = r0.f58959b
            java.lang.Object r5 = r0.c(r5, r6)
            r3.c(r5)
            r1.remove(r4)
            goto L46
        L37:
            java.util.LinkedHashMap r0 = r3.f58956f
            r0.remove(r4)
            h.a r0 = new h.a
            r0.<init>(r5, r6)
            android.os.Bundle r3 = r3.f58957g
            r3.putParcelable(r4, r0)
        L46:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p152h.e.a(int, int, android.content.Intent):boolean");
    }

    public abstract void b(int i10, p171i.a aVar, Object obj, d.a aVar2);

    public final g c(final String key, C c10, final p171i.a contract, final p152h.b callback) {
        l.g(key, "key");
        l.g(contract, "contract");
        l.g(callback, "callback");
        AbstractC2922u lifecycle = c10.getLifecycle();
        if (lifecycle.b().a(AbstractC2922u.b.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + c10 + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        e(key);
        LinkedHashMap linkedHashMap = this.f58953c;
        b bVar = (b) linkedHashMap.get(key);
        if (bVar == null) {
            bVar = new b(lifecycle);
        }
        A a10 = new A() { // from class: h.d
            @Override // androidx.lifecycle.A
            public final void i(C c11, AbstractC2922u.a aVar) {
                AbstractC2922u.a aVar2 = AbstractC2922u.a.ON_START;
                e eVar = this.f58947a;
                String str = key;
                if (aVar2 != aVar) {
                    if (AbstractC2922u.a.ON_STOP == aVar) {
                        eVar.f58955e.remove(str);
                        return;
                    } else {
                        if (AbstractC2922u.a.ON_DESTROY == aVar) {
                            eVar.f(str);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = eVar.f58955e;
                b bVar2 = callback;
                a aVar3 = contract;
                linkedHashMap2.put(str, new e.a(aVar3, bVar2));
                LinkedHashMap linkedHashMap3 = eVar.f58956f;
                if (linkedHashMap3.containsKey(str)) {
                    Object obj = linkedHashMap3.get(str);
                    linkedHashMap3.remove(str);
                    bVar2.c(obj);
                }
                Bundle bundle = eVar.f58957g;
                a aVar4 = (a) b.a(bundle, str, a.class);
                if (aVar4 != null) {
                    bundle.remove(str);
                    bVar2.c(aVar3.c(aVar4.f58945a, aVar4.f58946b));
                }
            }
        };
        bVar.f58960a.a(a10);
        bVar.f58961b.add(a10);
        linkedHashMap.put(key, bVar);
        return new g(this, key, contract);
    }

    public final h d(String key, p171i.a aVar, p152h.b bVar) {
        l.g(key, "key");
        e(key);
        this.f58955e.put(key, new a(aVar, bVar));
        LinkedHashMap linkedHashMap = this.f58956f;
        if (linkedHashMap.containsKey(key)) {
            Object obj = linkedHashMap.get(key);
            linkedHashMap.remove(key);
            bVar.c(obj);
        }
        Bundle bundle = this.f58957g;
        p152h.a aVar2 = (p152h.a) p352r2.b.a(bundle, key, p152h.a.class);
        if (aVar2 != null) {
            bundle.remove(key);
            bVar.c(aVar.c(aVar2.f58945a, aVar2.f58946b));
        }
        return new h(this, key, aVar);
    }

    public final void e(String str) {
        LinkedHashMap linkedHashMap = this.f58952b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        for (Number number : (Fj.a) p.w(f.f58962a)) {
            int iIntValue = number.intValue();
            LinkedHashMap linkedHashMap2 = this.f58951a;
            if (!linkedHashMap2.containsKey(Integer.valueOf(iIntValue))) {
                int iIntValue2 = number.intValue();
                linkedHashMap2.put(Integer.valueOf(iIntValue2), str);
                linkedHashMap.put(str, Integer.valueOf(iIntValue2));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void f(String key) {
        Integer num;
        l.g(key, "key");
        if (!this.f58954d.contains(key) && (num = (Integer) this.f58952b.remove(key)) != null) {
            this.f58951a.remove(num);
        }
        this.f58955e.remove(key);
        LinkedHashMap linkedHashMap = this.f58956f;
        if (linkedHashMap.containsKey(key)) {
            Objects.toString(linkedHashMap.get(key));
            linkedHashMap.remove(key);
        }
        Bundle bundle = this.f58957g;
        if (bundle.containsKey(key)) {
            Objects.toString((p152h.a) p352r2.b.a(bundle, key, p152h.a.class));
            bundle.remove(key);
        }
        LinkedHashMap linkedHashMap2 = this.f58953c;
        b bVar = (b) linkedHashMap2.get(key);
        if (bVar != null) {
            ArrayList arrayList = bVar.f58961b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                bVar.f58960a.d((A) it.next());
            }
            arrayList.clear();
            linkedHashMap2.remove(key);
        }
    }
}
