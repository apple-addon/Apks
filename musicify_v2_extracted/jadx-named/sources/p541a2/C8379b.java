package p541a2;

import java.util.Iterator;
import p519Z1.C8042a;
import p519Z1.C8045d;
import p519Z1.C8047f;

/* JADX INFO: renamed from: a2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8379b extends C8045d {

    /* JADX INFO: renamed from: n0 */
    public float f29089n0;

    @Override // p519Z1.C8045d, p519Z1.C8042a, p519Z1.InterfaceC8046e
    public final void apply() {
        Iterator<Object> it = this.f27985m0.iterator();
        while (it.hasNext()) {
            C8042a c8042aM10596b = this.f27983k0.m10596b(it.next());
            c8042aM10596b.m10572h();
            Object obj = this.f27914R;
            if (obj != null) {
                c8042aM10596b.m10580p(obj);
            } else {
                Object obj2 = this.f27915S;
                if (obj2 != null) {
                    c8042aM10596b.f27930d0 = C8047f.b.TOP_TO_BOTTOM;
                    c8042aM10596b.f27915S = obj2;
                } else {
                    c8042aM10596b.m10580p(0);
                }
            }
            Object obj3 = this.f27917U;
            if (obj3 != null) {
                c8042aM10596b.f27930d0 = C8047f.b.BOTTOM_TO_TOP;
                c8042aM10596b.f27917U = obj3;
            } else {
                Object obj4 = this.f27918V;
                if (obj4 != null) {
                    c8042aM10596b.m10569e(obj4);
                } else {
                    c8042aM10596b.m10569e(0);
                }
            }
            float f10 = this.f29089n0;
            if (f10 != 0.5f) {
                c8042aM10596b.f27939i = f10;
            }
        }
    }
}
