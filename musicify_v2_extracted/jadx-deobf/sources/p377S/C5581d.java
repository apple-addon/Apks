package p377S;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p295O1.C4304r;
import p520Z2.C8084S;
import p520Z2.InterfaceC8132k1;
import p803oi.InterfaceC21237p;
import p822q0.C21753M;
import p822q0.EnumC21755N;
import p927w7.C24359g0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5581d implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18969a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f18969a) {
            case 0:
                return Integer.valueOf(Math.round((1 + 0.0f) * ((((Integer) obj).intValue() + 0) / 2.0f)));
            case 1:
                ((C8084S) obj).f28073e = (InterfaceC8132k1) obj2;
                return Unit.f64582a;
            case 2:
                return (EnumC21755N) ((C21753M) obj2).f70681a.f70905e.getValue();
            case 3:
                ((Integer) obj2).getClass();
                C24359g0.m30551b((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            default:
                long j10 = ((C4304r) obj2).f14595a;
                if (C4304r.m6523a(j10, 8589934592L)) {
                    return 0;
                }
                if (C4304r.m6523a(j10, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
        }
    }

    public /* synthetic */ C5581d(int i10, byte b10) {
        this.f18969a = i10;
    }
}
