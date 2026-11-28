package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1271w0<T, V extends AbstractC1262s> implements InterfaceC1241h<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1<V> f6915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S0<T, V> f6916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f6917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T f6918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V f6919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V f6920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final V f6921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public V f6923i;

    public C1271w0() {
        throw null;
    }

    public C1271w0(InterfaceC1249l<T> interfaceC1249l, S0<T, V> s10, T t9, T t10, V v9) {
        this.f6915a = interfaceC1249l.a(s10);
        this.f6916b = s10;
        this.f6917c = t10;
        this.f6918d = t9;
        this.f6919e = s10.a().invoke(t9);
        this.f6920f = s10.a().invoke(t10);
        this.f6921g = v9 != null ? (V) Gj.r.e(v9) : (V) s10.a().invoke(t9).c();
        this.f6922h = -1L;
    }

    @Override // I.InterfaceC1241h
    public final boolean a() {
        return this.f6915a.a();
    }

    @Override // I.InterfaceC1241h
    public final V b(long j10) {
        if (!c(j10)) {
            return (V) this.f6915a.i(j10, this.f6919e, this.f6920f, this.f6921g);
        }
        V v9 = this.f6923i;
        if (v9 != null) {
            return v9;
        }
        V v10 = (V) this.f6915a.d(this.f6919e, this.f6920f, this.f6921g);
        this.f6923i = v10;
        return v10;
    }

    @Override // I.InterfaceC1241h
    public final long d() {
        if (this.f6922h < 0) {
            this.f6922h = this.f6915a.b(this.f6919e, this.f6920f, this.f6921g);
        }
        return this.f6922h;
    }

    @Override // I.InterfaceC1241h
    public final S0<T, V> e() {
        return this.f6916b;
    }

    @Override // I.InterfaceC1241h
    public final T f(long j10) {
        if (c(j10)) {
            return this.f6917c;
        }
        AbstractC1262s abstractC1262sH = this.f6915a.h(j10, this.f6919e, this.f6920f, this.f6921g);
        int iB = abstractC1262sH.b();
        for (int i10 = 0; i10 < iB; i10++) {
            if (Float.isNaN(abstractC1262sH.a(i10))) {
                C1240g0.b("AnimationVector cannot contain a NaN. " + abstractC1262sH + ". Animation: " + this + ", playTimeNanos: " + j10);
            }
        }
        return (T) this.f6916b.b().invoke(abstractC1262sH);
    }

    @Override // I.InterfaceC1241h
    public final T g() {
        return this.f6917c;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f6918d + " -> " + this.f6917c + ",initial velocity: " + this.f6921g + ", duration: " + (d() / 1000000) + " ms,animationSpec: " + this.f6915a;
    }
}
