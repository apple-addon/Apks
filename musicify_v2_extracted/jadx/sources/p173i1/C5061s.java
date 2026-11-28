package p173i1;

import p291o1.C5567i;
import p312p1.C5675o0;

/* JADX INFO: renamed from: i1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5061s extends AbstractC5051h {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final String f59525T;

    public C5061s(C5045b c5045b) {
        super(c5045b, null);
        this.f59525T = "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // p173i1.AbstractC5051h
    public final void s2(InterfaceC5062t interfaceC5062t) {
        u uVar = (u) C5567i.a(this, C5675o0.f67978u);
        if (uVar != null) {
            uVar.c(interfaceC5062t);
        }
    }

    @Override // p173i1.AbstractC5051h
    public final boolean u2(int i10) {
        return (i10 == 3 || i10 == 4) ? false : true;
    }

    @Override // p291o1.L0
    public final Object x() {
        return this.f59525T;
    }
}
