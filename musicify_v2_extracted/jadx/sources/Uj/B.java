package Uj;

import Nj.M0;
import p507z1.a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22904a;

    public /* synthetic */ B(int i10) {
        this.f22904a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22904a) {
            case 0:
                H h3 = (H) obj;
                ei.e.a aVar = (ei.e.a) obj2;
                if (aVar instanceof M0) {
                    M0<Object> m10 = (M0) aVar;
                    Object objF0 = m10.f0(h3.f22915a);
                    int i10 = h3.f22918d;
                    h3.f22916b[i10] = objF0;
                    h3.f22918d = i10 + 1;
                    h3.f22917c[i10] = m10;
                }
                return h3;
            default:
                return ((a0) obj2).f86336a;
        }
    }
}
