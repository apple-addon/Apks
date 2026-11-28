package p920w0;

import p438V0.C7017y;
import p963y0.C25245a;
import p963y0.C25246b;
import p963y0.C25247c;
import p963y0.C25248d;
import p963y0.C25249e;
import p963y0.C25250f;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.k6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24132k6 {

    /* JADX INFO: renamed from: a */
    public static final float f81136a = C25249e.f86409a;

    static {
        int i10 = C25248d.f86408a;
        int i11 = C25247c.f86407a;
        int i12 = C25246b.f86406a;
        int i13 = C25245a.f86405a;
    }

    /* JADX INFO: renamed from: a */
    public static C24124j6 m30388a(long j10, InterfaceC25604n interfaceC25604n) {
        long j11 = C7017y.f23612i;
        C24158o0 c24158o0 = (C24158o0) interfaceC25604n.mo31835y(C24173q0.f81449a);
        C24124j6 c24124j6 = c24158o0.f81323c0;
        if (c24124j6 == null) {
            C24124j6 c24124j7 = new C24124j6(C24173q0.m30425d(c24158o0, C25250f.f86411a), C24173q0.m30425d(c24158o0, C25250f.f86413c), C24173q0.m30425d(c24158o0, C25250f.f86412b), C24173q0.m30425d(c24158o0, C25250f.f86415e), C24173q0.m30425d(c24158o0, C25250f.f86416f), C24173q0.m30425d(c24158o0, C25250f.f86414d));
            c24158o0.f81323c0 = c24124j7;
            c24124j6 = c24124j7;
        }
        long j12 = j10 != 16 ? j10 : c24124j6.f81089a;
        long j13 = j11 != 16 ? j11 : c24124j6.f81090b;
        long j14 = j11 != 16 ? j11 : c24124j6.f81091c;
        long j15 = j11 != 16 ? j11 : c24124j6.f81092d;
        long j16 = j11 != 16 ? j11 : c24124j6.f81093e;
        if (j11 == 16) {
            j11 = c24124j6.f81094f;
        }
        return new C24124j6(j12, j13, j14, j15, j16, j11);
    }
}
