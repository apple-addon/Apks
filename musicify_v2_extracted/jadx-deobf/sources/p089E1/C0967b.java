package p089E1;

import kotlin.jvm.internal.C19981l;
import p195J3.C2533x;
import p902ui.C23539j;
import p985z1.C25672c;

/* JADX INFO: renamed from: E1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0967b implements InterfaceC0975j {

    /* JADX INFO: renamed from: a */
    public final C25672c f3111a;

    /* JADX INFO: renamed from: b */
    public final int f3112b;

    public C0967b(C25672c c25672c, int i10) {
        this.f3111a = c25672c;
        this.f3112b = i10;
    }

    @Override // p089E1.InterfaceC0975j
    /* JADX INFO: renamed from: a */
    public final void mo1659a(C0978m c0978m) {
        boolean zM1691e = c0978m.m1691e();
        C25672c c25672c = this.f3111a;
        if (zM1691e) {
            c0978m.m1692f(c0978m.f3145d, c0978m.f3146e, c25672c.f88265b);
        } else {
            c0978m.m1692f(c0978m.f3143b, c0978m.f3144c, c25672c.f88265b);
        }
        int iM1690d = c0978m.m1690d();
        int i10 = this.f3112b;
        int iM29860h = C23539j.m29860h(i10 > 0 ? (iM1690d + i10) - 1 : (iM1690d + i10) - c25672c.f88265b.length(), 0, c0978m.f3142a.m1646a());
        c0978m.m1694h(iM29860h, iM29860h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0967b)) {
            return false;
        }
        C0967b c0967b = (C0967b) obj;
        return C19981l.m26521c(this.f3111a.f88265b, c0967b.f3111a.f88265b) && this.f3112b == c0967b.f3112b;
    }

    public final int hashCode() {
        return (this.f3111a.f88265b.hashCode() * 31) + this.f3112b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CommitTextCommand(text='");
        sb2.append(this.f3111a.f88265b);
        sb2.append("', newCursorPosition=");
        return C2533x.m4043d(sb2, this.f3112b, ')');
    }

    public C0967b(String str, int i10) {
        this(new C25672c(str), i10);
    }
}
