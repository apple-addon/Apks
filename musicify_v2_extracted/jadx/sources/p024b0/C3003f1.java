package p024b0;

import E8.a;
import O0.i;
import Pj.c;
import Pj.k;
import T0.C2337e;
import com.google.android.exoplayer2.util.Log;
import p233l0.InterfaceC5296o;
import p506z0.A0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b0.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3003f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC7000t0 f34503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2991b1 f34504b = new C2991b1(new C3000e1(0, this, C3003f1.class, "scheduleHide", "scheduleHide()V", 0));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2994c1 f34505c = new InterfaceC5296o() { // from class: b0.c1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // p233l0.InterfaceC5296o
        public final int a(int i10, int i11) {
            C3003f1 c3003f1 = this.f34481a;
            return i10 == ((A0) c3003f1.f34504b.f34473b).p() ? i11 : ((Character) c3003f1.f34503a.getValue()).charValue();
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f34506d = C2337e.a(i.a.f14365a, new a(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f34507e = k.a(Log.LOG_LEVEL_OFF, 6, null);

    /* JADX WARN: Type inference failed for: r7v1, types: [b0.c1] */
    public C3003f1(InterfaceC7000t0 interfaceC7000t0) {
        this.f34503a = interfaceC7000t0;
    }
}
