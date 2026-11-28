package p290o0;

import p252m1.A;
import p291o1.AbstractC5558d0;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f66385c = new m(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f66386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q f66387b;

    public m(A a10, Q q2) {
        this.f66386a = a10;
        this.f66387b = q2;
    }

    public static m a(m mVar, AbstractC5558d0 abstractC5558d0, Q q2, int i10) {
        A a10 = abstractC5558d0;
        if ((i10 & 1) != 0) {
            a10 = mVar.f66386a;
        }
        if ((i10 & 2) != 0) {
            q2 = mVar.f66387b;
        }
        return new m(a10, q2);
    }
}
