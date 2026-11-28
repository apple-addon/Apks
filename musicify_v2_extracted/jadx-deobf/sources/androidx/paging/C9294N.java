package androidx.paging;

import ai.C8537n;
import bi.C10076o;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p402T4.C6310b0;
import p402T4.EnumC6285D;
import p537Zj.C8348c;
import p537Zj.C8349d;

/* JADX INFO: renamed from: androidx.paging.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9294N<Key, Value> {

    /* JADX INFO: renamed from: a */
    public final C6310b0 f33076a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f33077b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f33078c;

    /* JADX INFO: renamed from: d */
    public int f33079d;

    /* JADX INFO: renamed from: e */
    public int f33080e;

    /* JADX INFO: renamed from: f */
    public int f33081f;

    /* JADX INFO: renamed from: g */
    public int f33082g;

    /* JADX INFO: renamed from: h */
    public int f33083h;

    /* JADX INFO: renamed from: i */
    public final C4677c f33084i;

    /* JADX INFO: renamed from: j */
    public final C4677c f33085j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashMap f33086k;

    /* JADX INFO: renamed from: l */
    public final C9280B f33087l;

    /* JADX INFO: renamed from: androidx.paging.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Key, Value> {

        /* JADX INFO: renamed from: a */
        public final C8348c f33088a = C8349d.m10877a();

        /* JADX INFO: renamed from: b */
        public final C9294N<Key, Value> f33089b;

        public a(C6310b0 c6310b0) {
            this.f33089b = new C9294N<>(c6310b0);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.N$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33090a;

        static {
            int[] iArr = new int[EnumC6285D.values().length];
            try {
                iArr[EnumC6285D.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6285D.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6285D.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33090a = iArr;
        }
    }

    public C9294N(C6310b0 c6310b0) {
        this.f33076a = c6310b0;
        ArrayList arrayList = new ArrayList();
        this.f33077b = arrayList;
        this.f33078c = arrayList;
        this.f33084i = C4685k.m6971a(-1, 6, null);
        this.f33085j = C4685k.m6971a(-1, 6, null);
        this.f33086k = new LinkedHashMap();
        C9280B c9280b = new C9280B();
        c9280b.m13121b(EnumC6285D.REFRESH, AbstractC9345x.b.f33375b);
        this.f33087l = c9280b;
    }

    /* JADX INFO: renamed from: a */
    public final C9313d0<Key, Value> m13141a(AbstractC9335o0.a aVar) {
        Integer numValueOf;
        int size;
        int i10;
        ArrayList arrayList = this.f33078c;
        List listM14426M0 = C10083v.m14426M0(arrayList);
        C6310b0 c6310b0 = this.f33076a;
        if (aVar != null) {
            int iM13144d = m13144d();
            int i11 = -this.f33079d;
            int iM14389s = C10076o.m14389s(arrayList) - this.f33079d;
            int i12 = i11;
            while (true) {
                size = c6310b0.f21196a;
                i10 = aVar.f33335e;
                if (i12 >= i10) {
                    break;
                }
                if (i12 <= iM14389s) {
                    size = ((AbstractC9309b0.b.C26106b) arrayList.get(this.f33079d + i12)).f33194a.size();
                }
                iM13144d += size;
                i12++;
            }
            int i13 = iM13144d + aVar.f33336f;
            if (i10 < i11) {
                i13 -= size;
            }
            numValueOf = Integer.valueOf(i13);
        } else {
            numValueOf = null;
        }
        return new C9313d0<>(listM14426M0, numValueOf, c6310b0, m13144d());
    }

    /* JADX INFO: renamed from: b */
    public final void m13142b(AbstractC9281C.a<Value> aVar) {
        int iM13125b = aVar.m13125b();
        ArrayList arrayList = this.f33078c;
        if (iM13125b > arrayList.size()) {
            throw new IllegalStateException(("invalid drop count. have " + arrayList.size() + " but wanted to drop " + aVar.m13125b()).toString());
        }
        LinkedHashMap linkedHashMap = this.f33086k;
        EnumC6285D enumC6285D = aVar.f32946a;
        linkedHashMap.remove(enumC6285D);
        this.f33087l.m13121b(enumC6285D, AbstractC9345x.c.f33377c);
        int i10 = b.f33090a[enumC6285D.ordinal()];
        ArrayList arrayList2 = this.f33077b;
        int i11 = aVar.f32949d;
        if (i10 == 2) {
            int iM13125b2 = aVar.m13125b();
            for (int i12 = 0; i12 < iM13125b2; i12++) {
                arrayList2.remove(0);
            }
            this.f33079d -= aVar.m13125b();
            this.f33080e = i11 != Integer.MIN_VALUE ? i11 : 0;
            int i13 = this.f33082g + 1;
            this.f33082g = i13;
            this.f33084i.mo6950e(Integer.valueOf(i13));
            return;
        }
        if (i10 != 3) {
            throw new IllegalArgumentException("cannot drop " + enumC6285D);
        }
        int iM13125b3 = aVar.m13125b();
        for (int i14 = 0; i14 < iM13125b3; i14++) {
            arrayList2.remove(arrayList.size() - 1);
        }
        this.f33081f = i11 != Integer.MIN_VALUE ? i11 : 0;
        int i15 = this.f33083h + 1;
        this.f33083h = i15;
        this.f33085j.mo6950e(Integer.valueOf(i15));
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC9281C.a<Value> m13143c(EnumC6285D loadType, AbstractC9335o0 hint) {
        C19981l.m26525g(loadType, "loadType");
        C19981l.m26525g(hint, "hint");
        C6310b0 c6310b0 = this.f33076a;
        int i10 = c6310b0.f21200e;
        if (i10 == Integer.MAX_VALUE) {
            return null;
        }
        ArrayList arrayList = this.f33078c;
        if (arrayList.size() <= 2) {
            return null;
        }
        Iterator it = arrayList.iterator();
        int iM13144d = 0;
        int size = 0;
        while (it.hasNext()) {
            size += ((AbstractC9309b0.b.C26106b) it.next()).f33194a.size();
        }
        if (size <= i10) {
            return null;
        }
        if (loadType == EnumC6285D.REFRESH) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + loadType).toString());
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < arrayList.size()) {
            Iterator it2 = arrayList.iterator();
            int size2 = 0;
            while (it2.hasNext()) {
                size2 += ((AbstractC9309b0.b.C26106b) it2.next()).f33194a.size();
            }
            if (size2 - i12 <= i10) {
                break;
            }
            int[] iArr = b.f33090a;
            int size3 = iArr[loadType.ordinal()] == 2 ? ((AbstractC9309b0.b.C26106b) arrayList.get(i11)).f33194a.size() : ((AbstractC9309b0.b.C26106b) arrayList.get(C10076o.m14389s(arrayList) - i11)).f33194a.size();
            if (((iArr[loadType.ordinal()] == 2 ? hint.f33331a : hint.f33332b) - i12) - size3 < c6310b0.f21197b) {
                break;
            }
            i12 += size3;
            i11++;
        }
        if (i11 == 0) {
            return null;
        }
        int[] iArr2 = b.f33090a;
        int iM14389s = iArr2[loadType.ordinal()] == 2 ? -this.f33079d : (C10076o.m14389s(arrayList) - this.f33079d) - (i11 - 1);
        int iM14389s2 = iArr2[loadType.ordinal()] == 2 ? (i11 - 1) - this.f33079d : C10076o.m14389s(arrayList) - this.f33079d;
        if (c6310b0.f21198c) {
            if (loadType == EnumC6285D.PREPEND) {
                iM13144d = m13144d() + i12;
            } else {
                iM13144d = (c6310b0.f21198c ? this.f33081f : 0) + i12;
            }
        }
        return new AbstractC9281C.a<>(loadType, iM14389s, iM14389s2, iM13144d);
    }

    /* JADX INFO: renamed from: d */
    public final int m13144d() {
        if (this.f33076a.f21198c) {
            return this.f33080e;
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m13145e(int i10, EnumC6285D loadType, AbstractC9309b0.b.C26106b<Key, Value> page) {
        C19981l.m26525g(loadType, "loadType");
        C19981l.m26525g(page, "page");
        int i11 = b.f33090a[loadType.ordinal()];
        ArrayList arrayList = this.f33077b;
        ArrayList arrayList2 = this.f33078c;
        int i12 = page.f33197d;
        int i13 = page.f33198e;
        if (i11 == 1) {
            if (!arrayList2.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls");
            }
            if (i10 != 0) {
                throw new IllegalStateException("init loadId must be the initial value, 0");
            }
            arrayList.add(page);
            this.f33079d = 0;
            if (i13 == Integer.MIN_VALUE) {
                i13 = 0;
            }
            this.f33081f = i13;
            this.f33080e = i12 != Integer.MIN_VALUE ? i12 : 0;
            return true;
        }
        LinkedHashMap linkedHashMap = this.f33086k;
        List<Value> list = page.f33194a;
        if (i11 != 2) {
            if (i11 != 3) {
                return true;
            }
            if (arrayList2.isEmpty()) {
                throw new IllegalStateException("should've received an init before append");
            }
            if (i10 == this.f33083h) {
                arrayList.add(page);
                if (i13 == Integer.MIN_VALUE) {
                    int size = (this.f33076a.f21198c ? this.f33081f : 0) - list.size();
                    i13 = size < 0 ? 0 : size;
                }
                this.f33081f = i13 != Integer.MIN_VALUE ? i13 : 0;
                linkedHashMap.remove(EnumC6285D.APPEND);
                return true;
            }
        } else {
            if (arrayList2.isEmpty()) {
                throw new IllegalStateException("should've received an init before prepend");
            }
            if (i10 == this.f33082g) {
                arrayList.add(0, page);
                this.f33079d++;
                if (i12 == Integer.MIN_VALUE) {
                    int iM13144d = m13144d() - list.size();
                    i12 = iM13144d < 0 ? 0 : iM13144d;
                }
                this.f33080e = i12 != Integer.MIN_VALUE ? i12 : 0;
                linkedHashMap.remove(EnumC6285D.PREPEND);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC9281C.b m13146f(EnumC6285D loadType, AbstractC9309b0.b.C26106b c26106b) {
        int size;
        C19981l.m26525g(c26106b, "<this>");
        C19981l.m26525g(loadType, "loadType");
        int[] iArr = b.f33090a;
        int i10 = iArr[loadType.ordinal()];
        if (i10 == 1) {
            size = 0;
        } else if (i10 == 2) {
            size = 0 - this.f33079d;
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            size = (this.f33078c.size() - this.f33079d) - 1;
        }
        List listM568l = C0354c.m568l(new C9333n0(size, c26106b.f33194a));
        int i11 = iArr[loadType.ordinal()];
        C9280B c9280b = this.f33087l;
        C6310b0 c6310b0 = this.f33076a;
        if (i11 == 1) {
            AbstractC9281C.b<Object> bVar = AbstractC9281C.b.f32951g;
            return new AbstractC9281C.b(EnumC6285D.REFRESH, listM568l, m13144d(), c6310b0.f21198c ? this.f33081f : 0, c9280b.m13123d(), null);
        }
        if (i11 == 2) {
            AbstractC9281C.b<Object> bVar2 = AbstractC9281C.b.f32951g;
            return new AbstractC9281C.b(EnumC6285D.PREPEND, listM568l, m13144d(), -1, c9280b.m13123d(), null);
        }
        if (i11 != 3) {
            throw new C8537n();
        }
        AbstractC9281C.b<Object> bVar3 = AbstractC9281C.b.f32951g;
        return new AbstractC9281C.b(EnumC6285D.APPEND, listM568l, -1, c6310b0.f21198c ? this.f33081f : 0, c9280b.m13123d(), null);
    }
}
