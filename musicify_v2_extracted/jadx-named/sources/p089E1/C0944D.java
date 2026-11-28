package p089E1;

import p149Gj.C1732w;
import p985z1.C25672c;

/* JADX INFO: renamed from: E1.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0944D implements InterfaceC0965Z {

    /* JADX INFO: renamed from: a */
    public final char f3057a;

    public C0944D() {
        this(0);
    }

    @Override // p089E1.InterfaceC0965Z
    /* JADX INFO: renamed from: a */
    public final C0964Y mo12a(C25672c c25672c) {
        return new C0964Y(new C25672c(C1732w.m2969A(c25672c.f88265b.length(), String.valueOf(this.f3057a))), InterfaceC0942B.a.f3052a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0944D) {
            return this.f3057a == ((C0944D) obj).f3057a;
        }
        return false;
    }

    public final int hashCode() {
        return Character.hashCode(this.f3057a);
    }

    public C0944D(int i10) {
        this.f3057a = (char) 8226;
    }
}
