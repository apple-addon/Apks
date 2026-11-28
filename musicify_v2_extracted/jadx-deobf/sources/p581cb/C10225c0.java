package p581cb;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction;
import kotlin.Unit;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: cb.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10225c0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37520a;

    public /* synthetic */ C10225c0(int i10) {
        this.f37520a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37520a) {
            case 0:
                ((Boolean) obj).booleanValue();
                ((Boolean) obj2).booleanValue();
                return Unit.f64582a;
            default:
                return AppleBuyAction.Companion.makeFactory$lambda$1((AMSAnyMap) obj, (WebClientContext) obj2);
        }
    }
}
