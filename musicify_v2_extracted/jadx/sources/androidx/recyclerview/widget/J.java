package androidx.recyclerview.widget;

import F.C1112u;
import F.C1113v;
import F.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0<RecyclerView.D, a> f33079a = new b0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1112u<RecyclerView.D> f33080b = new C1112u<>();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final p448w2.c f33081d = new p448w2.c(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.k.b f33083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public RecyclerView.k.b f33084c;

        public static a a() {
            a aVar = (a) f33081d.a();
            return aVar == null ? new a() : aVar;
        }
    }

    public final void a(RecyclerView.D d10, RecyclerView.k.b bVar) {
        b0<RecyclerView.D, a> b0Var = this.f33079a;
        a aVarA = b0Var.get(d10);
        if (aVarA == null) {
            aVarA = a.a();
            b0Var.put(d10, aVarA);
        }
        aVarA.f33084c = bVar;
        aVarA.f33082a |= 8;
    }

    public final RecyclerView.k.b b(RecyclerView.D d10, int i10) {
        a aVarL;
        RecyclerView.k.b bVar;
        b0<RecyclerView.D, a> b0Var = this.f33079a;
        int iD = b0Var.d(d10);
        if (iD >= 0 && (aVarL = b0Var.l(iD)) != null) {
            int i11 = aVarL.f33082a;
            if ((i11 & i10) != 0) {
                int i12 = i11 & (~i10);
                aVarL.f33082a = i12;
                if (i10 == 4) {
                    bVar = aVarL.f33083b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVarL.f33084c;
                }
                if ((i12 & 12) == 0) {
                    b0Var.j(iD);
                    aVarL.f33082a = 0;
                    aVarL.f33083b = null;
                    aVarL.f33084c = null;
                    a.f33081d.b(aVarL);
                }
                return bVar;
            }
        }
        return null;
    }

    public final void c(RecyclerView.D d10) {
        a aVar = this.f33079a.get(d10);
        if (aVar == null) {
            return;
        }
        aVar.f33082a &= -2;
    }

    public final void d(RecyclerView.D d10) {
        C1112u<RecyclerView.D> c1112u = this.f33080b;
        for (int iK = c1112u.k() - 1; iK >= 0; iK--) {
            if (d10 == c1112u.l(iK)) {
                Object[] objArr = c1112u.f3676c;
                Object obj = objArr[iK];
                Object obj2 = C1113v.f3678a;
                if (obj == obj2) {
                    break;
                }
                objArr[iK] = obj2;
                c1112u.f3674a = true;
                break;
            }
        }
        a aVarRemove = this.f33079a.remove(d10);
        if (aVarRemove != null) {
            aVarRemove.f33082a = 0;
            aVarRemove.f33083b = null;
            aVarRemove.f33084c = null;
            a.f33081d.b(aVarRemove);
        }
    }
}
