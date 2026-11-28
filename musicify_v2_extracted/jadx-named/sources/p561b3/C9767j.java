package p561b3;

import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import sc.C23170k;
import sc.C23184y;

/* JADX INFO: renamed from: b3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9767j implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35556a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f35557b;

    public /* synthetic */ C9767j(Object obj, int i10) {
        this.f35556a = i10;
        this.f35557b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f35557b;
        switch (this.f35556a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    ((InterfaceC21238q) obj3).invoke(new C9774q(), interfaceC25604n, 0);
                }
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                int i10 = ConcertHubRoomFragment.f44008e;
                C19981l.m26525g(entities, "entities");
                ((ConcertHubRoomFragment) obj3).onLockupLongClicked(iIntValue, entities, null);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(C13449BR.thumbnailBGColor);
                float f10 = C21181b.f69006a;
                C23184y.m29479c((C23170k) obj3, (InterfaceC25604n) obj, iM16738m);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C9767j(C23170k c23170k, int i10) {
        this.f35556a = 2;
        float f10 = C21181b.f69006a;
        this.f35557b = c23170k;
    }
}
