package androidx.paging;

import ai.InterfaceC8527d;
import androidx.paging.AbstractC9299T;
import androidx.paging.C9301V;
import androidx.paging.C9306a;
import androidx.paging.C9308b;
import androidx.paging.C9312d;
import androidx.paging.C9321h0;
import androidx.recyclerview.widget.C9433b;
import androidx.recyclerview.widget.C9434c;
import androidx.recyclerview.widget.C9444m;
import bi.AbstractC10052D;
import bi.C10080s;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.C19981l;
import p402T4.AbstractC6305Y;
import p402T4.C6302V;
import p402T4.C6304X;
import p402T4.EnumC6285D;
import p596d5.InterfaceC18051b;
import p791o6.C21056d;
import p840r.C22896c;
import p902ui.C23533d;
import p902ui.C23534e;
import p902ui.C23539j;

/* JADX INFO: renamed from: androidx.paging.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public class C9306a<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18051b f33171a;

    /* JADX INFO: renamed from: b */
    public final C9434c<T> f33172b;

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList<b<T>> f33173c;

    /* JADX INFO: renamed from: d */
    public AbstractC9299T<T> f33174d;

    /* JADX INFO: renamed from: e */
    public AbstractC9299T<T> f33175e;

    /* JADX INFO: renamed from: f */
    public int f33176f;

    /* JADX INFO: renamed from: g */
    public final C9310c f33177g;

    /* JADX INFO: renamed from: h */
    public final C9308b f33178h;

    /* JADX INFO: renamed from: i */
    public final CopyOnWriteArrayList f33179i;

    /* JADX INFO: renamed from: j */
    public final C9312d f33180j;

    /* JADX INFO: renamed from: androidx.paging.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements b<T> {

        /* JADX INFO: renamed from: a */
        public final AbstractC6305Y.a f33181a;

        public a(AbstractC6305Y.a aVar) {
            this.f33181a = aVar;
        }

        @Override // androidx.paging.C9306a.b
        /* JADX INFO: renamed from: a */
        public final void mo13192a(AbstractC9299T<T> abstractC9299T, AbstractC9299T<T> abstractC9299T2) {
            this.f33181a.invoke(abstractC9299T, abstractC9299T2);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC8527d
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo13192a(AbstractC9299T<T> abstractC9299T, AbstractC9299T<T> abstractC9299T2);
    }

    @InterfaceC8527d
    public C9306a(AbstractC6305Y abstractC6305Y, C9444m.e diffCallback) {
        C19981l.m26525g(diffCallback, "diffCallback");
        this.f33173c = new CopyOnWriteArrayList<>();
        C9310c c9310c = new C9310c(this);
        this.f33177g = c9310c;
        this.f33178h = new C9308b(c9310c);
        this.f33179i = new CopyOnWriteArrayList();
        this.f33180j = new C9312d(this);
        this.f33171a = new C9433b(abstractC6305Y);
        synchronized (C9434c.a.f33892a) {
            try {
                if (C9434c.a.f33893b == null) {
                    C9434c.a.f33893b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f33172b = new C9434c<>(null, C9434c.a.f33893b, diffCallback);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC9299T<T> m13188a() {
        AbstractC9299T<T> abstractC9299T = this.f33175e;
        return abstractC9299T == null ? this.f33174d : abstractC9299T;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC18051b m13189b() {
        InterfaceC18051b interfaceC18051b = this.f33171a;
        if (interfaceC18051b != null) {
            return interfaceC18051b;
        }
        C19981l.m26531m("updateCallback");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final void m13190c(AbstractC9299T abstractC9299T, AbstractC9299T abstractC9299T2) {
        Iterator<b<T>> it = this.f33173c.iterator();
        while (it.hasNext()) {
            it.next().mo13192a(abstractC9299T, abstractC9299T2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m13191d(final AbstractC9299T<T> abstractC9299T) {
        final int i10 = this.f33176f + 1;
        this.f33176f = i10;
        AbstractC9299T<T> abstractC9299T2 = this.f33174d;
        if (abstractC9299T == abstractC9299T2) {
            return;
        }
        C9308b listener = this.f33178h;
        C9312d c9312d = this.f33180j;
        if (abstractC9299T2 != null && (abstractC9299T instanceof C9338q)) {
            abstractC9299T2.m13159B(c9312d);
            C19981l.m26525g(listener, "listener");
            C10080s.m14407K(abstractC9299T2.f33109j, new C6304X(listener));
            EnumC6285D enumC6285D = EnumC6285D.REFRESH;
            AbstractC9345x.b bVar = AbstractC9345x.b.f33375b;
            C9310c c9310c = this.f33177g;
            c9310c.m13181b(enumC6285D, bVar);
            c9310c.m13181b(EnumC6285D.PREPEND, new AbstractC9345x.c(false));
            c9310c.m13181b(EnumC6285D.APPEND, new AbstractC9345x.c(false));
            return;
        }
        AbstractC9299T<T> abstractC9299TM13188a = m13188a();
        if (abstractC9299T == null) {
            AbstractC9299T<T> abstractC9299TM13188a2 = m13188a();
            int size = abstractC9299TM13188a2 != null ? abstractC9299TM13188a2.f33104d.getSize() : 0;
            if (abstractC9299T2 != null) {
                abstractC9299T2.m13159B(c9312d);
                C19981l.m26525g(listener, "listener");
                C10080s.m14407K(abstractC9299T2.f33109j, new C6304X(listener));
                this.f33174d = null;
            } else if (this.f33175e != null) {
                this.f33175e = null;
            }
            m13189b().mo8624b(0, size);
            m13190c(abstractC9299TM13188a, null);
            return;
        }
        if (m13188a() == null) {
            this.f33174d = abstractC9299T;
            C19981l.m26525g(listener, "listener");
            ArrayList arrayList = abstractC9299T.f33109j;
            C10080s.m14407K(arrayList, C6302V.f21174a);
            arrayList.add(new WeakReference(listener));
            abstractC9299T.mo13162e(listener);
            abstractC9299T.m13161d(c9312d);
            m13189b().mo8623a(0, abstractC9299T.f33104d.getSize());
            m13190c(null, abstractC9299T);
            return;
        }
        AbstractC9299T<T> c9331m0 = this.f33174d;
        if (c9331m0 != null) {
            c9331m0.m13159B(c9312d);
            C19981l.m26525g(listener, "listener");
            C10080s.m14407K(c9331m0.f33109j, new C6304X(listener));
            if (!c9331m0.mo13167r()) {
                c9331m0 = new C9331m0(c9331m0);
            }
            this.f33175e = c9331m0;
            this.f33174d = null;
        }
        final AbstractC9299T<T> abstractC9299T3 = this.f33175e;
        if (abstractC9299T3 == null || this.f33174d != null) {
            throw new IllegalStateException("must be in snapshot state to diff");
        }
        final AbstractC9299T<T> c9331m1 = abstractC9299T.mo13167r() ? abstractC9299T : new C9331m0(abstractC9299T);
        final C9321h0 c9321h0 = new C9321h0();
        abstractC9299T.m13161d(c9321h0);
        this.f33172b.f33890b.execute(new Runnable() { // from class: T4.a
            @Override // java.lang.Runnable
            public final void run() {
                final AbstractC9299T abstractC9299T4 = c9331m1;
                final C9306a this$0 = this;
                C19981l.m26525g(this$0, "this$0");
                final C9321h0 c9321h1 = c9321h0;
                final AbstractC9299T abstractC9299T5 = abstractC9299T3;
                C9301V<T> c9301v = abstractC9299T5.f33104d;
                C9444m.e<T> eVar = this$0.f33172b.f33891c;
                C19981l.m26524f(eVar, "config.diffCallback");
                C19981l.m26525g(c9301v, "<this>");
                C9301V<T> newList = abstractC9299T4.f33104d;
                C19981l.m26525g(newList, "newList");
                C9444m.d dVarM13731a = C9444m.m13731a(new C6322h0(c9301v, newList, eVar, c9301v.f33132f, newList.f33132f));
                boolean z10 = false;
                Iterable iterableM29866n = C23539j.m29866n(0, c9301v.f33132f);
                if (!(iterableM29866n instanceof Collection) || !((Collection) iterableM29866n).isEmpty()) {
                    Iterator<Integer> it = iterableM29866n.iterator();
                    while (((C23534e) it).f78737c) {
                        if (dVarM13731a.m13733a(((AbstractC10052D) it).mo2110a()) != -1) {
                            z10 = true;
                            break;
                        }
                    }
                }
                final C6318f0 c6318f0 = new C6318f0(dVarM13731a, z10);
                final int i11 = i10;
                final AbstractC9299T abstractC9299T6 = abstractC9299T;
                C22896c.m29223h1().m29224i1(new Runnable() { // from class: T4.b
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
                        int iM29861i;
                        int iM13733a;
                        C9306a this$1 = this$0;
                        C19981l.m26525g(this$1, "this$0");
                        AbstractC9299T abstractC9299T7 = abstractC9299T4;
                        C6318f0 c6318f1 = c6318f0;
                        C9321h0 c9321h2 = c9321h1;
                        if (this$1.f33176f == i11) {
                            C9301V<T> c9301v2 = abstractC9299T5.f33104d;
                            int i13 = c9301v2.f33128b + c9301v2.f33133g;
                            AbstractC9299T<T> newList2 = abstractC9299T6;
                            C19981l.m26525g(newList2, "newList");
                            AbstractC9299T abstractC9299T8 = this$1.f33175e;
                            if (abstractC9299T8 == null || this$1.f33174d != null) {
                                throw new IllegalStateException("must be in snapshot state to apply diff");
                            }
                            this$1.f33174d = newList2;
                            C9308b listener2 = this$1.f33178h;
                            C19981l.m26525g(listener2, "listener");
                            ArrayList arrayList2 = newList2.f33109j;
                            C10080s.m14407K(arrayList2, C6302V.f21174a);
                            arrayList2.add(new WeakReference(listener2));
                            newList2.mo13162e(listener2);
                            this$1.f33175e = null;
                            InterfaceC18051b interfaceC18051bM13189b = this$1.m13189b();
                            C9301V<T> c9301v3 = abstractC9299T8.f33104d;
                            C19981l.m26525g(c9301v3, "<this>");
                            C9301V<T> newList3 = abstractC9299T7.f33104d;
                            C19981l.m26525g(newList3, "newList");
                            C9444m.d dVar = c6318f1.f21250a;
                            boolean z11 = c6318f1.f21251b;
                            if (z11) {
                                C6289H c6289h = new C6289H(c9301v3, newList3, interfaceC18051bM13189b);
                                dVar.m13734b(c6289h);
                                int iMin = Math.min(c9301v3.f33128b, c6289h.f21116c);
                                int i14 = newList3.f33128b - c6289h.f21116c;
                                if (i14 > 0) {
                                    if (iMin > 0) {
                                        interfaceC18051bM13189b.mo8625d(0, iMin, EnumC6341r.PLACEHOLDER_POSITION_CHANGE);
                                    }
                                    interfaceC18051bM13189b.mo8623a(0, i14);
                                } else if (i14 < 0) {
                                    interfaceC18051bM13189b.mo8624b(0, -i14);
                                    int i15 = iMin + i14;
                                    if (i15 > 0) {
                                        interfaceC18051bM13189b.mo8625d(0, i15, EnumC6341r.PLACEHOLDER_POSITION_CHANGE);
                                    }
                                }
                                c6289h.f21116c = newList3.f33128b;
                                int iMin2 = Math.min(c9301v3.f33129c, c6289h.f21117d);
                                int i16 = newList3.f33129c;
                                int i17 = c6289h.f21117d;
                                int i18 = i16 - i17;
                                int i19 = c6289h.f21116c + c6289h.f21118e + i17;
                                int i20 = i19 - iMin2;
                                boolean z12 = i20 != c9301v3.getSize() - iMin2;
                                if (i18 > 0) {
                                    interfaceC18051bM13189b.mo8623a(i19, i18);
                                } else {
                                    if (i18 < 0) {
                                        interfaceC18051bM13189b.mo8624b(i19 + i18, -i18);
                                        iMin2 += i18;
                                    }
                                    if (iMin2 > 0 && z12) {
                                        interfaceC18051bM13189b.mo8625d(i20, iMin2, EnumC6341r.PLACEHOLDER_POSITION_CHANGE);
                                    }
                                    c6289h.f21117d = newList3.f33129c;
                                }
                                if (iMin2 > 0) {
                                    interfaceC18051bM13189b.mo8625d(i20, iMin2, EnumC6341r.PLACEHOLDER_POSITION_CHANGE);
                                }
                                c6289h.f21117d = newList3.f33129c;
                            } else {
                                z11 = z11;
                                int iMax = Math.max(c9301v3.f33128b, newList3.f33128b);
                                int iMin3 = Math.min(c9301v3.f33132f + c9301v3.f33128b, newList3.f33132f + newList3.f33128b);
                                int i21 = iMin3 - iMax;
                                if (i21 > 0) {
                                    interfaceC18051bM13189b.mo8624b(iMax, i21);
                                    interfaceC18051bM13189b.mo8623a(iMax, i21);
                                }
                                int iMin4 = Math.min(iMax, iMin3);
                                int iMax2 = Math.max(iMax, iMin3);
                                int i22 = c9301v3.f33128b;
                                int size2 = newList3.getSize();
                                if (i22 > size2) {
                                    i22 = size2;
                                }
                                int i23 = c9301v3.f33132f + c9301v3.f33128b;
                                int size3 = newList3.getSize();
                                if (i23 > size3) {
                                    i23 = size3;
                                }
                                EnumC6341r enumC6341r = EnumC6341r.ITEM_TO_PLACEHOLDER;
                                int i24 = iMin4 - i22;
                                if (i24 > 0) {
                                    interfaceC18051bM13189b.mo8625d(i22, i24, enumC6341r);
                                }
                                int i25 = i23 - iMax2;
                                if (i25 > 0) {
                                    interfaceC18051bM13189b.mo8625d(iMax2, i25, enumC6341r);
                                }
                                int i26 = newList3.f33128b;
                                int size4 = c9301v3.getSize();
                                if (i26 > size4) {
                                    i26 = size4;
                                }
                                int i27 = newList3.f33132f + newList3.f33128b;
                                int size5 = c9301v3.getSize();
                                if (i27 > size5) {
                                    i27 = size5;
                                }
                                EnumC6341r enumC6341r2 = EnumC6341r.PLACEHOLDER_TO_ITEM;
                                int i28 = iMin4 - i26;
                                if (i28 > 0) {
                                    interfaceC18051bM13189b.mo8625d(i26, i28, enumC6341r2);
                                }
                                int i29 = i27 - iMax2;
                                if (i29 > 0) {
                                    interfaceC18051bM13189b.mo8625d(iMax2, i29, enumC6341r2);
                                }
                                int size6 = newList3.getSize() - c9301v3.getSize();
                                if (size6 > 0) {
                                    interfaceC18051bM13189b.mo8623a(c9301v3.getSize(), size6);
                                } else if (size6 < 0) {
                                    interfaceC18051bM13189b.mo8624b(c9301v3.getSize() + size6, -size6);
                                }
                            }
                            C9312d other = this$1.f33180j;
                            C19981l.m26525g(other, "other");
                            ArrayList arrayList3 = c9321h2.f33258a;
                            C23533d c23533dM29865m = C23539j.m29865m(3, C23539j.m29866n(0, arrayList3.size()));
                            int i30 = c23533dM29865m.f78732a;
                            int i31 = c23533dM29865m.f78733b;
                            int i32 = c23533dM29865m.f78734c;
                            if ((i32 > 0 && i30 <= i31) || (i32 < 0 && i31 <= i30)) {
                                while (true) {
                                    int iIntValue = ((Number) arrayList3.get(i30)).intValue();
                                    if (iIntValue == 0) {
                                        other.mo13174a(((Number) arrayList3.get(i30 + 1)).intValue(), ((Number) arrayList3.get(i30 + 2)).intValue());
                                    } else if (iIntValue == 1) {
                                        other.mo13175b(((Number) arrayList3.get(i30 + 1)).intValue(), ((Number) arrayList3.get(i30 + 2)).intValue());
                                    } else {
                                        if (iIntValue != 2) {
                                            throw new IllegalStateException("Unexpected recording value");
                                        }
                                        other.mo13176c(((Number) arrayList3.get(i30 + 1)).intValue(), ((Number) arrayList3.get(i30 + 2)).intValue());
                                    }
                                    if (i30 == i31) {
                                        break;
                                    } else {
                                        i30 += i32;
                                    }
                                }
                            }
                            arrayList3.clear();
                            newList2.m13161d(other);
                            if (!newList2.isEmpty()) {
                                if (z11) {
                                    int i33 = i13 - c9301v3.f33128b;
                                    int i34 = c9301v3.f33132f;
                                    if (i33 >= 0 && i33 < i34) {
                                        int i35 = 0;
                                        while (true) {
                                            if (i35 < 30) {
                                                int i36 = ((i35 / 2) * (i35 % 2 == 1 ? -1 : 1)) + i33;
                                                if (i36 < 0 || i36 >= c9301v3.f33132f || (iM13733a = dVar.m13733a(i36)) == -1) {
                                                    i35++;
                                                } else {
                                                    iM29861i = newList3.f33128b + iM13733a;
                                                }
                                            }
                                        }
                                    }
                                    i12 = 0;
                                    iM29861i = C23539j.m29861i(i13, C23539j.m29866n(0, newList3.getSize()));
                                    newList2.m13168s(C23539j.m29860h(iM29861i, i12, newList2.f33104d.getSize() - 1));
                                } else {
                                    iM29861i = C23539j.m29861i(i13, C23539j.m29866n(0, newList3.getSize()));
                                }
                                i12 = 0;
                                newList2.m13168s(C23539j.m29860h(iM29861i, i12, newList2.f33104d.getSize() - 1));
                            }
                            this$1.m13190c(abstractC9299T8, this$1.f33174d);
                        }
                    }
                });
            }
        });
    }

    @InterfaceC8527d
    public C9306a(C21056d c21056d, C9434c c9434c) {
        this.f33173c = new CopyOnWriteArrayList<>();
        C9310c c9310c = new C9310c(this);
        this.f33177g = c9310c;
        this.f33178h = new C9308b(c9310c);
        this.f33179i = new CopyOnWriteArrayList();
        this.f33180j = new C9312d(this);
        this.f33171a = c21056d;
        this.f33172b = c9434c;
    }
}
