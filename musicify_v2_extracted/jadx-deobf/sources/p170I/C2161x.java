package p170I;

import kotlin.jvm.internal.C19981l;
import p149Gj.C1727r;
import p170I.AbstractC2146s;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;

/* JADX INFO: renamed from: I.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2161x<T, V extends AbstractC2146s> implements InterfaceC2113h<T, V> {

    /* JADX INFO: renamed from: a */
    public final C2142q1 f6996a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2077S0<T, V> f6997b;

    /* JADX INFO: renamed from: c */
    public final T f6998c;

    /* JADX INFO: renamed from: d */
    public final V f6999d;

    /* JADX INFO: renamed from: e */
    public final V f7000e;

    /* JADX INFO: renamed from: f */
    public final V f7001f;

    /* JADX INFO: renamed from: g */
    public final T f7002g;

    /* JADX INFO: renamed from: h */
    public final long f7003h;

    public C2161x(InterfaceC2164y<T> interfaceC2164y, InterfaceC2077S0<T, V> interfaceC2077S0, T t9, V v9) {
        C2142q1 c2142q1Mo3540a = interfaceC2164y.mo3540a();
        this.f6996a = c2142q1Mo3540a;
        this.f6997b = interfaceC2077S0;
        this.f6998c = t9;
        V vInvoke = interfaceC2077S0.mo3465a().invoke(t9);
        this.f6999d = vInvoke;
        this.f7000e = (V) C1727r.m2955e(v9);
        this.f7002g = (T) interfaceC2077S0.mo3466b().invoke(c2142q1Mo3540a.m3520b(vInvoke, v9));
        if (c2142q1Mo3540a.f6902c == null) {
            c2142q1Mo3540a.f6902c = (V) vInvoke.mo3516c();
        }
        V v10 = c2142q1Mo3540a.f6902c;
        if (v10 == null) {
            C19981l.m26531m("velocityVector");
            throw null;
        }
        int iMo3515b = v10.mo3515b();
        long jMax = 0;
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            vInvoke.getClass();
            jMax = Math.max(jMax, c2142q1Mo3540a.f6900a.mo3032c(v9.mo3514a(i10)));
        }
        this.f7003h = jMax;
        V v11 = (V) C1727r.m2955e(c2142q1Mo3540a.m3521c(jMax, vInvoke, v9));
        this.f7001f = v11;
        int iMo3515b2 = v11.mo3515b();
        for (int i11 = 0; i11 < iMo3515b2; i11++) {
            V v12 = this.f7001f;
            v12.mo3518e(C23539j.m29859g(v12.mo3514a(i11), -this.f6996a.m3519a(), this.f6996a.m3519a()), i11);
        }
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: a */
    public final boolean mo3491a() {
        return false;
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: b */
    public final V mo3492b(long j10) {
        if (m3493c(j10)) {
            return this.f7001f;
        }
        return (V) this.f6996a.m3521c(j10, this.f6999d, this.f7000e);
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: d */
    public final long mo3494d() {
        return this.f7003h;
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: e */
    public final InterfaceC2077S0<T, V> mo3495e() {
        return this.f6997b;
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: f */
    public final T mo3496f(long j10) {
        if (m3493c(j10)) {
            return this.f7002g;
        }
        InterfaceC21233l<V, T> interfaceC21233lMo3466b = this.f6997b.mo3466b();
        V v9 = this.f7000e;
        C2142q1 c2142q1 = this.f6996a;
        V v10 = this.f6999d;
        if (c2142q1.f6901b == null) {
            c2142q1.f6901b = (V) v10.mo3516c();
        }
        V v11 = c2142q1.f6901b;
        if (v11 == null) {
            C19981l.m26531m("valueVector");
            throw null;
        }
        int iMo3515b = v11.mo3515b();
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            V v12 = c2142q1.f6901b;
            if (v12 == null) {
                C19981l.m26531m("valueVector");
                throw null;
            }
            v12.mo3518e(c2142q1.f6900a.mo3030a(v10.mo3514a(i10), v9.mo3514a(i10), j10), i10);
        }
        V v13 = c2142q1.f6901b;
        if (v13 != null) {
            return interfaceC21233lMo3466b.invoke(v13);
        }
        C19981l.m26531m("valueVector");
        throw null;
    }

    @Override // p170I.InterfaceC2113h
    /* JADX INFO: renamed from: g */
    public final T mo3497g() {
        return this.f7002g;
    }
}
