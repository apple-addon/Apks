package p541a2;

import java.util.Iterator;
import p519Z1.C8042a;
import p519Z1.C8045d;
import p519Z1.C8047f;

/* JADX INFO: renamed from: a2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8378a extends C8045d {

    /* JADX INFO: renamed from: n0 */
    public float f29088n0;

    @Override // p519Z1.C8045d, p519Z1.C8042a, p519Z1.InterfaceC8046e
    public final void apply() {
        Iterator<Object> it = this.f27985m0.iterator();
        while (it.hasNext()) {
            C8042a c8042aM10596b = this.f27983k0.m10596b(it.next());
            c8042aM10596b.m10571g();
            Object obj = this.f27910N;
            if (obj != null) {
                c8042aM10596b.m10579o(obj);
            } else {
                Object obj2 = this.f27911O;
                if (obj2 != null) {
                    c8042aM10596b.f27930d0 = C8047f.b.START_TO_END;
                    c8042aM10596b.f27911O = obj2;
                } else {
                    c8042aM10596b.m10579o(0);
                }
            }
            Object obj3 = this.f27912P;
            if (obj3 != null) {
                c8042aM10596b.f27930d0 = C8047f.b.END_TO_START;
                c8042aM10596b.f27912P = obj3;
            } else {
                Object obj4 = this.f27913Q;
                if (obj4 != null) {
                    c8042aM10596b.m10573i(obj4);
                } else {
                    c8042aM10596b.m10573i(0);
                }
            }
            float f10 = this.f29088n0;
            if (f10 != 0.5f) {
                c8042aM10596b.f27937h = f10;
            }
        }
    }
}
