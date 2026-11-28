package p808p1;

import java.util.List;
import p108F.AbstractC1216k;
import p108F.C1176C;
import p921w1.C24242A;
import p921w1.C24276q;
import p921w1.C24284y;

/* JADX INFO: renamed from: p1.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21423X0 {

    /* JADX INFO: renamed from: a */
    public final C24276q f69555a;

    /* JADX INFO: renamed from: b */
    public final C1176C f69556b;

    public C21423X0(C24284y c24284y, AbstractC1216k<C24242A> abstractC1216k) {
        this.f69555a = c24284y.f82016d;
        this.f69556b = new C1176C(C24284y.m30494j(4, c24284y).size());
        List listM30494j = C24284y.m30494j(4, c24284y);
        int size = listM30494j.size();
        for (int i10 = 0; i10 < size; i10++) {
            C24284y c24284y2 = (C24284y) listM30494j.get(i10);
            if (abstractC1216k.m2117a(c24284y2.f82019g)) {
                this.f69556b.m2003b(c24284y2.f82019g);
            }
        }
    }
}
