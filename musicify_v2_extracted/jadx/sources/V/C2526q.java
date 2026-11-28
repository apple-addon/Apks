package V;

import Ta.C2389n;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p456wa.C6694o;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: V.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2526q implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23154d;

    public /* synthetic */ C2526q(Object obj, int i10, Object obj2, int i11, int i12) {
        this.f23151a = i12;
        this.f23153c = obj;
        this.f23152b = i10;
        this.f23154d = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f23151a) {
            case 0:
                num.getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                ((r) this.f23153c).h(this.f23152b, this.f23154d, interfaceC6988n, iM);
                break;
            case 1:
                num.intValue();
                Va.k.e((Pair) this.f23153c, (C2389n) this.f23154d, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(this.f23152b | 1));
                break;
            default:
                num.getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(7);
                C6694o.a((O0.i) this.f23153c, this.f23152b, (List) this.f23154d, interfaceC6988n, iM2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C2526q(Pair pair, C2389n c2389n, int i10) {
        this.f23151a = 1;
        this.f23153c = pair;
        this.f23154d = c2389n;
        this.f23152b = i10;
    }
}
