package p377S;

import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p195J3.C2533x;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p984z0.C25512C0;

/* JADX INFO: renamed from: S.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5622q1 implements InterfaceC5631t1 {

    /* JADX INFO: renamed from: a */
    public final String f19078a;

    /* JADX INFO: renamed from: b */
    public final C25512C0 f19079b;

    public C5622q1(C5612n0 c5612n0, String str) {
        this.f19078a = str;
        this.f19079b = C0558f.m1093h(c5612n0);
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: a */
    public final int mo8132a(InterfaceC4289c interfaceC4289c) {
        return m8232e().f19064d;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: b */
    public final int mo8133b(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        return m8232e().f19063c;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: c */
    public final int mo8134c(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        return m8232e().f19061a;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: d */
    public final int mo8135d(InterfaceC4289c interfaceC4289c) {
        return m8232e().f19062b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final C5612n0 m8232e() {
        return (C5612n0) this.f19079b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5622q1) {
            return C19981l.m26521c(m8232e(), ((C5622q1) obj).m8232e());
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m8233f(C5612n0 c5612n0) {
        this.f19079b.setValue(c5612n0);
    }

    public final int hashCode() {
        return this.f19078a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f19078a);
        sb2.append("(left=");
        sb2.append(m8232e().f19061a);
        sb2.append(", top=");
        sb2.append(m8232e().f19062b);
        sb2.append(", right=");
        sb2.append(m8232e().f19063c);
        sb2.append(", bottom=");
        return C2533x.m4043d(sb2, m8232e().f19064d, ')');
    }
}
