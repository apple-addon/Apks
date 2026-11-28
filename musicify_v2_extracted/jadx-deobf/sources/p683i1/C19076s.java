package p683i1;

import p786o1.C21004i;
import p808p1.C21471o0;

/* JADX INFO: renamed from: i1.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19076s extends AbstractC19065h {

    /* JADX INFO: renamed from: T */
    public final String f61087T;

    public C19076s(C19059b c19059b) {
        super(c19059b, null);
        this.f61087T = "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // p683i1.AbstractC19065h
    /* JADX INFO: renamed from: s2 */
    public final void mo25262s2(InterfaceC19077t interfaceC19077t) {
        InterfaceC19078u interfaceC19078u = (InterfaceC19078u) C21004i.m27763a(this, C21471o0.f69664u);
        if (interfaceC19078u != null) {
            interfaceC19078u.mo11490c(interfaceC19077t);
        }
    }

    @Override // p683i1.AbstractC19065h
    /* JADX INFO: renamed from: u2 */
    public final boolean mo25263u2(int i10) {
        return (i10 == 3 || i10 == 4) ? false : true;
    }

    @Override // p786o1.InterfaceC20971L0
    /* JADX INFO: renamed from: x */
    public final Object mo4831x() {
        return this.f61087T;
    }
}
