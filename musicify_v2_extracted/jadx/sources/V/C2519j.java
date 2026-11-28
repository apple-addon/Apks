package V;

import com.apple.android.music.playback.player.mediasource.PurchaseAsset;
import com.apple.android.music.playback.player.mediasource.PurchaseItem;
import java.util.ArrayList;

/* JADX INFO: renamed from: V.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2519j implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23142b;

    public /* synthetic */ C2519j(Object obj, int i10) {
        this.f23141a = i10;
        this.f23142b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f23141a) {
            case 0:
                ((Integer) obj2).intValue();
                return (C2512c) ((p308oi.l) this.f23142b).invoke((InterfaceC2532x) obj);
            default:
                return PurchaseItem.assets$lambda$1((ArrayList) this.f23142b, (PurchaseAsset) obj, (boolean[]) obj2);
        }
    }
}
