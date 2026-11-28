package p313Oj;

import p129G.C1477b;
import p292Nj.AbstractC4044C;
import p292Nj.C4060K;
import p292Nj.C4064M;
import p292Nj.C4087Y;
import p292Nj.InterfaceC4070P;
import p292Nj.InterfaceC4090a0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Oj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4538e extends AbstractC4044C implements InterfaceC4070P {
    /* JADX INFO: renamed from: h */
    public InterfaceC4090a0 mo6167h(long j10, Runnable runnable, InterfaceC18310e interfaceC18310e) {
        return C4064M.f13747a.mo6167h(j10, runnable, interfaceC18310e);
    }

    @Override // p292Nj.AbstractC4044C
    public String toString() {
        AbstractC4538e abstractC4538eMo6852z0;
        String str;
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e abstractC4538e = C6890q.f23247a;
        if (this == abstractC4538e) {
            str = "Dispatchers.Main";
        } else {
            try {
                abstractC4538eMo6852z0 = abstractC4538e.mo6852z0();
            } catch (UnsupportedOperationException unused) {
                abstractC4538eMo6852z0 = null;
            }
            str = this == abstractC4538eMo6852z0 ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        return getClass().getSimpleName() + '@' + C4060K.m6153e(this);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: v0 */
    public AbstractC4044C mo6127v0(int i10, String str) {
        C1477b.m2532f(i10);
        return this;
    }

    /* JADX INFO: renamed from: z0 */
    public abstract AbstractC4538e mo6852z0();
}
