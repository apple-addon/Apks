package Sb;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19960a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19962c;

    public /* synthetic */ Y0(int i10, int i11, p308oi.a aVar) {
        this.f19961b = i10;
        this.f19962c = aVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f19960a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                Z0.a((O0.i) this.f19962c, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(this.f19961b | 1));
                break;
            default:
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                p057cb.L0.b((p308oi.a) this.f19962c, this.f19961b, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ Y0(O0.i iVar, int i10) {
        this.f19962c = iVar;
        this.f19961b = i10;
    }
}
