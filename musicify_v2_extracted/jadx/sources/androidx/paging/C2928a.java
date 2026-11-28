package androidx.paging;

import androidx.paging.C2928a;
import androidx.paging.C2929b;
import androidx.paging.C2931d;
import androidx.recyclerview.widget.C2958b;
import androidx.recyclerview.widget.C2959c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import p020ai.InterfaceC2824d;

/* JADX INFO: renamed from: androidx.paging.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public class C2928a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p073d5.b f32674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2959c<T> f32675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList<b<T>> f32676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T<T> f32677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T<T> f32678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2930c f32680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2929b f32681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f32682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2931d f32683j;

    /* JADX INFO: renamed from: androidx.paging.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0386a<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T4.Y.a f32684a;

        public C0386a(T4.Y.a aVar) {
            this.f32684a = aVar;
        }

        @Override // androidx.paging.C2928a.b
        public final void a(T<T> t9, T<T> t10) {
            this.f32684a.invoke(t9, t10);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC2824d
    public interface b<T> {
        void a(T<T> t9, T<T> t10);
    }

    @InterfaceC2824d
    public C2928a(T4.Y y10, androidx.recyclerview.widget.m.e diffCallback) {
        kotlin.jvm.internal.l.g(diffCallback, "diffCallback");
        this.f32676c = new CopyOnWriteArrayList<>();
        C2930c c2930c = new C2930c(this);
        this.f32680g = c2930c;
        this.f32681h = new C2929b(c2930c);
        this.f32682i = new CopyOnWriteArrayList();
        this.f32683j = new C2931d(this);
        this.f32674a = new C2958b(y10);
        synchronized (C2959c.a.f33386a) {
            try {
                if (C2959c.a.f33387b == null) {
                    C2959c.a.f33387b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f32675b = new C2959c<>(null, C2959c.a.f33387b, diffCallback);
    }

    public final T<T> a() {
        T<T> t9 = this.f32678e;
        return t9 == null ? this.f32677d : t9;
    }

    public final p073d5.b b() {
        p073d5.b bVar = this.f32674a;
        if (bVar != null) {
            return bVar;
        }
        kotlin.jvm.internal.l.m("updateCallback");
        throw null;
    }

    public final void c(T t9, T t10) {
        Iterator<b<T>> it = this.f32676c.iterator();
        while (it.hasNext()) {
            it.next().a(t9, t10);
        }
    }

    public final void d(final T<T> t9) {
        final int i10 = this.f32679f + 1;
        this.f32679f = i10;
        T<T> t10 = this.f32677d;
        if (t9 == t10) {
            return;
        }
        C2929b listener = this.f32681h;
        C2931d c2931d = this.f32683j;
        if (t10 != null && (t9 instanceof C2944q)) {
            t10.B(c2931d);
            kotlin.jvm.internal.l.g(listener, "listener");
            p042bi.s.K(t10.f32613j, new T4.X(listener));
            T4.D d10 = T4.D.REFRESH;
            AbstractC2950x.b bVar = AbstractC2950x.b.f32875b;
            C2930c c2930c = this.f32680g;
            c2930c.b(d10, bVar);
            c2930c.b(T4.D.PREPEND, new AbstractC2950x.c(false));
            c2930c.b(T4.D.APPEND, new AbstractC2950x.c(false));
            return;
        }
        T<T> tA = a();
        if (t9 == null) {
            T<T> tA2 = a();
            int size = tA2 != null ? tA2.f32608d.getSize() : 0;
            if (t10 != null) {
                t10.B(c2931d);
                kotlin.jvm.internal.l.g(listener, "listener");
                p042bi.s.K(t10.f32613j, new T4.X(listener));
                this.f32677d = null;
            } else if (this.f32678e != null) {
                this.f32678e = null;
            }
            b().b(0, size);
            c(tA, null);
            return;
        }
        if (a() == null) {
            this.f32677d = t9;
            kotlin.jvm.internal.l.g(listener, "listener");
            ArrayList arrayList = t9.f32613j;
            p042bi.s.K(arrayList, T4.V.f20910a);
            arrayList.add(new WeakReference(listener));
            t9.e(listener);
            t9.d(c2931d);
            b().a(0, t9.f32608d.getSize());
            c(null, t9);
            return;
        }
        T<T> m0Var = this.f32677d;
        if (m0Var != null) {
            m0Var.B(c2931d);
            kotlin.jvm.internal.l.g(listener, "listener");
            p042bi.s.K(m0Var.f32613j, new T4.X(listener));
            if (!m0Var.r()) {
                m0Var = new m0(m0Var);
            }
            this.f32678e = m0Var;
            this.f32677d = null;
        }
        final T<T> t11 = this.f32678e;
        if (t11 == null || this.f32677d != null) {
            throw new IllegalStateException("must be in snapshot state to diff");
        }
        final T<T> m0Var2 = t9.r() ? t9 : new m0(t9);
        final h0 h0Var = new h0();
        t9.d(h0Var);
        this.f32675b.f33384b.execute(new Runnable() { // from class: T4.a
            @Override // java.lang.Runnable
            public final void run() {
                final androidx.paging.T t12 = m0Var2;
                final C2928a this$0 = this;
                kotlin.jvm.internal.l.g(this$0, "this$0");
                final androidx.paging.h0 h0Var2 = h0Var;
                final androidx.paging.T t13 = t11;
                androidx.paging.V<T> v9 = t13.f32608d;
                androidx.recyclerview.widget.m.e<T> eVar = this$0.f32675b.f33385c;
                kotlin.jvm.internal.l.f(eVar, "config.diffCallback");
                kotlin.jvm.internal.l.g(v9, "<this>");
                androidx.paging.V<T> newList = t12.f32608d;
                kotlin.jvm.internal.l.g(newList, "newList");
                androidx.recyclerview.widget.m.d dVarA = androidx.recyclerview.widget.m.a(new h0(v9, newList, eVar, v9.f32636f, newList.f32636f));
                boolean z10 = false;
                Iterable iterableN = p425ui.j.n(0, v9.f32636f);
                if (!(iterableN instanceof Collection) || !((Collection) iterableN).isEmpty()) {
                    Iterator<Integer> it = iterableN.iterator();
                    while (((p425ui.e) it).f76981c) {
                        if (dVarA.a(((p042bi.D) it).a()) != -1) {
                            z10 = true;
                            break;
                        }
                    }
                }
                final f0 f0Var = new f0(dVarA, z10);
                final int i11 = i10;
                final androidx.paging.T t14 = t9;
                p349r.c.h1().i1(new Runnable() { // from class: T4.b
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
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i12;
                        int i13;
                        int iA;
                        C2928a this$1 = this$0;
                        kotlin.jvm.internal.l.g(this$1, "this$0");
                        androidx.paging.T t15 = t12;
                        f0 f0Var2 = f0Var;
                        androidx.paging.h0 h0Var3 = h0Var2;
                        if (this$1.f32679f == i11) {
                            androidx.paging.V<T> v10 = t13.f32608d;
                            int i14 = v10.f32632b + v10.f32637g;
                            androidx.paging.T<T> newList2 = t14;
                            kotlin.jvm.internal.l.g(newList2, "newList");
                            androidx.paging.T t16 = this$1.f32678e;
                            if (t16 == null || this$1.f32677d != null) {
                                throw new IllegalStateException("must be in snapshot state to apply diff");
                            }
                            this$1.f32677d = newList2;
                            C2929b listener2 = this$1.f32681h;
                            kotlin.jvm.internal.l.g(listener2, "listener");
                            ArrayList arrayList2 = newList2.f32613j;
                            p042bi.s.K(arrayList2, V.f20910a);
                            arrayList2.add(new WeakReference(listener2));
                            newList2.e(listener2);
                            this$1.f32678e = null;
                            p073d5.b bVarB = this$1.b();
                            androidx.paging.V<T> v11 = t16.f32608d;
                            kotlin.jvm.internal.l.g(v11, "<this>");
                            androidx.paging.V<T> newList3 = t15.f32608d;
                            kotlin.jvm.internal.l.g(newList3, "newList");
                            androidx.recyclerview.widget.m.d dVar = f0Var2.f20985a;
                            boolean z11 = f0Var2.f20986b;
                            if (z11) {
                                H h3 = new H(v11, newList3, bVarB);
                                dVar.b(h3);
                                int iMin = Math.min(v11.f32632b, h3.f20853c);
                                int i15 = newList3.f32632b - h3.f20853c;
                                if (i15 > 0) {
                                    if (iMin > 0) {
                                        bVarB.d(0, iMin, r.PLACEHOLDER_POSITION_CHANGE);
                                    }
                                    bVarB.a(0, i15);
                                } else if (i15 < 0) {
                                    bVarB.b(0, -i15);
                                    int i16 = iMin + i15;
                                    if (i16 > 0) {
                                        bVarB.d(0, i16, r.PLACEHOLDER_POSITION_CHANGE);
                                    }
                                }
                                h3.f20853c = newList3.f32632b;
                                int iMin2 = Math.min(v11.f32633c, h3.f20854d);
                                int i17 = newList3.f32633c;
                                int i18 = h3.f20854d;
                                int i19 = i17 - i18;
                                int i20 = h3.f20853c + h3.f20855e + i18;
                                int i21 = i20 - iMin2;
                                boolean z12 = i21 != v11.getSize() - iMin2;
                                if (i19 > 0) {
                                    bVarB.a(i20, i19);
                                } else {
                                    if (i19 < 0) {
                                        bVarB.b(i20 + i19, -i19);
                                        iMin2 += i19;
                                    }
                                    if (iMin2 > 0 && z12) {
                                        bVarB.d(i21, iMin2, r.PLACEHOLDER_POSITION_CHANGE);
                                    }
                                    h3.f20854d = newList3.f32633c;
                                }
                                if (iMin2 > 0) {
                                    bVarB.d(i21, iMin2, r.PLACEHOLDER_POSITION_CHANGE);
                                }
                                h3.f20854d = newList3.f32633c;
                            } else {
                                z11 = z11;
                                int iMax = Math.max(v11.f32632b, newList3.f32632b);
                                int iMin3 = Math.min(v11.f32636f + v11.f32632b, newList3.f32636f + newList3.f32632b);
                                int i22 = iMin3 - iMax;
                                if (i22 > 0) {
                                    bVarB.b(iMax, i22);
                                    bVarB.a(iMax, i22);
                                }
                                int iMin4 = Math.min(iMax, iMin3);
                                int iMax2 = Math.max(iMax, iMin3);
                                int i23 = v11.f32632b;
                                int size2 = newList3.getSize();
                                if (i23 > size2) {
                                    i23 = size2;
                                }
                                int i24 = v11.f32636f + v11.f32632b;
                                int size3 = newList3.getSize();
                                if (i24 > size3) {
                                    i24 = size3;
                                }
                                r rVar = r.ITEM_TO_PLACEHOLDER;
                                int i25 = iMin4 - i23;
                                if (i25 > 0) {
                                    bVarB.d(i23, i25, rVar);
                                }
                                int i26 = i24 - iMax2;
                                if (i26 > 0) {
                                    bVarB.d(iMax2, i26, rVar);
                                }
                                int i27 = newList3.f32632b;
                                int size4 = v11.getSize();
                                if (i27 > size4) {
                                    i27 = size4;
                                }
                                int i28 = newList3.f32636f + newList3.f32632b;
                                int size5 = v11.getSize();
                                if (i28 > size5) {
                                    i28 = size5;
                                }
                                r rVar2 = r.PLACEHOLDER_TO_ITEM;
                                int i29 = iMin4 - i27;
                                if (i29 > 0) {
                                    bVarB.d(i27, i29, rVar2);
                                }
                                int i30 = i28 - iMax2;
                                if (i30 > 0) {
                                    bVarB.d(iMax2, i30, rVar2);
                                }
                                int size6 = newList3.getSize() - v11.getSize();
                                if (size6 > 0) {
                                    bVarB.a(v11.getSize(), size6);
                                } else if (size6 < 0) {
                                    bVarB.b(v11.getSize() + size6, -size6);
                                }
                            }
                            C2931d other = this$1.f32683j;
                            kotlin.jvm.internal.l.g(other, "other");
                            ArrayList arrayList3 = h0Var3.f32760a;
                            p425ui.d dVarM = p425ui.j.m(3, p425ui.j.n(0, arrayList3.size()));
                            int i31 = dVarM.f76976a;
                            int i32 = dVarM.f76977b;
                            int i33 = dVarM.f76978c;
                            if ((i33 > 0 && i31 <= i32) || (i33 < 0 && i32 <= i31)) {
                                while (true) {
                                    int iIntValue = ((Number) arrayList3.get(i31)).intValue();
                                    if (iIntValue == 0) {
                                        other.a(((Number) arrayList3.get(i31 + 1)).intValue(), ((Number) arrayList3.get(i31 + 2)).intValue());
                                    } else if (iIntValue == 1) {
                                        other.b(((Number) arrayList3.get(i31 + 1)).intValue(), ((Number) arrayList3.get(i31 + 2)).intValue());
                                    } else {
                                        if (iIntValue != 2) {
                                            throw new IllegalStateException("Unexpected recording value");
                                        }
                                        other.c(((Number) arrayList3.get(i31 + 1)).intValue(), ((Number) arrayList3.get(i31 + 2)).intValue());
                                    }
                                    if (i31 == i32) {
                                        break;
                                    } else {
                                        i31 += i33;
                                    }
                                }
                            }
                            arrayList3.clear();
                            newList2.d(other);
                            if (!newList2.isEmpty()) {
                                if (z11) {
                                    int i34 = i14 - v11.f32632b;
                                    int i35 = v11.f32636f;
                                    if (i34 >= 0 && i34 < i35) {
                                        int i36 = 0;
                                        while (true) {
                                            if (i36 < 30) {
                                                int i37 = ((i36 / 2) * (i36 % 2 == 1 ? -1 : 1)) + i34;
                                                if (i37 < 0 || i37 >= v11.f32636f || (iA = dVar.a(i37)) == -1) {
                                                    i36++;
                                                } else {
                                                    i13 = newList3.f32632b + iA;
                                                }
                                            }
                                        }
                                    }
                                    i12 = 0;
                                    i13 = p425ui.j.i(i14, p425ui.j.n(0, newList3.getSize()));
                                    newList2.s(p425ui.j.h(i13, i12, newList2.f32608d.getSize() - 1));
                                } else {
                                    i13 = p425ui.j.i(i14, p425ui.j.n(0, newList3.getSize()));
                                }
                                i12 = 0;
                                newList2.s(p425ui.j.h(i13, i12, newList2.f32608d.getSize() - 1));
                            }
                            this$1.c(t16, this$1.f32677d);
                        }
                    }
                });
            }
        });
    }

    @InterfaceC2824d
    public C2928a(p296o6.d dVar, C2959c c2959c) {
        this.f32676c = new CopyOnWriteArrayList<>();
        C2930c c2930c = new C2930c(this);
        this.f32680g = c2930c;
        this.f32681h = new C2929b(c2930c);
        this.f32682i = new CopyOnWriteArrayList();
        this.f32683j = new C2931d(this);
        this.f32674a = dVar;
        this.f32675b = c2959c;
    }
}
