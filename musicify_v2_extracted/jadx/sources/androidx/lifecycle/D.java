package androidx.lifecycle;

import J3.C1330c;
import Qj.l0;
import Qj.y0;
import Qj.z0;
import com.apple.android.music.library3.Q0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractC2922u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p370s.a<B, a> f31430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC2922u.b f31431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference<C> f31432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f31433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<AbstractC2922u.b> f31436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final y0 f31437j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public AbstractC2922u.b f31438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public A f31439b;

        public final void a(C c10, AbstractC2922u.a aVar) {
            AbstractC2922u.b bVarA = aVar.a();
            AbstractC2922u.b state1 = this.f31438a;
            kotlin.jvm.internal.l.g(state1, "state1");
            if (bVarA != null && bVarA.compareTo(state1) < 0) {
                state1 = bVarA;
            }
            this.f31438a = state1;
            this.f31439b.i(c10, aVar);
            this.f31438a = bVarA;
        }
    }

    public D(C c10, boolean z10) {
        this.f31429b = z10;
        this.f31430c = new p370s.a<>();
        AbstractC2922u.b bVar = AbstractC2922u.b.INITIALIZED;
        this.f31431d = bVar;
        this.f31436i = new ArrayList<>();
        this.f31432e = new WeakReference<>(c10);
        this.f31437j = z0.a(bVar);
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final void a(B observer) {
        A o10;
        C c10;
        ArrayList<AbstractC2922u.b> arrayList = this.f31436i;
        kotlin.jvm.internal.l.g(observer, "observer");
        f("addObserver");
        AbstractC2922u.b bVar = this.f31431d;
        AbstractC2922u.b initialState = AbstractC2922u.b.DESTROYED;
        if (bVar != initialState) {
            initialState = AbstractC2922u.b.INITIALIZED;
        }
        kotlin.jvm.internal.l.g(initialState, "initialState");
        a aVar = new a();
        HashMap map = G.f31441a;
        boolean z10 = observer instanceof A;
        boolean z11 = observer instanceof InterfaceC2910h;
        if (z10 && z11) {
            o10 = new C2911i((InterfaceC2910h) observer, (A) observer);
        } else if (z11) {
            o10 = new C2911i((InterfaceC2910h) observer, null);
        } else if (z10) {
            o10 = (A) observer;
        } else {
            Class<?> cls = observer.getClass();
            if (G.b(cls) == 2) {
                Object obj = G.f31442b.get(cls);
                kotlin.jvm.internal.l.d(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    o10 = new Z(G.a((Constructor) list.get(0), observer));
                } else {
                    int size = list.size();
                    InterfaceC2918p[] interfaceC2918pArr = new InterfaceC2918p[size];
                    for (int i10 = 0; i10 < size; i10++) {
                        interfaceC2918pArr[i10] = G.a((Constructor) list.get(i10), observer);
                    }
                    o10 = new C2907e(interfaceC2918pArr);
                }
            } else {
                o10 = new O(observer);
            }
        }
        aVar.f31439b = o10;
        aVar.f31438a = initialState;
        if (this.f31430c.e(observer, aVar) == null && (c10 = this.f31432e.get()) != null) {
            boolean z12 = this.f31433f != 0 || this.f31434g;
            AbstractC2922u.b bVarE = e(observer);
            this.f31433f++;
            while (aVar.f31438a.compareTo(bVarE) < 0 && this.f31430c.f75152e.containsKey(observer)) {
                arrayList.add(aVar.f31438a);
                AbstractC2922u.a.C0367a c0367a = AbstractC2922u.a.Companion;
                AbstractC2922u.b bVar2 = aVar.f31438a;
                c0367a.getClass();
                AbstractC2922u.a aVarB = AbstractC2922u.a.C0367a.b(bVar2);
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + aVar.f31438a);
                }
                aVar.a(c10, aVarB);
                arrayList.remove(arrayList.size() - 1);
                bVarE = e(observer);
            }
            if (!z12) {
                j();
            }
            this.f31433f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final AbstractC2922u.b b() {
        return this.f31431d;
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final l0 c() {
        return Q0.f(this.f31437j);
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final void d(B observer) {
        kotlin.jvm.internal.l.g(observer, "observer");
        f("removeObserver");
        this.f31430c.f(observer);
    }

    public final AbstractC2922u.b e(B b10) {
        HashMap<B, s.b.c<B, a>> map = this.f31430c.f75152e;
        s.b.c<B, a> cVar = map.containsKey(b10) ? map.get(b10).f75160d : null;
        AbstractC2922u.b bVar = cVar != null ? cVar.f75158b.f31438a : null;
        ArrayList<AbstractC2922u.b> arrayList = this.f31436i;
        AbstractC2922u.b bVar2 = arrayList.isEmpty() ? null : (AbstractC2922u.b) C1330c.b(1, arrayList);
        AbstractC2922u.b state1 = this.f31431d;
        kotlin.jvm.internal.l.g(state1, "state1");
        if (bVar == null || bVar.compareTo(state1) >= 0) {
            bVar = state1;
        }
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    public final void f(String str) {
        if (this.f31429b && !p349r.c.h1().f74652b.h1()) {
            throw new IllegalStateException(F9.j.c("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void g(AbstractC2922u.a event) {
        kotlin.jvm.internal.l.g(event, "event");
        f("handleLifecycleEvent");
        h(event.a());
    }

    public final void h(AbstractC2922u.b next) {
        if (this.f31431d == next) {
            return;
        }
        C c10 = this.f31432e.get();
        AbstractC2922u.b current = this.f31431d;
        kotlin.jvm.internal.l.g(current, "current");
        kotlin.jvm.internal.l.g(next, "next");
        if (current == AbstractC2922u.b.INITIALIZED && next == AbstractC2922u.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + AbstractC2922u.b.CREATED + "' to be moved to '" + next + "' in component " + c10).toString());
        }
        AbstractC2922u.b bVar = AbstractC2922u.b.DESTROYED;
        if (current == bVar && current != next) {
            throw new IllegalStateException(("State is '" + bVar + "' and cannot be moved to `" + next + "` in component " + c10).toString());
        }
        this.f31431d = next;
        if (this.f31434g || this.f31433f != 0) {
            this.f31435h = true;
            return;
        }
        this.f31434g = true;
        j();
        this.f31434g = false;
        if (this.f31431d == bVar) {
            this.f31430c = new p370s.a<>();
        }
    }

    public final void i(AbstractC2922u.b state) {
        kotlin.jvm.internal.l.g(state, "state");
        f("setCurrentState");
        h(state);
    }

    public final void j() {
        C c10 = this.f31432e.get();
        if (c10 == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            p370s.a<B, a> aVar = this.f31430c;
            if (aVar.f75156d != 0) {
                s.b.c<B, a> cVar = aVar.f75153a;
                kotlin.jvm.internal.l.d(cVar);
                AbstractC2922u.b bVar = cVar.f75158b.f31438a;
                s.b.c<B, a> cVar2 = this.f31430c.f75154b;
                kotlin.jvm.internal.l.d(cVar2);
                AbstractC2922u.b bVar2 = cVar2.f75158b.f31438a;
                if (bVar == bVar2 && this.f31431d == bVar2) {
                    break;
                }
                this.f31435h = false;
                AbstractC2922u.b bVar3 = this.f31431d;
                s.b.c<B, a> cVar3 = this.f31430c.f75153a;
                kotlin.jvm.internal.l.d(cVar3);
                if (bVar3.compareTo(cVar3.f75158b.f31438a) < 0) {
                    p370s.a<B, a> aVar2 = this.f31430c;
                    p370s.b.C0821b c0821b = new p370s.b.C0821b(aVar2.f75154b, aVar2.f75153a);
                    aVar2.f75155c.put(c0821b, Boolean.FALSE);
                    while (c0821b.hasNext() && !this.f31435h) {
                        Map.Entry entry = (Map.Entry) c0821b.next();
                        kotlin.jvm.internal.l.d(entry);
                        B b10 = (B) entry.getKey();
                        a aVar3 = (a) entry.getValue();
                        while (aVar3.f31438a.compareTo(this.f31431d) > 0 && !this.f31435h && this.f31430c.f75152e.containsKey(b10)) {
                            AbstractC2922u.a.C0367a c0367a = AbstractC2922u.a.Companion;
                            AbstractC2922u.b bVar4 = aVar3.f31438a;
                            c0367a.getClass();
                            AbstractC2922u.a aVarA = AbstractC2922u.a.C0367a.a(bVar4);
                            if (aVarA == null) {
                                throw new IllegalStateException("no event down from " + aVar3.f31438a);
                            }
                            this.f31436i.add(aVarA.a());
                            aVar3.a(c10, aVarA);
                            ArrayList<AbstractC2922u.b> arrayList = this.f31436i;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                s.b.c<B, a> cVar4 = this.f31430c.f75154b;
                if (!this.f31435h && cVar4 != null && this.f31431d.compareTo(cVar4.f75158b.f31438a) > 0) {
                    p370s.a<B, a> aVar4 = this.f31430c;
                    aVar4.getClass();
                    s.b.d dVar = new s.b.d();
                    aVar4.f75155c.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f31435h) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        B b11 = (B) entry2.getKey();
                        a aVar5 = (a) entry2.getValue();
                        while (aVar5.f31438a.compareTo(this.f31431d) < 0 && !this.f31435h && this.f31430c.f75152e.containsKey(b11)) {
                            this.f31436i.add(aVar5.f31438a);
                            AbstractC2922u.a.C0367a c0367a2 = AbstractC2922u.a.Companion;
                            AbstractC2922u.b bVar5 = aVar5.f31438a;
                            c0367a2.getClass();
                            AbstractC2922u.a aVarB = AbstractC2922u.a.C0367a.b(bVar5);
                            if (aVarB == null) {
                                throw new IllegalStateException("no event up from " + aVar5.f31438a);
                            }
                            aVar5.a(c10, aVarB);
                            ArrayList<AbstractC2922u.b> arrayList2 = this.f31436i;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f31435h = false;
        this.f31437j.setValue(this.f31431d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public D(C provider) {
        this(provider, true);
        kotlin.jvm.internal.l.g(provider, "provider");
    }
}
