package p312p1;

import F.AbstractC1103k;
import F.C;
import java.util.List;
import p447w1.A;
import p447w1.C6562q;
import p447w1.y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6562q f67870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f67871b;

    public X0(y yVar, AbstractC1103k<A> abstractC1103k) {
        this.f67870a = yVar.f80189d;
        this.f67871b = new C(y.j(4, yVar).size());
        List listJ = y.j(4, yVar);
        int size = listJ.size();
        for (int i10 = 0; i10 < size; i10++) {
            y yVar2 = (y) listJ.get(i10);
            if (abstractC1103k.a(yVar2.f80192g)) {
                this.f67871b.b(yVar2.f80192g);
            }
        }
    }
}
