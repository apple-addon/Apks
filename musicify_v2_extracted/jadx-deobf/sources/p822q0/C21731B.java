package p822q0;

import p112F3.C1255m;
import p295O1.C4292f;
import p438V0.C7017y;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: q0.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21731B implements InterfaceC21759P {

    /* JADX INFO: renamed from: a */
    public static final C21731B f70626a = new C21731B();

    @Override // p822q0.InterfaceC21759P
    /* JADX INFO: renamed from: a */
    public final long mo28461a(long j10, float f10, InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1687113661);
        C21817o c21817o = (C21817o) interfaceC25604n.mo31835y(C21819p.f70954a);
        if (C4292f.m6471a(f10, 0) <= 0 || c21817o.m28497d()) {
            interfaceC25604n.mo31810P(-1095489470);
            interfaceC25604n.mo31804J();
        } else {
            interfaceC25604n.mo31810P(-1095627978);
            C25519E1 c25519e1 = C21761Q.f70695a;
            j10 = C1255m.m2176A(C7017y.m9469b(C21819p.m28500a(j10, interfaceC25604n), ((((float) Math.log(f10 + 1)) * 4.5f) + 2.0f) / 100.0f), j10);
            interfaceC25604n.mo31804J();
        }
        interfaceC25604n.mo31804J();
        return j10;
    }
}
