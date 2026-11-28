package p024b0;

import B0.b;
import Ck.W;
import F.H;
import F.K;
import F.P;
import kotlin.jvm.internal.l;
import p447w1.L;
import p506z0.A0;
import p506z0.C6989n0;
import p506z0.C6993p0;

/* JADX INFO: renamed from: b0.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2991b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34473b;

    public C2991b1(C3000e1 c3000e1) {
        this.f34472a = c3000e1;
        this.f34473b = new A0(-1);
    }

    public void b(int i10) {
        ((A0) this.f34473b).f(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(C6993p0 c6993p0) {
        V vD = ((K) this.f34473b).d(c6993p0);
        if (vD != 0) {
            boolean z10 = vD instanceof H;
            K k10 = (K) this.f34472a;
            if (!z10) {
                b.d(k10, (C6989n0) vD, new W(c6993p0, 9));
                return;
            }
            P p8 = (P) vD;
            Object[] objArr = p8.f3526a;
            int i10 = p8.f3527b;
            for (int i11 = 0; i11 < i10; i11++) {
                Object obj = objArr[i11];
                l.e(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                b.d(k10, (C6989n0) obj, new W(c6993p0, 9));
            }
        }
    }

    public C2991b1() {
        this.f34472a = b.b();
        this.f34473b = b.b();
    }

    public void a(L l) {
    }
}
