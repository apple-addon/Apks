package a2;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Z1.d {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f28680n0;

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
        Iterator<Object> it = this.f27594m0.iterator();
        while (it.hasNext()) {
            Z1.a aVarB = this.f27592k0.b(it.next());
            aVarB.g();
            Object obj = this.f27522N;
            if (obj != null) {
                aVarB.o(obj);
            } else {
                Object obj2 = this.f27523O;
                if (obj2 != null) {
                    aVarB.f27542d0 = Z1.f.b.START_TO_END;
                    aVarB.f27523O = obj2;
                } else {
                    aVarB.o(0);
                }
            }
            Object obj3 = this.f27524P;
            if (obj3 != null) {
                aVarB.f27542d0 = Z1.f.b.END_TO_START;
                aVarB.f27524P = obj3;
            } else {
                Object obj4 = this.f27525Q;
                if (obj4 != null) {
                    aVarB.i(obj4);
                } else {
                    aVarB.i(0);
                }
            }
            float f10 = this.f28680n0;
            if (f10 != 0.5f) {
                aVarB.f27549h = f10;
            }
        }
    }
}
