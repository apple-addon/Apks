package p877t4;

import p047C3.C0519d0;
import p138G8.C1592m;
import p521Z3.InterfaceC8180J;

/* JADX INFO: renamed from: t4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23266a implements InterfaceC8180J {

    /* JADX INFO: renamed from: a */
    public final int f77608a;

    /* JADX INFO: renamed from: b */
    public final long f77609b;

    /* JADX INFO: renamed from: c */
    public final int f77610c;

    public C23266a(int i10, long j10, int i11) {
        this.f77608a = i10;
        this.f77609b = j10;
        this.f77610c = i11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AtomSizeTooSmall{type=");
        sb2.append(C0519d0.m985b0(this.f77608a));
        sb2.append(", size=");
        sb2.append(this.f77609b);
        sb2.append(", minHeaderSize=");
        return C1592m.m2677b(this.f77610c, "}", sb2);
    }
}
