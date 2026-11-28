package S;

import Sb.C2193f5;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p507z1.AbstractC7027o;

/* JADX INFO: renamed from: S.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2051c implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18726a;

    public /* synthetic */ C2051c(int i10) {
        this.f18726a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f18726a) {
            case 0:
                return Integer.valueOf(Math.round((1 + (((O1.n) obj2) != O1.n.Ltr ? 1.0f * (-1) : 1.0f)) * ((((Integer) obj).intValue() + 0) / 2.0f)));
            case 1:
                ((Integer) obj2).getClass();
                C2193f5.e((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            case 2:
                ((Z2.S) obj).f27680d = ((O1.h) obj2).f14399a;
                return Unit.f62964a;
            case 3:
                ((Integer) obj2).getClass();
                p456wa.y0.c((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            default:
                AbstractC7027o.a aVar = (AbstractC7027o.a) obj2;
                return p042bi.o.p(aVar.f86384a, p507z1.H.a(aVar.f86385b, p507z1.H.f86256j, (L0.w) obj));
        }
    }

    public /* synthetic */ C2051c(int i10, int i11) {
        this.f18726a = i11;
    }
}
