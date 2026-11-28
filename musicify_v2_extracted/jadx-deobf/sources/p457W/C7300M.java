package p457W;

import kotlin.jvm.internal.C19981l;
import p108F.C1180G;
import p108F.C1182I;
import p108F.C1188O;
import p757m1.InterfaceC20487O0;

/* JADX INFO: renamed from: W.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7300M implements InterfaceC20487O0 {

    /* JADX INFO: renamed from: a */
    public final C7290H f24745a;

    /* JADX INFO: renamed from: b */
    public final C1180G<Object> f24746b = C1188O.m2059a();

    public C7300M(C7290H c7290h) {
        this.f24745a = c7290h;
    }

    @Override // p757m1.InterfaceC20487O0
    /* JADX INFO: renamed from: a */
    public final void mo9766a(InterfaceC20487O0.a aVar) {
        C1180G<Object> c1180g = this.f24746b;
        c1180g.m2018c();
        C1182I<Object> c1182i = aVar.f66512a;
        Object[] objArr = c1182i.f3542b;
        long[] jArr = c1182i.f3543c;
        int i10 = c1182i.f3545e;
        while (i10 != Integer.MAX_VALUE) {
            int i11 = (int) ((jArr[i10] >> 31) & 2147483647L);
            Object obj = objArr[i10];
            Object objM9756b = this.f24745a.m9756b(obj);
            int iM2057a = c1180g.m2057a(objM9756b);
            int i12 = iM2057a >= 0 ? c1180g.f3532c[iM2057a] : 0;
            if (i12 == 7) {
                aVar.remove(obj);
            } else {
                c1180g.m2023h(i12 + 1, objM9756b);
            }
            i10 = i11;
        }
    }

    @Override // p757m1.InterfaceC20487O0
    /* JADX INFO: renamed from: b */
    public final boolean mo9767b(Object obj, Object obj2) {
        C7290H c7290h = this.f24745a;
        return C19981l.m26521c(c7290h.m9756b(obj), c7290h.m9756b(obj2));
    }
}
