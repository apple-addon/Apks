package S;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: S.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2054d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18728a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f18728a) {
            case 0:
                return Integer.valueOf(Math.round((1 + 0.0f) * ((((Integer) obj).intValue() + 0) / 2.0f)));
            case 1:
                ((Z2.S) obj).f27681e = (Z2.k1) obj2;
                return Unit.f62964a;
            case 2:
                return (p331q0.N) ((p331q0.M) obj2).f68984a.f69205e.getValue();
            case 3:
                ((Integer) obj2).getClass();
                p453w7.g0.b((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            default:
                long j10 = ((O1.r) obj2).f14412a;
                if (O1.r.a(j10, 8589934592L)) {
                    return 0;
                }
                if (O1.r.a(j10, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
        }
    }

    public /* synthetic */ C2054d(int i10, byte b10) {
        this.f18728a = i10;
    }
}
