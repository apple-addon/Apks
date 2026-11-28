package p456Vi;

import android.view.View;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Vi.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7230J implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24577a;

    /* JADX INFO: renamed from: b */
    public final Object f24578b;

    public /* synthetic */ C7230J(Object obj, int i10) {
        this.f24577a = i10;
        this.f24578b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24577a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                C7257h c7257h = C7237Q.f24588b;
                String str = (String) this.f24578b;
                function.m9707a(str, c7257h);
                function.m9708b(str, c7257h);
                break;
            default:
                View view = (View) obj;
                int width = view.getWidth();
                PlayerMainFragment playerMainFragment = (PlayerMainFragment) this.f24578b;
                playerMainFragment.f47926f = width;
                int height = view.getHeight();
                playerMainFragment.f47928g = height;
                playerMainFragment.f47911V.setPlayerSize(playerMainFragment.f47926f, height);
                break;
        }
        return Unit.f64582a;
    }
}
