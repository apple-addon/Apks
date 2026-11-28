package p170I;

import p149Gj.C1727r;
import p170I.AbstractC2146s;

/* JADX INFO: renamed from: I.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2159w0<T, V extends AbstractC2146s> implements InterfaceC2113h<T, V> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2121j1<V> f6983a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2077S0<T, V> f6984b;

    /* JADX INFO: renamed from: c */
    public final T f6985c;

    /* JADX INFO: renamed from: d */
    public final T f6986d;

    /* JADX INFO: renamed from: e */
    public final V f6987e;

    /* JADX INFO: renamed from: f */
    public final V f6988f;

    /* JADX INFO: renamed from: g */
    public final V f6989g;

    /* JADX INFO: renamed from: h */
    public long f6990h;

    /* JADX INFO: renamed from: i */
    public V f6991i;

    public C2159w0() {
        throw null;
    }

    public C2159w0(InterfaceC2125l<T> interfaceC2125l, InterfaceC2077S0<T, V> interfaceC2077S0, T t9, T t10, V v9) {
        this.f6983a = interfaceC2125l.mo3389a(interfaceC2077S0);
        this.f6984b = interfaceC2077S0;
        this.f6985c = t10;
        this.f6986d = t9;
        this.f6987e = interfaceC2077S0.mo3465a().invoke(t9);
        this.f6988f = interfaceC2077S0.mo3465a().invoke(t10);
        this.f6989g = v9 != null ? (V) C1727r.m2955e(v9) : (V) interfaceC2077S0.mo3465a().invoke(t9).mo3516c();
        this.f6990h = -1L;
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: a */
    public final boolean mo3491a() {
        return this.f6983a.mo1507a();
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: b */
    public final V mo3492b(long j10) {
        if (!m3493c(j10)) {
            return (V) this.f6983a.mo1512i(j10, this.f6987e, this.f6988f, this.f6989g);
        }
        V v9 = this.f6991i;
        if (v9 != null) {
            return v9;
        }
        V v10 = (V) this.f6983a.mo1510d(this.f6987e, this.f6988f, this.f6989g);
        this.f6991i = v10;
        return v10;
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: d */
    public final long mo3494d() {
        if (this.f6990h < 0) {
            this.f6990h = this.f6983a.mo1508b(this.f6987e, this.f6988f, this.f6989g);
        }
        return this.f6990h;
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: e */
    public final InterfaceC2077S0<T, V> mo3495e() {
        return this.f6984b;
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: f */
    public final T mo3496f(long j10) {
        if (m3493c(j10)) {
            return this.f6985c;
        }
        AbstractC2146s abstractC2146sMo1511h = this.f6983a.mo1511h(j10, this.f6987e, this.f6988f, this.f6989g);
        int iMo3515b = abstractC2146sMo1511h.mo3515b();
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            if (Float.isNaN(abstractC2146sMo1511h.mo3514a(i10))) {
                C2111g0.m3490b("AnimationVector cannot contain a NaN. " + abstractC2146sMo1511h + ". Animation: " + this + ", playTimeNanos: " + j10);
            }
        }
        return (T) this.f6984b.mo3466b().invoke(abstractC2146sMo1511h);
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: g */
    public final T mo3497g() {
        return this.f6985c;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f6986d + " -> " + this.f6985c + ",initial velocity: " + this.f6989g + ", duration: " + (mo3494d() / 1000000) + " ms,animationSpec: " + this.f6983a;
    }
}
