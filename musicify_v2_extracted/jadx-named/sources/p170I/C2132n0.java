package p170I;

import kotlin.jvm.internal.C19981l;
import p170I.AbstractC2146s;

/* JADX INFO: renamed from: I.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2132n0<V extends AbstractC2146s> implements InterfaceC2121j1<V> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2121j1<V> f6873a;

    /* JADX INFO: renamed from: b */
    public final long f6874b;

    public C2132n0(InterfaceC2121j1<V> interfaceC2121j1, long j10) {
        this.f6873a = interfaceC2121j1;
        this.f6874b = j10;
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: a */
    public final boolean mo1507a() {
        return this.f6873a.mo1507a();
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: b */
    public final long mo1508b(V v9, V v10, V v11) {
        return this.f6873a.mo1508b(v9, v10, v11) + this.f6874b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2132n0)) {
            return false;
        }
        C2132n0 c2132n0 = (C2132n0) obj;
        return c2132n0.f6874b == this.f6874b && C19981l.m26521c(c2132n0.f6873a, this.f6873a);
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: h */
    public final V mo1511h(long j10, V v9, V v10, V v11) {
        long j11 = this.f6874b;
        return j10 < j11 ? v9 : (V) this.f6873a.mo1511h(j10 - j11, v9, v10, v11);
    }

    public final int hashCode() {
        return Long.hashCode(this.f6874b) + (this.f6873a.hashCode() * 31);
    }

    @Override // p170I.InterfaceC2121j1
    /* JADX INFO: renamed from: i */
    public final V mo1512i(long j10, V v9, V v10, V v11) {
        long j11 = this.f6874b;
        return j10 < j11 ? v11 : (V) this.f6873a.mo1512i(j10 - j11, v9, v10, v11);
    }
}
