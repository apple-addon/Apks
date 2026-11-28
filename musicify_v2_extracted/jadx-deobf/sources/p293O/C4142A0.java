package p293O;

import p330Pf.C4658p;
import p452Ve.AbstractC7201k;
import p452Ve.C7202l;
import p452Ve.InterfaceC7195e;

/* JADX INFO: renamed from: O.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4142A0 implements InterfaceC7195e {

    /* JADX INFO: renamed from: a */
    public Object f13866a;

    /* JADX INFO: renamed from: b */
    public Object f13867b;

    @Override // p452Ve.InterfaceC7195e
    /* JADX INFO: renamed from: b */
    public void mo388b(AbstractC7201k abstractC7201k) {
        C4658p c4658p = (C4658p) this.f13866a;
        C7202l c7202l = (C7202l) this.f13867b;
        synchronized (c4658p.f15642f) {
            c4658p.f15641e.remove(c7202l);
        }
    }
}
