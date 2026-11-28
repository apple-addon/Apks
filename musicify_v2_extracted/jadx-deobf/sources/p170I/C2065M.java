package p170I;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: I.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2065M<T> implements InterfaceC2125l<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2041A<T> f6694a;

    /* JADX INFO: renamed from: b */
    public final EnumC2114h0 f6695b;

    /* JADX INFO: renamed from: c */
    public final long f6696c;

    public C2065M() {
        throw null;
    }

    public C2065M(InterfaceC2041A interfaceC2041A, EnumC2114h0 enumC2114h0, long j10) {
        this.f6694a = interfaceC2041A;
        this.f6695b = enumC2114h0;
        this.f6696c = j10;
    }

    @Override // p170I.InterfaceC2125l
    /* JADX INFO: renamed from: a */
    public final <V extends AbstractC2146s> InterfaceC2121j1<V> mo3389a(InterfaceC2077S0<T, V> interfaceC2077S0) {
        return new C2145r1(this.f6694a.mo3389a((InterfaceC2077S0) interfaceC2077S0), this.f6695b, this.f6696c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2065M) {
            C2065M c2065m = (C2065M) obj;
            if (C19981l.m26521c(c2065m.f6694a, this.f6694a) && c2065m.f6695b == this.f6695b && c2065m.f6696c == this.f6696c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6696c) + ((this.f6695b.hashCode() + (this.f6694a.hashCode() * 31)) * 31);
    }
}
