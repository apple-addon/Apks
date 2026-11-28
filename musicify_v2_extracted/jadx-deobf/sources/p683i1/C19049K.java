package p683i1;

import p786o1.C21004i;
import p786o1.C21020q;
import p808p1.C21471o0;

/* JADX INFO: renamed from: i1.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19049K extends AbstractC19065h {

    /* JADX INFO: renamed from: T */
    public final String f61001T;

    public C19049K(C19059b c19059b, C21020q c21020q) {
        super(c19059b, c21020q);
        this.f61001T = "androidx.compose.ui.input.pointer.StylusHoverIcon";
    }

    @Override // p683i1.AbstractC19065h
    /* JADX INFO: renamed from: s2 */
    public final void mo25262s2(InterfaceC19077t interfaceC19077t) {
        InterfaceC19078u interfaceC19078u = (InterfaceC19078u) C21004i.m27763a(this, C21471o0.f69664u);
        if (interfaceC19078u != null) {
            interfaceC19078u.mo11489b(interfaceC19077t);
        }
    }

    @Override // p683i1.AbstractC19065h
    /* JADX INFO: renamed from: u2 */
    public final boolean mo25263u2(int i10) {
        return i10 == 3 || i10 == 4;
    }

    @Override // p786o1.InterfaceC20971L0
    /* JADX INFO: renamed from: x */
    public final Object mo4831x() {
        return this.f61001T;
    }
}
