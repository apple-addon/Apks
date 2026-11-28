package Vi;

import android.view.View;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24261b;

    public /* synthetic */ K(Object obj, int i10) {
        this.f24260a = i10;
        this.f24261b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f24260a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                C2611h c2611h = Q.f24269b;
                String str = (String) this.f24261b;
                function.a(str, c2611h);
                function.a(str, c2611h);
                function.b(str, c2611h);
                break;
            case 1:
                ((PlayerMainFragment) this.f24261b).f46658h = ((View) obj).getHeight();
                break;
            default:
                ((nk.e) this.f24261b).cancel();
                break;
        }
        return Unit.f62964a;
    }
}
