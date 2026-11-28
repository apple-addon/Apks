package p377S;

import kotlin.jvm.internal.C19981l;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: S.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5609m0 implements InterfaceC5555R0 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC5631t1 f19052b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4289c f19053c;

    public C5609m0(InterfaceC5631t1 interfaceC5631t1, InterfaceC4289c interfaceC4289c) {
        this.f19052b = interfaceC5631t1;
        this.f19053c = interfaceC4289c;
    }

    @Override // p377S.InterfaceC5555R0
    /* JADX INFO: renamed from: a */
    public final float mo8153a() {
        InterfaceC5631t1 interfaceC5631t1 = this.f19052b;
        InterfaceC4289c interfaceC4289c = this.f19053c;
        return interfaceC4289c.mo6322q1(interfaceC5631t1.mo8132a(interfaceC4289c));
    }

    @Override // p377S.InterfaceC5555R0
    /* JADX INFO: renamed from: b */
    public final float mo8154b(EnumC4300n enumC4300n) {
        InterfaceC5631t1 interfaceC5631t1 = this.f19052b;
        InterfaceC4289c interfaceC4289c = this.f19053c;
        return interfaceC4289c.mo6322q1(interfaceC5631t1.mo8133b(interfaceC4289c, enumC4300n));
    }

    @Override // p377S.InterfaceC5555R0
    /* JADX INFO: renamed from: c */
    public final float mo8155c(EnumC4300n enumC4300n) {
        InterfaceC5631t1 interfaceC5631t1 = this.f19052b;
        InterfaceC4289c interfaceC4289c = this.f19053c;
        return interfaceC4289c.mo6322q1(interfaceC5631t1.mo8134c(interfaceC4289c, enumC4300n));
    }

    @Override // p377S.InterfaceC5555R0
    /* JADX INFO: renamed from: d */
    public final float mo8156d() {
        InterfaceC5631t1 interfaceC5631t1 = this.f19052b;
        InterfaceC4289c interfaceC4289c = this.f19053c;
        return interfaceC4289c.mo6322q1(interfaceC5631t1.mo8135d(interfaceC4289c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5609m0)) {
            return false;
        }
        C5609m0 c5609m0 = (C5609m0) obj;
        return C19981l.m26521c(this.f19052b, c5609m0.f19052b) && C19981l.m26521c(this.f19053c, c5609m0.f19053c);
    }

    public final int hashCode() {
        return this.f19053c.hashCode() + (this.f19052b.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.f19052b + ", density=" + this.f19053c + ')';
    }
}
