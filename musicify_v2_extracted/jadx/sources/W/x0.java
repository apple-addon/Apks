package W;

import C3.C0984b;
import kotlin.Unit;
import p331q0.W0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.h f24642b;

    public /* synthetic */ x0(H0.h hVar, int i10, int i11) {
        this.f24641a = i11;
        this.f24642b = hVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f24641a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C0984b.c(this.f24642b, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(7));
                break;
            default:
                W0.d(this.f24642b, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }
}
