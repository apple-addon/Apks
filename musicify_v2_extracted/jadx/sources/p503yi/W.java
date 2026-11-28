package p503yi;

import B0.b;
import F.K;
import java.util.ArrayList;
import p308oi.a;
import p506z0.C6963d0;
import p506z0.C6966e0;
import p506z0.I0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f85693b;

    public /* synthetic */ W(Object obj, int i10) {
        this.f85692a = i10;
        this.f85693b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f85692a) {
            case 0:
                X x10 = (X) this.f85693b;
                return x10.w(x10.v(), null);
            default:
                I0 i10 = (I0) this.f85693b;
                K k10 = new K(i10.f85888a.size());
                ArrayList arrayList = i10.f85888a;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C6966e0 c6966e0 = (C6966e0) arrayList.get(i11);
                    Object obj = c6966e0.f86015b;
                    int i12 = c6966e0.f86014a;
                    b.a(k10, obj != null ? new C6963d0(Integer.valueOf(i12), c6966e0.f86015b) : Integer.valueOf(i12), c6966e0);
                }
                return new b(k10);
        }
    }
}
