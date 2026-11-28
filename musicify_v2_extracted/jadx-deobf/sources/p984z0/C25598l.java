package p984z0;

import bi.C10083v;
import p108F.AbstractC1189P;
import p108F.AbstractC1214i;
import p108F.C1181H;
import p128Fj.C1463l;
import p128Fj.C1471t;
import p149Gj.C1728s;

/* JADX INFO: renamed from: z0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25598l extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final AbstractC1189P<Object> f87972a;

    /* JADX INFO: renamed from: b */
    public final C1181H f87973b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1214i f87974c;

    /* JADX INFO: renamed from: d */
    public final int f87975d;

    public C25598l(AbstractC1189P abstractC1189P, C1181H c1181h, AbstractC1214i abstractC1214i, int i10, Exception exc) {
        super(exc);
        this.f87972a = abstractC1189P;
        this.f87973b = c1181h;
        this.f87974c = abstractC1214i;
        this.f87975d = i10;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return C1728s.m2963m("\n            |Failed to execute op number " + this.f87975d + ":\n            |" + C10083v.m14454j0(C10083v.m14421H0(50, C1471t.m2521M(new C1463l(new C25595k(this, null)))), "\n", null, null, null, 62) + "\n            ");
    }
}
