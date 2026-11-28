package p539a0;

import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p419U0.C6546f;
import p438V0.AbstractC6974U;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.InterfaceC6991f0;
import p448Va.C7078t;

/* JADX INFO: renamed from: a0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8361d implements InterfaceC6991f0 {

    /* JADX INFO: renamed from: a */
    public final C7078t f29041a;

    public C8361d(C7078t c7078t) {
        this.f29041a = c7078t;
    }

    @Override // p438V0.InterfaceC6991f0
    /* JADX INFO: renamed from: a */
    public final AbstractC6974U mo4869a(long j10, EnumC4300n enumC4300n, InterfaceC4289c interfaceC4289c) {
        C7000k c7000kM9449a = C7004m.m9449a();
        this.f29041a.invoke(c7000kM9449a, new C6546f(j10), enumC4300n);
        c7000kM9449a.close();
        return new AbstractC6974U.a(c7000kM9449a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C8361d c8361d = obj instanceof C8361d ? (C8361d) obj : null;
        return (c8361d != null ? c8361d.f29041a : null) == this.f29041a;
    }

    public final int hashCode() {
        return this.f29041a.hashCode();
    }
}
