package androidx.paging;

import J3.C1366x;
import Nj.C1699g;
import T4.InterfaceC2365o;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.InterfaceC5264h;
import p020ai.InterfaceC2826f;

/* JADX INFO: renamed from: androidx.paging.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2947u<Key, Value> extends b0<Key, Value> implements InterfaceC2365o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f32863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2935h<Key, Value> f32864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32865d;

    /* JADX INFO: renamed from: androidx.paging.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a implements AbstractC2935h.c, InterfaceC5264h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C2947u<Key, Value> f32866a;

        public a(C2947u<Key, Value> c2947u) {
            this.f32866a = c2947u;
        }

        @Override // androidx.paging.AbstractC2935h.c
        public final void a() {
            this.f32866a.c();
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof AbstractC2935h.c) && (obj instanceof InterfaceC5264h)) {
                return getFunctionDelegate().equals(((InterfaceC5264h) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.InterfaceC5264h
        public final InterfaceC2826f<?> getFunctionDelegate() {
            return new C5267k(0, this.f32866a, C2947u.class, "invalidate", "invalidate()V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: renamed from: androidx.paging.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C2947u<Key, Value> f32867a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2947u<Key, Value> c2947u) {
            super(0);
            this.f32867a = c2947u;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            C2947u<Key, Value> c2947u = this.f32867a;
            c2947u.f32864c.f(new C2948v(c2947u));
            c2947u.f32864c.c();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.u$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32868a;

        static {
            int[] iArr = new int[AbstractC2935h.d.values().length];
            try {
                iArr[AbstractC2935h.d.POSITIONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC2935h.d.PAGE_KEYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC2935h.d.ITEM_KEYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32868a = iArr;
        }
    }

    public C2947u(p108ei.e fetchContext, AbstractC2935h<Key, Value> dataSource) {
        kotlin.jvm.internal.l.g(fetchContext, "fetchContext");
        kotlin.jvm.internal.l.g(dataSource, "dataSource");
        this.f32863b = fetchContext;
        this.f32864c = dataSource;
        this.f32865d = Integer.MIN_VALUE;
        dataSource.a(new a(this));
        this.f32690a.b(new b(this));
    }

    @Override // T4.InterfaceC2365o
    public final void a(int i10) {
        int i11 = this.f32865d;
        if (i11 != Integer.MIN_VALUE && i10 != i11) {
            throw new IllegalStateException(C1366x.d(new StringBuilder("Page size is already set to "), this.f32865d, '.').toString());
        }
        this.f32865d = i10;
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
    @Override // androidx.paging.b0
    public final Key b(d0<Key, Value> d0Var) {
        Key key;
        Value value;
        AbstractC2935h<Key, Value> abstractC2935h = this.f32864c;
        int i10 = c.f32868a[abstractC2935h.f32746a.ordinal()];
        List<b0.b.C0388b<Key, Value>> list = d0Var.f32706a;
        int i11 = 0;
        b0.b.C0388b<Key, Value> c0388b = null;
        Integer num = d0Var.f32707b;
        int i12 = d0Var.f32709d;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new p020ai.n();
                }
                if (num != null) {
                    int iIntValue = num.intValue();
                    List<b0.b.C0388b<Key, Value>> list2 = list;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        value = (Value) null;
                    } else {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            if (!((b0.b.C0388b) it.next()).f32697a.isEmpty()) {
                                int size = iIntValue - i12;
                                while (i11 < p042bi.o.s(list) && size > p042bi.o.s(list.get(i11).f32697a)) {
                                    size -= list.get(i11).f32697a.size();
                                    i11++;
                                }
                                Iterator<T> it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    b0.b.C0388b c0388b2 = (b0.b.C0388b) it2.next();
                                    if (!c0388b2.f32697a.isEmpty()) {
                                        ListIterator<b0.b.C0388b<Key, Value>> listIterator = list.listIterator(list.size());
                                        while (listIterator.hasPrevious()) {
                                            b0.b.C0388b<Key, Value> c0388bPrevious = listIterator.previous();
                                            if (!c0388bPrevious.f32697a.isEmpty()) {
                                                value = size < 0 ? (Value) p042bi.v.b0(c0388b2.f32697a) : (i11 != p042bi.o.s(list) || size <= p042bi.o.s(((b0.b.C0388b) p042bi.v.l0(list)).f32697a)) ? list.get(i11).f32697a.get(size) : (Value) p042bi.v.l0(c0388bPrevious.f32697a);
                                            }
                                        }
                                        throw new NoSuchElementException("List contains no element matching the predicate.");
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        value = (Value) null;
                    }
                    if (value != null) {
                        return (Key) abstractC2935h.b(value);
                    }
                }
            }
        } else if (num != null) {
            int iIntValue2 = num.intValue() - i12;
            int size2 = iIntValue2;
            for (int i13 = 0; i13 < p042bi.o.s(list) && size2 > p042bi.o.s(list.get(i13).f32697a); i13++) {
                size2 -= list.get(i13).f32697a.size();
            }
            List<b0.b.C0388b<Key, Value>> list3 = list;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it3 = list3.iterator();
                while (it3.hasNext()) {
                    if (!((b0.b.C0388b) it3.next()).f32697a.isEmpty()) {
                        int i14 = 0;
                        while (i14 < p042bi.o.s(list) && iIntValue2 > p042bi.o.s(list.get(i14).f32697a)) {
                            iIntValue2 -= list.get(i14).f32697a.size();
                            i14++;
                        }
                        if (iIntValue2 >= 0) {
                            c0388b = list.get(i14);
                            break;
                        }
                        c0388b = (b0.b.C0388b) p042bi.v.b0(list);
                        break;
                    }
                }
            }
            if (c0388b == null || (key = c0388b.f32698b) == null) {
                key = (Key) 0;
            }
            return (Key) Integer.valueOf(key.intValue() + size2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    @Override // androidx.paging.b0
    public final Object d(b0.a aVar, p150gi.c cVar) {
        T4.D d10;
        int i10;
        boolean z10 = aVar instanceof b0.a.c;
        if (z10) {
            d10 = T4.D.REFRESH;
        } else if (aVar instanceof b0.a.C0387a) {
            d10 = T4.D.APPEND;
        } else {
            if (!(aVar instanceof b0.a.b)) {
                throw new p020ai.n();
            }
            d10 = T4.D.PREPEND;
        }
        T4.D d11 = d10;
        if (this.f32865d == Integer.MIN_VALUE) {
            System.out.println((Object) "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould've been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106");
            if (z10) {
                int i11 = aVar.f32691a;
                if (i11 % 3 == 0) {
                    i10 = i11 / 3;
                } else {
                    i10 = aVar.f32691a;
                }
            } else {
                i10 = aVar.f32691a;
            }
            this.f32865d = i10;
        }
        return C1699g.f(this.f32863b, new C2949w(this, new AbstractC2935h.e(d11, aVar.a(), aVar.f32691a, aVar.f32692b, this.f32865d), aVar, null), cVar);
    }
}
