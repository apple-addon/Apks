package Vi;

import android.view.View;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24259b;

    public /* synthetic */ J(Object obj, int i10) {
        this.f24258a = i10;
        this.f24259b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f24258a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                C2611h c2611h = Q.f24269b;
                String str = (String) this.f24259b;
                function.a(str, c2611h);
                function.b(str, c2611h);
                break;
            default:
                View view = (View) obj;
                int width = view.getWidth();
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) this.f24259b;
                playerMainFragment.f46655f = width;
                int height = view.getHeight();
                playerMainFragment.f46657g = height;
                playerMainFragment.f46640V.setPlayerSize(playerMainFragment.f46655f, height);
                break;
        }
        return Unit.f62964a;
    }
}
