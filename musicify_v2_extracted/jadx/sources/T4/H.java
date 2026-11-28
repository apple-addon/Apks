package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H<T> implements p073d5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0<T> f20851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p073d5.b f20852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20857g;

    public H(g0<T> oldList, g0<T> newList, p073d5.b bVar) {
        kotlin.jvm.internal.l.g(oldList, "oldList");
        kotlin.jvm.internal.l.g(newList, "newList");
        this.f20851a = newList;
        this.f20852b = bVar;
        this.f20853c = oldList.f();
        this.f20854d = oldList.n();
        this.f20855e = oldList.d();
        this.f20856f = 1;
        this.f20857g = 1;
    }

    @Override // p073d5.b
    public final void a(int i10, int i11) {
        int i12 = this.f20855e;
        p073d5.b bVar = this.f20852b;
        if (i10 >= i12 && this.f20857g != 2) {
            int iMin = Math.min(i11, this.f20854d);
            if (iMin > 0) {
                this.f20857g = 3;
                bVar.d(this.f20853c + i10, iMin, r.PLACEHOLDER_TO_ITEM);
                this.f20854d -= iMin;
            }
            int i13 = i11 - iMin;
            if (i13 > 0) {
                bVar.a(i10 + iMin + this.f20853c, i13);
            }
        } else if (i10 <= 0 && this.f20856f != 2) {
            int iMin2 = Math.min(i11, this.f20853c);
            if (iMin2 > 0) {
                this.f20856f = 3;
                bVar.d((0 - iMin2) + this.f20853c, iMin2, r.PLACEHOLDER_TO_ITEM);
                this.f20853c -= iMin2;
            }
            int i14 = i11 - iMin2;
            if (i14 > 0) {
                bVar.a(this.f20853c, i14);
            }
        } else {
            bVar.a(i10 + this.f20853c, i11);
        }
        this.f20855e += i11;
    }

    @Override // p073d5.b
    public final void b(int i10, int i11) {
        int i12;
        int i13 = i10 + i11;
        int i14 = this.f20855e;
        p073d5.b bVar = this.f20852b;
        g0<T> g0Var = this.f20851a;
        if (i13 >= i14 && this.f20857g != 3) {
            int iMin = Math.min(g0Var.n() - this.f20854d, i11);
            i12 = iMin >= 0 ? iMin : 0;
            int i15 = i11 - i12;
            if (i12 > 0) {
                this.f20857g = 2;
                bVar.d(this.f20853c + i10, i12, r.ITEM_TO_PLACEHOLDER);
                this.f20854d += i12;
            }
            if (i15 > 0) {
                bVar.b(i10 + i12 + this.f20853c, i15);
            }
        } else if (i10 <= 0 && this.f20856f != 3) {
            int iMin2 = Math.min(g0Var.f() - this.f20853c, i11);
            i12 = iMin2 >= 0 ? iMin2 : 0;
            int i16 = i11 - i12;
            if (i16 > 0) {
                bVar.b(this.f20853c, i16);
            }
            if (i12 > 0) {
                this.f20856f = 2;
                bVar.d(this.f20853c, i12, r.ITEM_TO_PLACEHOLDER);
                this.f20853c += i12;
            }
        } else {
            bVar.b(i10 + this.f20853c, i11);
        }
        this.f20855e -= i11;
    }

    @Override // p073d5.b
    public final void d(int i10, int i11, Object obj) {
        this.f20852b.d(i10 + this.f20853c, i11, obj);
    }

    @Override // p073d5.b
    public final void e(int i10, int i11) {
        int i12 = this.f20853c;
        this.f20852b.e(i10 + i12, i11 + i12);
    }
}
