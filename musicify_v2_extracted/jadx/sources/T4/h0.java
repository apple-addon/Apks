package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends androidx.recyclerview.widget.m.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0<Object> f20993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0<Object> f20994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.m.e<Object> f20995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20997e;

    public h0(g0<Object> g0Var, g0<Object> g0Var2, androidx.recyclerview.widget.m.e<Object> eVar, int i10, int i11) {
        this.f20993a = g0Var;
        this.f20994b = g0Var2;
        this.f20995c = eVar;
        this.f20996d = i10;
        this.f20997e = i11;
    }

    @Override // androidx.recyclerview.widget.m.b
    public final boolean a(int i10, int i11) {
        Object item = this.f20993a.getItem(i10);
        Object item2 = this.f20994b.getItem(i11);
        if (item == item2) {
            return true;
        }
        return this.f20995c.a(item, item2);
    }

    @Override // androidx.recyclerview.widget.m.b
    public final boolean b(int i10, int i11) {
        Object item = this.f20993a.getItem(i10);
        Object item2 = this.f20994b.getItem(i11);
        if (item == item2) {
            return true;
        }
        return this.f20995c.b(item, item2);
    }

    @Override // androidx.recyclerview.widget.m.b
    public final Object c(int i10, int i11) {
        Object item = this.f20993a.getItem(i10);
        Object item2 = this.f20994b.getItem(i11);
        return item == item2 ? Boolean.TRUE : this.f20995c.c(item, item2);
    }

    @Override // androidx.recyclerview.widget.m.b
    public final int d() {
        return this.f20997e;
    }

    @Override // androidx.recyclerview.widget.m.b
    public final int e() {
        return this.f20996d;
    }
}
