package S;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.mediaservices.amskit.bindings.accounts.CookieProvider;
import com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieImpl;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18705a;

    public /* synthetic */ Z(int i10) {
        this.f18705a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String str;
        switch (this.f18705a) {
            case 0:
                return Unit.f62964a;
            case 1:
                Gj.j matchResult = (Gj.j) obj;
                kotlin.jvm.internal.l.g(matchResult, "matchResult");
                Gj.k kVarB = p456wa.M.f81948a.b(matchResult.getValue());
                return (kVarB == null || (str = (String) ((Gj.k.a) kVarB.b()).get(2)) == null) ? matchResult.getValue() : str;
            case 2:
                p013ab.b it = (p013ab.b) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it.f28939a;
            case 3:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                return Unit.f62964a;
            case 4:
                return CookieProvider.getCookies$lambda$2$lambda$1((HTTPCookieImpl) obj);
            case 5:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.v0(false);
                return Unit.f62964a;
            case 6:
                return Boolean.valueOf(((U0.d) obj) == null);
            default:
                String str2 = obj != null ? (String) obj : null;
                kotlin.jvm.internal.l.d(str2);
                return new p507z1.a0(str2);
        }
    }
}
