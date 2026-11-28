package X2;

import kotlin.Unit;
import p446w0.A5;
import p456wa.y0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25539c;

    public /* synthetic */ u(int i10, int i11, Object obj, Object obj2) {
        this.f25537a = i11;
        this.f25539c = obj;
        this.f25538b = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f25537a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM = com.apple.android.music.library3.librarypin.o.m(49);
                H1.n.d((p114f3.a) this.f25539c, (H0.h) this.f25538b, interfaceC6988n, iM);
                break;
            case 1:
                int iM2 = com.apple.android.music.library3.librarypin.o.m(7);
                ((A5) this.f25539c).a((H0.h) this.f25538b, interfaceC6988n, iM2);
                break;
            default:
                y0.a(com.apple.android.music.library3.librarypin.o.m(1), (O0.i.a) this.f25539c, (String) this.f25538b, interfaceC6988n);
                break;
        }
        return Unit.f62964a;
    }
}
