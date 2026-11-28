package p377S;

import kotlin.jvm.internal.C19981l;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: S.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5648z0 implements InterfaceC5631t1 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5631t1 f19145a;

    /* JADX INFO: renamed from: b */
    public final int f19146b;

    public C5648z0(InterfaceC5631t1 interfaceC5631t1, int i10) {
        this.f19145a = interfaceC5631t1;
        this.f19146b = i10;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: a */
    public final int mo8132a(InterfaceC4289c interfaceC4289c) {
        if ((this.f19146b & 32) != 0) {
            return this.f19145a.mo8132a(interfaceC4289c);
        }
        return 0;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: b */
    public final int mo8133b(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        if (((enumC4300n == EnumC4300n.Ltr ? 4 : 1) & this.f19146b) != 0) {
            return this.f19145a.mo8133b(interfaceC4289c, enumC4300n);
        }
        return 0;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: c */
    public final int mo8134c(InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n) {
        if (((enumC4300n == EnumC4300n.Ltr ? 8 : 2) & this.f19146b) != 0) {
            return this.f19145a.mo8134c(interfaceC4289c, enumC4300n);
        }
        return 0;
    }

    @Override // p377S.InterfaceC5631t1
    /* JADX INFO: renamed from: d */
    public final int mo8135d(InterfaceC4289c interfaceC4289c) {
        if ((this.f19146b & 16) != 0) {
            return this.f19145a.mo8135d(interfaceC4289c);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5648z0)) {
            return false;
        }
        C5648z0 c5648z0 = (C5648z0) obj;
        if (C19981l.m26521c(this.f19145a, c5648z0.f19145a)) {
            if (this.f19146b == c5648z0.f19146b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f19146b) + (this.f19145a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f19145a);
        sb2.append(" only ");
        StringBuilder sb3 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb4 = new StringBuilder();
        int i10 = this.f19146b;
        int i11 = C5517B1.f18793a;
        if ((i10 & i11) == i11) {
            C5517B1.m8124a("Start", sb4);
        }
        int i12 = C5517B1.f18795c;
        if ((i10 & i12) == i12) {
            C5517B1.m8124a("Left", sb4);
        }
        if ((i10 & 16) == 16) {
            C5517B1.m8124a("Top", sb4);
        }
        int i13 = C5517B1.f18794b;
        if ((i10 & i13) == i13) {
            C5517B1.m8124a("End", sb4);
        }
        int i14 = C5517B1.f18796d;
        if ((i10 & i14) == i14) {
            C5517B1.m8124a("Right", sb4);
        }
        if ((i10 & 32) == 32) {
            C5517B1.m8124a("Bottom", sb4);
        }
        String string = sb4.toString();
        C19981l.m26524f(string, "toString(...)");
        sb3.append(string);
        sb3.append(')');
        sb2.append((Object) sb3.toString());
        sb2.append(')');
        return sb2.toString();
    }
}
