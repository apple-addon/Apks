package androidx.lifecycle;

import com.apple.android.music.library3.C12947Q0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2491c;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p840r.C22896c;
import p861s.C23003a;
import p861s.C23004b;

/* JADX INFO: renamed from: androidx.lifecycle.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9134D extends AbstractC9187u {

    /* JADX INFO: renamed from: b */
    public final boolean f31894b;

    /* JADX INFO: renamed from: c */
    public C23003a<InterfaceC9130B, a> f31895c;

    /* JADX INFO: renamed from: d */
    public AbstractC9187u.b f31896d;

    /* JADX INFO: renamed from: e */
    public final WeakReference<InterfaceC9131C> f31897e;

    /* JADX INFO: renamed from: f */
    public int f31898f;

    /* JADX INFO: renamed from: g */
    public boolean f31899g;

    /* JADX INFO: renamed from: h */
    public boolean f31900h;

    /* JADX INFO: renamed from: i */
    public final ArrayList<AbstractC9187u.b> f31901i;

    /* JADX INFO: renamed from: j */
    public final C4901y0 f31902j;

    /* JADX INFO: renamed from: androidx.lifecycle.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public AbstractC9187u.b f31903a;

        /* JADX INFO: renamed from: b */
        public InterfaceC9129A f31904b;

        /* JADX INFO: renamed from: a */
        public final void m12779a(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
            AbstractC9187u.b bVarM12823a = aVar.m12823a();
            AbstractC9187u.b state1 = this.f31903a;
            C19981l.m26525g(state1, "state1");
            if (bVarM12823a != null && bVarM12823a.compareTo(state1) < 0) {
                state1 = bVarM12823a;
            }
            this.f31903a = state1;
            this.f31904b.mo205i(interfaceC9131C, aVar);
            this.f31903a = bVarM12823a;
        }
    }

    public C9134D(InterfaceC9131C interfaceC9131C, boolean z10) {
        this.f31894b = z10;
        this.f31895c = new C23003a<>();
        AbstractC9187u.b bVar = AbstractC9187u.b.INITIALIZED;
        this.f31896d = bVar;
        this.f31901i = new ArrayList<>();
        this.f31897e = new WeakReference<>(interfaceC9131C);
        this.f31902j = C4903z0.m7132a(bVar);
    }

    @Override // androidx.lifecycle.AbstractC9187u
    /* JADX INFO: renamed from: a */
    public final void mo12769a(InterfaceC9130B observer) {
        InterfaceC9129A c9145o;
        InterfaceC9131C interfaceC9131C;
        ArrayList<AbstractC9187u.b> arrayList = this.f31901i;
        C19981l.m26525g(observer, "observer");
        m12774f("addObserver");
        AbstractC9187u.b bVar = this.f31896d;
        AbstractC9187u.b initialState = AbstractC9187u.b.DESTROYED;
        if (bVar != initialState) {
            initialState = AbstractC9187u.b.INITIALIZED;
        }
        C19981l.m26525g(initialState, "initialState");
        a aVar = new a();
        HashMap map = C9137G.f31906a;
        boolean z10 = observer instanceof InterfaceC9129A;
        boolean z11 = observer instanceof InterfaceC9170h;
        if (z10 && z11) {
            c9145o = new C9172i((InterfaceC9170h) observer, (InterfaceC9129A) observer);
        } else if (z11) {
            c9145o = new C9172i((InterfaceC9170h) observer, null);
        } else if (z10) {
            c9145o = (InterfaceC9129A) observer;
        } else {
            Class<?> cls = observer.getClass();
            if (C9137G.m12781b(cls) == 2) {
                Object obj = C9137G.f31907b.get(cls);
                C19981l.m26522d(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    c9145o = new C9155Z(C9137G.m12780a((Constructor) list.get(0), observer));
                } else {
                    int size = list.size();
                    InterfaceC9182p[] interfaceC9182pArr = new InterfaceC9182p[size];
                    for (int i10 = 0; i10 < size; i10++) {
                        interfaceC9182pArr[i10] = C9137G.m12780a((Constructor) list.get(i10), observer);
                    }
                    c9145o = new C9164e(interfaceC9182pArr);
                }
            } else {
                c9145o = new C9145O(observer);
            }
        }
        aVar.f31904b = c9145o;
        aVar.f31903a = initialState;
        if (this.f31895c.mo29340e(observer, aVar) == null && (interfaceC9131C = this.f31897e.get()) != null) {
            boolean z12 = this.f31898f != 0 || this.f31899g;
            AbstractC9187u.b bVarM12773e = m12773e(observer);
            this.f31898f++;
            while (aVar.f31903a.compareTo(bVarM12773e) < 0 && this.f31895c.f76878e.containsKey(observer)) {
                arrayList.add(aVar.f31903a);
                AbstractC9187u.a.C26097a c26097a = AbstractC9187u.a.Companion;
                AbstractC9187u.b bVar2 = aVar.f31903a;
                c26097a.getClass();
                AbstractC9187u.a aVarM12825b = AbstractC9187u.a.C26097a.m12825b(bVar2);
                if (aVarM12825b == null) {
                    throw new IllegalStateException("no event up from " + aVar.f31903a);
                }
                aVar.m12779a(interfaceC9131C, aVarM12825b);
                arrayList.remove(arrayList.size() - 1);
                bVarM12773e = m12773e(observer);
            }
            if (!z12) {
                m12778j();
            }
            this.f31898f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC9187u
    /* JADX INFO: renamed from: b */
    public final AbstractC9187u.b mo12770b() {
        return this.f31896d;
    }

    @Override // androidx.lifecycle.AbstractC9187u
    /* JADX INFO: renamed from: c */
    public final C4875l0 mo12771c() {
        return C12947Q0.m16676f(this.f31902j);
    }

    @Override // androidx.lifecycle.AbstractC9187u
    /* JADX INFO: renamed from: d */
    public final void mo12772d(InterfaceC9130B observer) {
        C19981l.m26525g(observer, "observer");
        m12774f("removeObserver");
        this.f31895c.mo29341f(observer);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC9187u.b m12773e(InterfaceC9130B interfaceC9130B) {
        HashMap<InterfaceC9130B, C23004b.c<InterfaceC9130B, a>> map = this.f31895c.f76878e;
        C23004b.c<InterfaceC9130B, a> cVar = map.containsKey(interfaceC9130B) ? map.get(interfaceC9130B).f76886d : null;
        AbstractC9187u.b bVar = cVar != null ? cVar.f76884b.f31903a : null;
        ArrayList<AbstractC9187u.b> arrayList = this.f31901i;
        AbstractC9187u.b bVar2 = arrayList.isEmpty() ? null : (AbstractC9187u.b) C2491c.m3973b(1, arrayList);
        AbstractC9187u.b state1 = this.f31896d;
        C19981l.m26525g(state1, "state1");
        if (bVar == null || bVar.compareTo(state1) >= 0) {
            bVar = state1;
        }
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    /* JADX INFO: renamed from: f */
    public final void m12774f(String str) {
        if (this.f31894b && !C22896c.m29223h1().f76370b.m29225h1()) {
            throw new IllegalStateException(C1364j.m2297c("Method ", str, " must be called on the main thread").toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m12775g(AbstractC9187u.a event) {
        C19981l.m26525g(event, "event");
        m12774f("handleLifecycleEvent");
        m12776h(event.m12823a());
    }

    /* JADX INFO: renamed from: h */
    public final void m12776h(AbstractC9187u.b next) {
        if (this.f31896d == next) {
            return;
        }
        InterfaceC9131C interfaceC9131C = this.f31897e.get();
        AbstractC9187u.b current = this.f31896d;
        C19981l.m26525g(current, "current");
        C19981l.m26525g(next, "next");
        if (current == AbstractC9187u.b.INITIALIZED && next == AbstractC9187u.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + AbstractC9187u.b.CREATED + "' to be moved to '" + next + "' in component " + interfaceC9131C).toString());
        }
        AbstractC9187u.b bVar = AbstractC9187u.b.DESTROYED;
        if (current == bVar && current != next) {
            throw new IllegalStateException(("State is '" + bVar + "' and cannot be moved to `" + next + "` in component " + interfaceC9131C).toString());
        }
        this.f31896d = next;
        if (this.f31899g || this.f31898f != 0) {
            this.f31900h = true;
            return;
        }
        this.f31899g = true;
        m12778j();
        this.f31899g = false;
        if (this.f31896d == bVar) {
            this.f31895c = new C23003a<>();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12777i(AbstractC9187u.b state) {
        C19981l.m26525g(state, "state");
        m12774f("setCurrentState");
        m12776h(state);
    }

    /* JADX INFO: renamed from: j */
    public final void m12778j() {
        InterfaceC9131C interfaceC9131C = this.f31897e.get();
        if (interfaceC9131C == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            C23003a<InterfaceC9130B, a> c23003a = this.f31895c;
            if (c23003a.f76882d != 0) {
                C23004b.c<InterfaceC9130B, a> cVar = c23003a.f76879a;
                C19981l.m26522d(cVar);
                AbstractC9187u.b bVar = cVar.f76884b.f31903a;
                C23004b.c<InterfaceC9130B, a> cVar2 = this.f31895c.f76880b;
                C19981l.m26522d(cVar2);
                AbstractC9187u.b bVar2 = cVar2.f76884b.f31903a;
                if (bVar == bVar2 && this.f31896d == bVar2) {
                    break;
                }
                this.f31900h = false;
                AbstractC9187u.b bVar3 = this.f31896d;
                C23004b.c<InterfaceC9130B, a> cVar3 = this.f31895c.f76879a;
                C19981l.m26522d(cVar3);
                if (bVar3.compareTo(cVar3.f76884b.f31903a) < 0) {
                    C23003a<InterfaceC9130B, a> c23003a2 = this.f31895c;
                    C23004b.b bVar4 = new C23004b.b(c23003a2.f76880b, c23003a2.f76879a);
                    c23003a2.f76881c.put(bVar4, Boolean.FALSE);
                    while (bVar4.hasNext() && !this.f31900h) {
                        Map.Entry entry = (Map.Entry) bVar4.next();
                        C19981l.m26522d(entry);
                        InterfaceC9130B interfaceC9130B = (InterfaceC9130B) entry.getKey();
                        a aVar = (a) entry.getValue();
                        while (aVar.f31903a.compareTo(this.f31896d) > 0 && !this.f31900h && this.f31895c.f76878e.containsKey(interfaceC9130B)) {
                            AbstractC9187u.a.C26097a c26097a = AbstractC9187u.a.Companion;
                            AbstractC9187u.b bVar5 = aVar.f31903a;
                            c26097a.getClass();
                            AbstractC9187u.a aVarM12824a = AbstractC9187u.a.C26097a.m12824a(bVar5);
                            if (aVarM12824a == null) {
                                throw new IllegalStateException("no event down from " + aVar.f31903a);
                            }
                            this.f31901i.add(aVarM12824a.m12823a());
                            aVar.m12779a(interfaceC9131C, aVarM12824a);
                            ArrayList<AbstractC9187u.b> arrayList = this.f31901i;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                C23004b.c<InterfaceC9130B, a> cVar4 = this.f31895c.f76880b;
                if (!this.f31900h && cVar4 != null && this.f31896d.compareTo(cVar4.f76884b.f31903a) > 0) {
                    C23003a<InterfaceC9130B, a> c23003a3 = this.f31895c;
                    c23003a3.getClass();
                    C23004b.d dVar = new C23004b.d();
                    c23003a3.f76881c.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f31900h) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        InterfaceC9130B interfaceC9130B2 = (InterfaceC9130B) entry2.getKey();
                        a aVar2 = (a) entry2.getValue();
                        while (aVar2.f31903a.compareTo(this.f31896d) < 0 && !this.f31900h && this.f31895c.f76878e.containsKey(interfaceC9130B2)) {
                            this.f31901i.add(aVar2.f31903a);
                            AbstractC9187u.a.C26097a c26097a2 = AbstractC9187u.a.Companion;
                            AbstractC9187u.b bVar6 = aVar2.f31903a;
                            c26097a2.getClass();
                            AbstractC9187u.a aVarM12825b = AbstractC9187u.a.C26097a.m12825b(bVar6);
                            if (aVarM12825b == null) {
                                throw new IllegalStateException("no event up from " + aVar2.f31903a);
                            }
                            aVar2.m12779a(interfaceC9131C, aVarM12825b);
                            ArrayList<AbstractC9187u.b> arrayList2 = this.f31901i;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f31900h = false;
        this.f31902j.setValue(this.f31896d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9134D(InterfaceC9131C provider) {
        this(provider, true);
        C19981l.m26525g(provider, "provider");
    }
}
