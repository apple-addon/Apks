package p381S3;

import p112F3.C1256n;
import p112F3.InterfaceC1248f;
import p987z3.C25739r;

/* JADX INFO: renamed from: S3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5730d extends AbstractC5728b {

    /* JADX INFO: renamed from: j */
    public final long f19360j;

    public AbstractC5730d(InterfaceC1248f interfaceC1248f, C1256n c1256n, C25739r c25739r, int i10, Object obj, long j10, long j11, long j12) {
        super(interfaceC1248f, c1256n, 1, c25739r, i10, obj, j10, j11);
        this.f19360j = j12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" ");
        C1256n c1256n = this.f19350b;
        sb2.append(c1256n.f3775f);
        sb2.append("-");
        sb2.append(c1256n.f3776g);
        return sb2.toString();
    }
}
