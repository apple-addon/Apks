package p426uj;

import Ei.InterfaceC1075h;
import p151gj.h;
import wj.l;

/* JADX INFO: renamed from: uj.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6319k implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77060a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Y) && obj.hashCode() == hashCode()) {
            Y y10 = (Y) obj;
            if (y10.getParameters().size() == getParameters().size()) {
                InterfaceC1075h interfaceC1075hD = d();
                InterfaceC1075h interfaceC1075hD2 = y10.d();
                if (interfaceC1075hD2 == null || l.f(interfaceC1075hD) || h.o(interfaceC1075hD) || l.f(interfaceC1075hD2) || h.o(interfaceC1075hD2)) {
                    return false;
                }
                return f(interfaceC1075hD2);
            }
        }
        return false;
    }

    public abstract boolean f(InterfaceC1075h interfaceC1075h);

    public final int hashCode() {
        int i10 = this.f77060a;
        if (i10 != 0) {
            return i10;
        }
        InterfaceC1075h interfaceC1075hD = d();
        int iIdentityHashCode = (l.f(interfaceC1075hD) || h.o(interfaceC1075hD)) ? System.identityHashCode(this) : h.g(interfaceC1075hD).f56900a.hashCode();
        this.f77060a = iIdentityHashCode;
        return iIdentityHashCode;
    }
}
