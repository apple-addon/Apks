package p437V;

import com.apple.android.music.playback.player.mediasource.PurchaseAsset;
import com.apple.android.music.playback.player.mediasource.PurchaseItem;
import java.util.ArrayList;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: V.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6938j implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23439a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23440b;

    public /* synthetic */ C6938j(Object obj, int i10) {
        this.f23439a = i10;
        this.f23440b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f23439a) {
            case 0:
                ((Integer) obj2).intValue();
                return (C6929c) ((InterfaceC21233l) this.f23440b).invoke((InterfaceC6952x) obj);
            default:
                return PurchaseItem.assets$lambda$1((ArrayList) this.f23440b, (PurchaseAsset) obj, (boolean[]) obj2);
        }
    }
}
