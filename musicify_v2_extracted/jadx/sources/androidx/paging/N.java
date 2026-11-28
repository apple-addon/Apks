package androidx.paging;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T4.b0 f32581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f32582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f32583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Pj.c f32589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Pj.c f32590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f32591k;
    public final B l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Zj.c f32592a = Zj.d.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final N<Key, Value> f32593b;

        public a(T4.b0 b0Var) {
            this.f32593b = new N<>(b0Var);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32594a;

        static {
            int[] iArr = new int[T4.D.values().length];
            try {
                iArr[T4.D.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T4.D.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[T4.D.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32594a = iArr;
        }
    }

    public N(T4.b0 b0Var) {
        this.f32581a = b0Var;
        ArrayList arrayList = new ArrayList();
        this.f32582b = arrayList;
        this.f32583c = arrayList;
        this.f32589i = Pj.k.a(-1, 6, null);
        this.f32590j = Pj.k.a(-1, 6, null);
        this.f32591k = new LinkedHashMap();
        B b10 = new B();
        b10.b(T4.D.REFRESH, AbstractC2950x.b.f32875b);
        this.l = b10;
    }

    public final d0<Key, Value> a(o0.a aVar) {
        Integer numValueOf;
        int size;
        int i10;
        ArrayList arrayList = this.f32583c;
        List listM0 = p042bi.v.M0(arrayList);
        T4.b0 b0Var = this.f32581a;
        if (aVar != null) {
            int iD = d();
            int i11 = -this.f32584d;
            int iS = p042bi.o.s(arrayList) - this.f32584d;
            int i12 = i11;
            while (true) {
                size = b0Var.f20932a;
                i10 = aVar.f32835e;
                if (i12 >= i10) {
                    break;
                }
                if (i12 <= iS) {
                    size = ((b0.b.C0388b) arrayList.get(this.f32584d + i12)).f32697a.size();
                }
                iD += size;
                i12++;
            }
            int i13 = iD + aVar.f32836f;
            if (i10 < i11) {
                i13 -= size;
            }
            numValueOf = Integer.valueOf(i13);
        } else {
            numValueOf = null;
        }
        return new d0<>(listM0, numValueOf, b0Var, d());
    }

    public final void b(C.a<Value> aVar) {
        int iB = aVar.b();
        ArrayList arrayList = this.f32583c;
        if (iB > arrayList.size()) {
            throw new IllegalStateException(("invalid drop count. have " + arrayList.size() + " but wanted to drop " + aVar.b()).toString());
        }
        LinkedHashMap linkedHashMap = this.f32591k;
        T4.D d10 = aVar.f32453a;
        linkedHashMap.remove(d10);
        this.l.b(d10, AbstractC2950x.c.f32877c);
        int i10 = b.f32594a[d10.ordinal()];
        ArrayList arrayList2 = this.f32582b;
        int i11 = aVar.f32456d;
        if (i10 == 2) {
            int iB2 = aVar.b();
            for (int i12 = 0; i12 < iB2; i12++) {
                arrayList2.remove(0);
            }
            this.f32584d -= aVar.b();
            this.f32585e = i11 != Integer.MIN_VALUE ? i11 : 0;
            int i13 = this.f32587g + 1;
            this.f32587g = i13;
            this.f32589i.e(Integer.valueOf(i13));
            return;
        }
        if (i10 != 3) {
            throw new IllegalArgumentException("cannot drop " + d10);
        }
        int iB3 = aVar.b();
        for (int i14 = 0; i14 < iB3; i14++) {
            arrayList2.remove(arrayList.size() - 1);
        }
        this.f32586f = i11 != Integer.MIN_VALUE ? i11 : 0;
        int i15 = this.f32588h + 1;
        this.f32588h = i15;
        this.f32590j.e(Integer.valueOf(i15));
    }

    public final C.a<Value> c(T4.D loadType, o0 hint) {
        kotlin.jvm.internal.l.g(loadType, "loadType");
        kotlin.jvm.internal.l.g(hint, "hint");
        T4.b0 b0Var = this.f32581a;
        int i10 = b0Var.f20936e;
        if (i10 == Integer.MAX_VALUE) {
            return null;
        }
        ArrayList arrayList = this.f32583c;
        if (arrayList.size() <= 2) {
            return null;
        }
        Iterator it = arrayList.iterator();
        int iD = 0;
        int size = 0;
        while (it.hasNext()) {
            size += ((b0.b.C0388b) it.next()).f32697a.size();
        }
        if (size <= i10) {
            return null;
        }
        if (loadType == T4.D.REFRESH) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + loadType).toString());
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < arrayList.size()) {
            Iterator it2 = arrayList.iterator();
            int size2 = 0;
            while (it2.hasNext()) {
                size2 += ((b0.b.C0388b) it2.next()).f32697a.size();
            }
            if (size2 - i12 <= i10) {
                break;
            }
            int[] iArr = b.f32594a;
            int size3 = iArr[loadType.ordinal()] == 2 ? ((b0.b.C0388b) arrayList.get(i11)).f32697a.size() : ((b0.b.C0388b) arrayList.get(p042bi.o.s(arrayList) - i11)).f32697a.size();
            if (((iArr[loadType.ordinal()] == 2 ? hint.f32831a : hint.f32832b) - i12) - size3 < b0Var.f20933b) {
                break;
            }
            i12 += size3;
            i11++;
        }
        if (i11 == 0) {
            return null;
        }
        int[] iArr2 = b.f32594a;
        int iS = iArr2[loadType.ordinal()] == 2 ? -this.f32584d : (p042bi.o.s(arrayList) - this.f32584d) - (i11 - 1);
        int iS2 = iArr2[loadType.ordinal()] == 2 ? (i11 - 1) - this.f32584d : p042bi.o.s(arrayList) - this.f32584d;
        if (b0Var.f20934c) {
            if (loadType == T4.D.PREPEND) {
                iD = d() + i12;
            } else {
                iD = (b0Var.f20934c ? this.f32586f : 0) + i12;
            }
        }
        return new C.a<>(loadType, iS, iS2, iD);
    }

    public final int d() {
        if (this.f32581a.f20934c) {
            return this.f32585e;
        }
        return 0;
    }

    public final boolean e(int i10, T4.D loadType, b0.b.C0388b<Key, Value> page) {
        kotlin.jvm.internal.l.g(loadType, "loadType");
        kotlin.jvm.internal.l.g(page, "page");
        int i11 = b.f32594a[loadType.ordinal()];
        ArrayList arrayList = this.f32582b;
        ArrayList arrayList2 = this.f32583c;
        int i12 = page.f32700d;
        int i13 = page.f32701e;
        if (i11 == 1) {
            if (!arrayList2.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls");
            }
            if (i10 != 0) {
                throw new IllegalStateException("init loadId must be the initial value, 0");
            }
            arrayList.add(page);
            this.f32584d = 0;
            if (i13 == Integer.MIN_VALUE) {
                i13 = 0;
            }
            this.f32586f = i13;
            this.f32585e = i12 != Integer.MIN_VALUE ? i12 : 0;
            return true;
        }
        LinkedHashMap linkedHashMap = this.f32591k;
        List<Value> list = page.f32697a;
        if (i11 != 2) {
            if (i11 != 3) {
                return true;
            }
            if (arrayList2.isEmpty()) {
                throw new IllegalStateException("should've received an init before append");
            }
            if (i10 == this.f32588h) {
                arrayList.add(page);
                if (i13 == Integer.MIN_VALUE) {
                    int size = (this.f32581a.f20934c ? this.f32586f : 0) - list.size();
                    i13 = size < 0 ? 0 : size;
                }
                this.f32586f = i13 != Integer.MIN_VALUE ? i13 : 0;
                linkedHashMap.remove(T4.D.APPEND);
                return true;
            }
        } else {
            if (arrayList2.isEmpty()) {
                throw new IllegalStateException("should've received an init before prepend");
            }
            if (i10 == this.f32587g) {
                arrayList.add(0, page);
                this.f32584d++;
                if (i12 == Integer.MIN_VALUE) {
                    int iD = d() - list.size();
                    i12 = iD < 0 ? 0 : iD;
                }
                this.f32585e = i12 != Integer.MIN_VALUE ? i12 : 0;
                linkedHashMap.remove(T4.D.PREPEND);
                return true;
            }
        }
        return false;
    }

    public final C.b f(T4.D loadType, b0.b.C0388b c0388b) {
        int size;
        kotlin.jvm.internal.l.g(c0388b, "<this>");
        kotlin.jvm.internal.l.g(loadType, "loadType");
        int[] iArr = b.f32594a;
        int i10 = iArr[loadType.ordinal()];
        if (i10 == 1) {
            size = 0;
        } else if (i10 == 2) {
            size = 0 - this.f32584d;
        } else {
            if (i10 != 3) {
                throw new p020ai.n();
            }
            size = (this.f32583c.size() - this.f32584d) - 1;
        }
        List listL = Bd.c.l(new n0(size, c0388b.f32697a));
        int i11 = iArr[loadType.ordinal()];
        B b10 = this.l;
        T4.b0 b0Var = this.f32581a;
        if (i11 == 1) {
            C.b<Object> bVar = C.b.f32458g;
            return new C.b(T4.D.REFRESH, listL, d(), b0Var.f20934c ? this.f32586f : 0, b10.d(), null);
        }
        if (i11 == 2) {
            C.b<Object> bVar2 = C.b.f32458g;
            return new C.b(T4.D.PREPEND, listL, d(), -1, b10.d(), null);
        }
        if (i11 != 3) {
            throw new p020ai.n();
        }
        C.b<Object> bVar3 = C.b.f32458g;
        return new C.b(T4.D.APPEND, listL, -1, b0Var.f20934c ? this.f32586f : 0, b10.d(), null);
    }
}
