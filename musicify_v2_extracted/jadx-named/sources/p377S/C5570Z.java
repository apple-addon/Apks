package p377S;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.mediaservices.amskit.bindings.accounts.CookieProvider;
import com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1720k;
import p149Gj.InterfaceC1719j;
import p419U0.C6544d;
import p438V0.InterfaceC6967M;
import p550ab.C8468b;
import p803oi.InterfaceC21233l;
import p930wa.C24577M;
import p985z1.C25669a0;

/* JADX INFO: renamed from: S.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5570Z implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18946a;

    public /* synthetic */ C5570Z(int i10) {
        this.f18946a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String str;
        switch (this.f18946a) {
            case 0:
                return Unit.f64582a;
            case 1:
                InterfaceC1719j matchResult = (InterfaceC1719j) obj;
                C19981l.m26525g(matchResult, "matchResult");
                C1720k c1720kM2936b = C24577M.f83789a.m2936b(matchResult.getValue());
                return (c1720kM2936b == null || (str = (String) ((C1720k.a) c1720kM2936b.m2932b()).get(2)) == null) ? matchResult.getValue() : str;
            case 2:
                C8468b it = (C8468b) obj;
                C19981l.m26525g(it, "it");
                return it.f29350a;
            case 3:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                return Unit.f64582a;
            case 4:
                return CookieProvider.getCookies$lambda$2$lambda$1((HTTPCookieImpl) obj);
            case 5:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9356v0(false);
                return Unit.f64582a;
            case 6:
                return Boolean.valueOf(((C6544d) obj) == null);
            default:
                String str2 = obj != null ? (String) obj : null;
                C19981l.m26522d(str2);
                return new C25669a0(str2);
        }
    }
}
