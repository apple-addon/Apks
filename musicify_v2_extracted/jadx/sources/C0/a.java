package C0;

import D0.c;
import java.util.List;
import p042bi.AbstractC3139c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a<E> extends AbstractC3139c<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1556c;

    public a(c cVar, int i10, int i11) {
        this.f1554a = cVar;
        this.f1555b = i10;
        p423ue.a.f(i10, i11, cVar.d());
        this.f1556c = i11 - i10;
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f1556c;
    }

    @Override // java.util.List
    public final E get(int i10) {
        p423ue.a.c(i10, this.f1556c);
        return this.f1554a.get(this.f1555b + i10);
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final List subList(int i10, int i11) {
        p423ue.a.f(i10, i11, this.f1556c);
        int i12 = this.f1555b;
        return new a(this.f1554a, i10 + i12, i12 + i11);
    }
}
