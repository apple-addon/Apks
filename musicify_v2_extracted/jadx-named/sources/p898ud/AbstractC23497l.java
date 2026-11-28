package p898ud;

import p238L4.C3466h;
import p798od.AbstractC21189g;

/* JADX INFO: renamed from: ud.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23497l extends AbstractC23492g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d */
    public final C3466h[] f78538d;

    public AbstractC23497l(InterfaceC23483D interfaceC23483D, C3466h c3466h, C3466h[] c3466hArr) {
        super(interfaceC23483D, c3466h);
        this.f78538d = c3466hArr;
    }

    /* JADX INFO: renamed from: o1 */
    public final C23496k m29775o1(int i10) {
        AbstractC21189g abstractC21189gMo29762q1 = mo29762q1(i10);
        C3466h[] c3466hArr = this.f78538d;
        return new C23496k(this, abstractC21189gMo29762q1, this.f78522b, (c3466hArr == null || i10 < 0 || i10 >= c3466hArr.length) ? null : c3466hArr[i10], i10);
    }

    /* JADX INFO: renamed from: q1 */
    public abstract AbstractC21189g mo29762q1(int i10);
}
