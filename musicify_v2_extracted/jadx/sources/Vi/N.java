package Vi;

import com.apple.android.music.storeapi.model.BagConfig;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24265b;

    public /* synthetic */ N(Object obj, int i10) {
        this.f24264a = i10;
        this.f24265b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f24265b;
        switch (this.f24264a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.a((String) obj2, Q.f24269b);
                break;
            default:
                BagConfig bagConfig = (BagConfig) obj;
                if (bagConfig != null) {
                    ((com.apple.android.music.common.r) obj2).f41703k = bagConfig;
                }
                break;
        }
        return Unit.f62964a;
    }
}
