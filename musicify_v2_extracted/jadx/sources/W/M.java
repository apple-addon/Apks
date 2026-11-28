package W;

import p252m1.O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M implements O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f24425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.G<Object> f24426b = F.O.a();

    public M(H h3) {
        this.f24425a = h3;
    }

    @Override // p252m1.O0
    public final void a(O0.a aVar) {
        F.G<Object> g10 = this.f24426b;
        g10.c();
        F.I<Object> i10 = aVar.f64862a;
        Object[] objArr = i10.f3532b;
        long[] jArr = i10.f3533c;
        int i11 = i10.f3535e;
        while (i11 != Integer.MAX_VALUE) {
            int i12 = (int) ((jArr[i11] >> 31) & 2147483647L);
            Object obj = objArr[i11];
            Object objB = this.f24425a.b(obj);
            int iA = g10.a(objB);
            int i13 = iA >= 0 ? g10.f3522c[iA] : 0;
            if (i13 == 7) {
                aVar.remove(obj);
            } else {
                g10.h(i13 + 1, objB);
            }
            i11 = i12;
        }
    }

    @Override // p252m1.O0
    public final boolean b(Object obj, Object obj2) {
        H h3 = this.f24425a;
        return kotlin.jvm.internal.l.c(h3.b(obj), h3.b(obj2));
    }
}
