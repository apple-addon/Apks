package p903uj;

import p106Ei.InterfaceC1144h;
import p659gj.C18789h;
import p938wj.C24724l;

/* JADX INFO: renamed from: uj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23585k implements InterfaceC23563Y {

    /* JADX INFO: renamed from: a */
    public int f78816a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof InterfaceC23563Y) && obj.hashCode() == hashCode()) {
            InterfaceC23563Y interfaceC23563Y = (InterfaceC23563Y) obj;
            if (interfaceC23563Y.getParameters().size() == getParameters().size()) {
                InterfaceC1144h interfaceC1144hMo1235d = mo1235d();
                InterfaceC1144h interfaceC1144hMo1235d2 = interfaceC23563Y.mo1235d();
                if (interfaceC1144hMo1235d2 == null || C24724l.m30719f(interfaceC1144hMo1235d) || C18789h.m24939o(interfaceC1144hMo1235d) || C24724l.m30719f(interfaceC1144hMo1235d2) || C18789h.m24939o(interfaceC1144hMo1235d2)) {
                    return false;
                }
                return mo3343f(interfaceC1144hMo1235d2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo3343f(InterfaceC1144h interfaceC1144h);

    public final int hashCode() {
        int i10 = this.f78816a;
        if (i10 != 0) {
            return i10;
        }
        InterfaceC1144h interfaceC1144hMo1235d = mo1235d();
        int iIdentityHashCode = (C24724l.m30719f(interfaceC1144hMo1235d) || C18789h.m24939o(interfaceC1144hMo1235d)) ? System.identityHashCode(this) : C18789h.m24931g(interfaceC1144hMo1235d).f58409a.hashCode();
        this.f78816a = iIdentityHashCode;
        return iIdentityHashCode;
    }
}
