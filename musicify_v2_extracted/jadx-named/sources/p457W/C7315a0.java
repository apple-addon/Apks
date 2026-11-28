package p457W;

import p902ui.C23535f;
import p902ui.C23539j;
import p984z0.C25512C0;
import p984z0.C25525G1;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: W.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7315a0 implements InterfaceC25516D1<C23535f> {

    /* JADX INFO: renamed from: a */
    public final int f24779a;

    /* JADX INFO: renamed from: b */
    public final int f24780b;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f24781c;

    /* JADX INFO: renamed from: d */
    public int f24782d;

    /* JADX INFO: renamed from: W.a0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C7315a0(int i10, int i11, int i12) {
        this.f24779a = i11;
        this.f24780b = i12;
        int i13 = (i10 / i11) * i11;
        this.f24781c = new C25512C0(C23539j.m29866n(Math.max(i13 - i12, 0), i13 + i11 + i12), C25525G1.f87792a);
        this.f24782d = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m9776d(int i10) {
        if (i10 != this.f24782d) {
            this.f24782d = i10;
            int i11 = this.f24779a;
            int i12 = (i10 / i11) * i11;
            int i13 = this.f24780b;
            this.f24781c.setValue(C23539j.m29866n(Math.max(i12 - i13, 0), i12 + i11 + i13));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25516D1
    public final C23535f getValue() {
        return (C23535f) this.f24781c.getValue();
    }
}
