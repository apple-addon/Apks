package a2;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Z1.d {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f28681n0;

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
        Iterator<Object> it = this.f27594m0.iterator();
        while (it.hasNext()) {
            Z1.a aVarB = this.f27592k0.b(it.next());
            aVarB.h();
            Object obj = this.f27526R;
            if (obj != null) {
                aVarB.p(obj);
            } else {
                Object obj2 = this.f27527S;
                if (obj2 != null) {
                    aVarB.f27542d0 = Z1.f.b.TOP_TO_BOTTOM;
                    aVarB.f27527S = obj2;
                } else {
                    aVarB.p(0);
                }
            }
            Object obj3 = this.f27529U;
            if (obj3 != null) {
                aVarB.f27542d0 = Z1.f.b.BOTTOM_TO_TOP;
                aVarB.f27529U = obj3;
            } else {
                Object obj4 = this.f27530V;
                if (obj4 != null) {
                    aVarB.e(obj4);
                } else {
                    aVarB.e(0);
                }
            }
            float f10 = this.f28681n0;
            if (f10 != 0.5f) {
                aVarB.f27551i = f10;
            }
        }
    }
}
