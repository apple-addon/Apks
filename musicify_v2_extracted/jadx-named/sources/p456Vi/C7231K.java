package p456Vi;

import android.view.View;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p783nk.C20913e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Vi.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7231K implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24579a;

    /* JADX INFO: renamed from: b */
    public final Object f24580b;

    public /* synthetic */ C7231K(Object obj, int i10) {
        this.f24579a = i10;
        this.f24580b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24579a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                C7257h c7257h = C7237Q.f24588b;
                String str = (String) this.f24580b;
                function.m9707a(str, c7257h);
                function.m9707a(str, c7257h);
                function.m9708b(str, c7257h);
                break;
            case 1:
                ((PlayerMainFragment) this.f24580b).f47929h = ((View) obj).getHeight();
                break;
            default:
                ((C20913e) this.f24580b).cancel();
                break;
        }
        return Unit.f64582a;
    }
}
