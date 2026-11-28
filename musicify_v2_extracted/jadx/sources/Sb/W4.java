package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2214i5 f19923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2200g5 f19924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19925c;

    public W4(C2214i5 stateHolder, int i10) {
        boolean z10 = false;
        C2200g5 c2200g5 = new C2200g5(63, z10, z10);
        kotlin.jvm.internal.l.g(stateHolder, "stateHolder");
        this.f19923a = stateHolder;
        this.f19924b = c2200g5;
        this.f19925c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W4)) {
            return false;
        }
        W4 w10 = (W4) obj;
        return kotlin.jvm.internal.l.c(this.f19923a, w10.f19923a) && kotlin.jvm.internal.l.c(this.f19924b, w10.f19924b) && this.f19925c == w10.f19925c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f19925c) + ((this.f19924b.hashCode() + (this.f19923a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackActionButtonConfig(stateHolder=");
        sb2.append(this.f19923a);
        sb2.append(", mode=");
        sb2.append(this.f19924b);
        sb2.append(", contentType=");
        return G8.m.b(this.f19925c, ")", sb2);
    }
}
