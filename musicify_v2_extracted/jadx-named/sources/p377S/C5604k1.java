package p377S;

import kotlin.jvm.internal.C19981l;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: S.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5604k1 implements InterfaceC5631t1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5631t1 f19037a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC5631t1 f19038b;

    public C5604k1(InterfaceC5631t1 interfaceC5631t1, InterfaceC5631t1 interfaceC5631t2) {
        this.f19037a = interfaceC5631t1;
        this.f19038b = interfaceC5631t2;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: a */
    public final int mo8132a(InterfaceC4289c interfaceC4289c) {
        return Math.max(this.f19037a.mo8132a(interfaceC4289c), this.f19038b.mo8132a(interfaceC4289c));
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: b */
    public final int mo8133b(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        return Math.max(this.f19037a.mo8133b(interfaceC4289c, enumC4300n), this.f19038b.mo8133b(interfaceC4289c, enumC4300n));
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: c */
    public final int mo8134c(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        return Math.max(this.f19037a.mo8134c(interfaceC4289c, enumC4300n), this.f19038b.mo8134c(interfaceC4289c, enumC4300n));
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: d */
    public final int mo8135d(InterfaceC4289c interfaceC4289c) {
        return Math.max(this.f19037a.mo8135d(interfaceC4289c), this.f19038b.mo8135d(interfaceC4289c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5604k1)) {
            return false;
        }
        C5604k1 c5604k1 = (C5604k1) obj;
        return C19981l.m26521c(c5604k1.f19037a, this.f19037a) && C19981l.m26521c(c5604k1.f19038b, this.f19038b);
    }

    public final int hashCode() {
        return (this.f19038b.hashCode() * 31) + this.f19037a.hashCode();
    }

    public final String toString() {
        return "(" + this.f19037a + " ∪ " + this.f19038b + ')';
    }
}
