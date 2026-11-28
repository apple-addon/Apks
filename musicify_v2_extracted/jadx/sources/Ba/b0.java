package Ba;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1080a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1081b;

    public /* synthetic */ b0(j0 j0Var, int i10) {
        this.f1081b = j0Var;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1080a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(7);
                ((j0) this.f1081b).a((InterfaceC6988n) obj, iM);
                return Unit.f62964a;
            default:
                int i10 = (int) (((O1.l) obj).f14406a >> 32);
                return new O1.j((((long) ((O0.c.b) this.f1081b).a(0, i10, (O1.n) obj2)) << 32) | (((long) 0) & 4294967295L));
        }
    }

    public /* synthetic */ b0(O0.c.b bVar) {
        this.f1081b = bVar;
    }
}
