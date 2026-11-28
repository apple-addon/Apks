package p377S;

import p048C4.C0558f;
import p195J3.C2533x;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p771n2.C20728b;
import p943x2.C24877V;
import p984z0.C25512C0;

/* JADX INFO: renamed from: S.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5575b implements InterfaceC5631t1 {

    /* JADX INFO: renamed from: a */
    public final int f18962a;

    /* JADX INFO: renamed from: b */
    public final String f18963b;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f18964c = C0558f.m1093h(C20728b.f67325e);

    /* JADX INFO: renamed from: d */
    public final C25512C0 f18965d = C0558f.m1093h(Boolean.TRUE);

    public C5575b(int i10, String str) {
        this.f18962a = i10;
        this.f18963b = str;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: a */
    public final int mo8132a(InterfaceC4289c interfaceC4289c) {
        return m8174e().f67329d;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: b */
    public final int mo8133b(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        return m8174e().f67328c;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: c */
    public final int mo8134c(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        return m8174e().f67326a;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: d */
    public final int mo8135d(InterfaceC4289c interfaceC4289c) {
        return m8174e().f67327b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final C20728b m8174e() {
        return (C20728b) this.f18964c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5575b) {
            return this.f18962a == ((C5575b) obj).f18962a;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m8175f(boolean z10) {
        this.f18965d.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: g */
    public final void m8176g(C24877V c24877v, int i10) {
        int i11 = this.f18962a;
        if (i10 == 0 || (i10 & i11) != 0) {
            this.f18964c.setValue(c24877v.f84666a.mo30999g(i11));
            m8175f(c24877v.f84666a.mo31004q(i11));
        }
    }

    public final int hashCode() {
        return this.f18962a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18963b);
        sb2.append('(');
        sb2.append(m8174e().f67326a);
        sb2.append(", ");
        sb2.append(m8174e().f67327b);
        sb2.append(", ");
        sb2.append(m8174e().f67328c);
        sb2.append(", ");
        return C2533x.m4043d(sb2, m8174e().f67329d, ')');
    }
}
