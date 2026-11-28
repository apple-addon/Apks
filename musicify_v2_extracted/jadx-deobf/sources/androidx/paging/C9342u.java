package androidx.paging;

import ai.C8537n;
import ai.InterfaceC8529f;
import bi.C10076o;
import bi.C10083v;
import gi.AbstractC18775c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19977h;
import p195J3.C2533x;
import p292Nj.C4101g;
import p402T4.EnumC6285D;
import p402T4.InterfaceC6335o;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.paging.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9342u<Key, Value> extends AbstractC9309b0<Key, Value> implements InterfaceC6335o {

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e f33363b;

    /* JADX INFO: renamed from: c */
    public final AbstractC9320h<Key, Value> f33364c;

    /* JADX INFO: renamed from: d */
    public int f33365d;

    /* JADX INFO: renamed from: androidx.paging.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a implements AbstractC9320h.c, InterfaceC19977h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C9342u<Key, Value> f33366a;

        public a(C9342u<Key, Value> c9342u) {
            this.f33366a = c9342u;
        }

        @Override // androidx.paging.AbstractC9320h.c
        /* JADX INFO: renamed from: a */
        public final void mo13207a() {
            this.f33366a.m13193c();
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof AbstractC9320h.c) && (obj instanceof InterfaceC19977h)) {
                return getFunctionDelegate().equals(((InterfaceC19977h) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.InterfaceC19977h
        public final InterfaceC8529f<?> getFunctionDelegate() {
            return new C19980k(0, this.f33366a, C9342u.class, "invalidate", "invalidate()V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* JADX INFO: renamed from: androidx.paging.u$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C9342u<Key, Value> f33367a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C9342u<Key, Value> c9342u) {
            super(0);
            this.f33367a = c9342u;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C9342u<Key, Value> c9342u = this.f33367a;
            c9342u.f33364c.mo13206f(new C9343v(c9342u));
            c9342u.f33364c.mo13204c();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.u$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33368a;

        static {
            int[] iArr = new int[AbstractC9320h.d.values().length];
            try {
                iArr[AbstractC9320h.d.POSITIONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC9320h.d.PAGE_KEYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC9320h.d.ITEM_KEYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33368a = iArr;
        }
    }

    public C9342u(InterfaceC18310e fetchContext, AbstractC9320h<Key, Value> dataSource) {
        C19981l.m26525g(fetchContext, "fetchContext");
        C19981l.m26525g(dataSource, "dataSource");
        this.f33363b = fetchContext;
        this.f33364c = dataSource;
        this.f33365d = Integer.MIN_VALUE;
        dataSource.mo13203a(new a(this));
        this.f33187a.m8621b(new b(this));
    }

    @Override // p402T4.InterfaceC6335o
    /* JADX INFO: renamed from: a */
    public final void mo8640a(int i10) {
        int i11 = this.f33365d;
        if (i11 != Integer.MIN_VALUE && i10 != i11) {
            throw new IllegalStateException(C2533x.m4043d(new StringBuilder("Page size is already set to "), this.f33365d, '.').toString());
        }
        this.f33365d = i10;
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
    @Override // androidx.paging.AbstractC9309b0
    /* JADX INFO: renamed from: b */
    public final Key mo1457b(C9313d0<Key, Value> c9313d0) {
        Key key;
        Value value;
        AbstractC9320h<Key, Value> abstractC9320h = this.f33364c;
        int i10 = c.f33368a[abstractC9320h.f33244a.ordinal()];
        List<AbstractC9309b0.b.C26106b<Key, Value>> list = c9313d0.f33203a;
        int i11 = 0;
        AbstractC9309b0.b.C26106b<Key, Value> c26106b = null;
        Integer num = c9313d0.f33204b;
        int i12 = c9313d0.f33206d;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new C8537n();
                }
                if (num != null) {
                    int iIntValue = num.intValue();
                    List<AbstractC9309b0.b.C26106b<Key, Value>> list2 = list;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        value = (Value) null;
                    } else {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            if (!((AbstractC9309b0.b.C26106b) it.next()).f33194a.isEmpty()) {
                                int size = iIntValue - i12;
                                while (i11 < C10076o.m14389s(list) && size > C10076o.m14389s(list.get(i11).f33194a)) {
                                    size -= list.get(i11).f33194a.size();
                                    i11++;
                                }
                                Iterator<T> it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    AbstractC9309b0.b.C26106b c26106b2 = (AbstractC9309b0.b.C26106b) it2.next();
                                    if (!c26106b2.f33194a.isEmpty()) {
                                        ListIterator<AbstractC9309b0.b.C26106b<Key, Value>> listIterator = list.listIterator(list.size());
                                        while (listIterator.hasPrevious()) {
                                            AbstractC9309b0.b.C26106b<Key, Value> c26106bPrevious = listIterator.previous();
                                            if (!c26106bPrevious.f33194a.isEmpty()) {
                                                value = size < 0 ? (Value) C10083v.m14446b0(c26106b2.f33194a) : (i11 != C10076o.m14389s(list) || size <= C10076o.m14389s(((AbstractC9309b0.b.C26106b) C10083v.m14456l0(list)).f33194a)) ? list.get(i11).f33194a.get(size) : (Value) C10083v.m14456l0(c26106bPrevious.f33194a);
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
                        return (Key) abstractC9320h.mo13147b(value);
                    }
                }
            }
        } else if (num != null) {
            int iIntValue2 = num.intValue() - i12;
            int size2 = iIntValue2;
            for (int i13 = 0; i13 < C10076o.m14389s(list) && size2 > C10076o.m14389s(list.get(i13).f33194a); i13++) {
                size2 -= list.get(i13).f33194a.size();
            }
            List<AbstractC9309b0.b.C26106b<Key, Value>> list3 = list;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator<T> it3 = list3.iterator();
                while (it3.hasNext()) {
                    if (!((AbstractC9309b0.b.C26106b) it3.next()).f33194a.isEmpty()) {
                        int i14 = 0;
                        while (i14 < C10076o.m14389s(list) && iIntValue2 > C10076o.m14389s(list.get(i14).f33194a)) {
                            iIntValue2 -= list.get(i14).f33194a.size();
                            i14++;
                        }
                        if (iIntValue2 >= 0) {
                            c26106b = list.get(i14);
                            break;
                        }
                        c26106b = (AbstractC9309b0.b.C26106b) C10083v.m14446b0(list);
                        break;
                    }
                }
            }
            if (c26106b == null || (key = c26106b.f33195b) == null) {
                key = (Key) 0;
            }
            return (Key) Integer.valueOf(key.intValue() + size2);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    @Override // androidx.paging.AbstractC9309b0
    /* JADX INFO: renamed from: d */
    public final Object mo1458d(AbstractC9309b0.a aVar, AbstractC18775c abstractC18775c) {
        EnumC6285D enumC6285D;
        int i10;
        boolean z10 = aVar instanceof AbstractC9309b0.a.c;
        if (z10) {
            enumC6285D = EnumC6285D.REFRESH;
        } else if (aVar instanceof AbstractC9309b0.a.C26105a) {
            enumC6285D = EnumC6285D.APPEND;
        } else {
            if (!(aVar instanceof AbstractC9309b0.a.b)) {
                throw new C8537n();
            }
            enumC6285D = EnumC6285D.PREPEND;
        }
        EnumC6285D enumC6285D2 = enumC6285D;
        if (this.f33365d == Integer.MIN_VALUE) {
            System.out.println((Object) "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould've been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106");
            if (z10) {
                int i11 = aVar.f33188a;
                if (i11 % 3 == 0) {
                    i10 = i11 / 3;
                } else {
                    i10 = aVar.f33188a;
                }
            } else {
                i10 = aVar.f33188a;
            }
            this.f33365d = i10;
        }
        return C4101g.m6224f(this.f33363b, new C9344w(this, new AbstractC9320h.e(enumC6285D2, aVar.mo13194a(), aVar.f33188a, aVar.f33189b, this.f33365d), aVar, null), abstractC18775c);
    }
}
