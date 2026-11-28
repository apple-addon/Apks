package p170I;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: I.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2129m0<T> implements InterfaceC2125l<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2049E f6862a;

    /* JADX INFO: renamed from: b */
    public final long f6863b;

    public C2129m0(InterfaceC2049E interfaceC2049E, long j10) {
        this.f6862a = interfaceC2049E;
        this.f6863b = j10;
    }

    @Override // p170I.InterfaceC2125l
    /* JADX INFO: renamed from: a */
    public final <V extends AbstractC2146s> InterfaceC2121j1<V> mo3389a(InterfaceC2077S0<T, V> interfaceC2077S0) {
        return new C2132n0(this.f6862a.mo3389a(interfaceC2077S0), this.f6863b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2129m0)) {
            return false;
        }
        C2129m0 c2129m0 = (C2129m0) obj;
        return c2129m0.f6863b == this.f6863b && C19981l.m26521c(c2129m0.f6862a, this.f6862a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f6863b) + (this.f6862a.hashCode() * 31);
    }
}
