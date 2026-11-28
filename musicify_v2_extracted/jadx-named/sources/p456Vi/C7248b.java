package p456Vi;

import androidx.lifecycle.AbstractC9138H;
import com.apple.android.music.common.views.AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1;
import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Vi.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7248b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24615a;

    /* JADX INFO: renamed from: b */
    public final Object f24616b;

    /* JADX INFO: renamed from: c */
    public final Object f24617c;

    public /* synthetic */ C7248b(Object obj, int i10, Object obj2) {
        this.f24615a = i10;
        this.f24616b = obj;
        this.f24617c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C7257h c7257h;
        switch (this.f24615a) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                C7251c0 c7251c0 = (C7251c0) this.f24616b;
                if (c7251c0 != null && (c7257h = (C7257h) c7251c0.f24620a.get(Integer.valueOf(iIntValue))) != null) {
                    return c7257h;
                }
                if (iIntValue >= 0) {
                    C7257h[] c7257hArr = (C7257h[]) this.f24617c;
                    if (iIntValue < c7257hArr.length) {
                        return c7257hArr[iIntValue];
                    }
                }
                return C7257h.f24634e;
            default:
                ((AbstractC9138H) this.f24616b).removeObserver((AwaitViewSuspendablesKt$awaitUnhandledEvent$2$observer$1) this.f24617c);
                return Unit.f64582a;
        }
    }
}
