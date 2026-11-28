package p252m1;

import J3.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B0 implements A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T0 f64821b = new T0(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f64822c = new r(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T0 f64823d = new T0(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f64824e = new r(null);

    public B0(String str) {
        this.f64820a = str;
    }

    @Override // p252m1.A0
    public final T0 a() {
        return this.f64821b;
    }

    @Override // p252m1.A0
    public final r b() {
        return this.f64822c;
    }

    @Override // p252m1.A0
    public final r c() {
        return this.f64824e;
    }

    @Override // p252m1.A0
    public final T0 d() {
        return this.f64823d;
    }

    public final String toString() {
        String str = this.f64820a;
        return str != null ? J.c(')', "RectRulers(", str) : super.toString();
    }
}
