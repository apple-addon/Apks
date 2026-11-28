package p456Vi;

import com.apple.android.music.common.C11931r;
import com.apple.android.music.storeapi.model.BagConfig;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Vi.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7234N implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24583a;

    /* JADX INFO: renamed from: b */
    public final Object f24584b;

    public /* synthetic */ C7234N(Object obj, int i10) {
        this.f24583a = i10;
        this.f24584b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f24584b;
        switch (this.f24583a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9707a((String) obj2, C7237Q.f24588b);
                break;
            default:
                BagConfig bagConfig = (BagConfig) obj;
                if (bagConfig != null) {
                    ((C11931r) obj2).f42896k = bagConfig;
                }
                break;
        }
        return Unit.f64582a;
    }
}
