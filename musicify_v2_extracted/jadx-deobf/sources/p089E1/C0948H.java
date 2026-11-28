package p089E1;

import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;
import p902ui.C23539j;
import p985z1.C25672c;

/* JADX INFO: renamed from: E1.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0948H implements InterfaceC0975j {

    /* JADX INFO: renamed from: a */
    public final C25672c f3068a;

    /* JADX INFO: renamed from: b */
    public final int f3069b;

    public C0948H(String str, int i10) {
        this.f3068a = new C25672c(str);
        this.f3069b = i10;
    }

    @Override // p089E1.InterfaceC0975j
    /* JADX INFO: renamed from: a */
    public final void mo1659a(C0978m c0978m) {
        boolean zM1691e = c0978m.m1691e();
        C25672c c25672c = this.f3068a;
        if (zM1691e) {
            int i10 = c0978m.f3145d;
            c0978m.m1692f(i10, c0978m.f3146e, c25672c.f88265b);
            if (c25672c.f88265b.length() > 0) {
                c0978m.m1693g(i10, c25672c.f88265b.length() + i10);
            }
        } else {
            int i11 = c0978m.f3143b;
            c0978m.m1692f(i11, c0978m.f3144c, c25672c.f88265b);
            if (c25672c.f88265b.length() > 0) {
                c0978m.m1693g(i11, c25672c.f88265b.length() + i11);
            }
        }
        int iM1690d = c0978m.m1690d();
        int i12 = this.f3069b;
        int iM29860h = C23539j.m29860h(i12 > 0 ? (iM1690d + i12) - 1 : (iM1690d + i12) - c25672c.f88265b.length(), 0, c0978m.f3142a.m1646a());
        c0978m.m1694h(iM29860h, iM29860h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0948H)) {
            return false;
        }
        C0948H c0948h = (C0948H) obj;
        return C19981l.m26521c(this.f3068a.f88265b, c0948h.f3068a.f88265b) && this.f3069b == c0948h.f3069b;
    }

    public final int hashCode() {
        return (this.f3068a.f88265b.hashCode() * 31) + this.f3069b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SetComposingTextCommand(text='");
        sb2.append(this.f3068a.f88265b);
        sb2.append("', newCursorPosition=");
        return C2533x.m4043d(sb2, this.f3069b, ')');
    }
}
