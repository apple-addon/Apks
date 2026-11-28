package K;

import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f9506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f9508d;

    public /* synthetic */ N(O0.i iVar, InterfaceC2826f interfaceC2826f, int i10, int i11) {
        this.f9505a = i11;
        this.f9506b = iVar;
        this.f9508d = interfaceC2826f;
        this.f9507c = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f9505a) {
            case 0:
                num.intValue();
                H1.n.c(this.f9506b, (p308oi.l) this.f9508d, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(this.f9507c | 1));
                break;
            default:
                num.getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f9507c | 1);
                p132g0.h.a(this.f9506b, (H0.h) this.f9508d, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }
}
