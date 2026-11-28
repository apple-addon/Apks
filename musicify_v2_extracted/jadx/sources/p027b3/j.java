package p027b3;

import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p302oc.b;
import p308oi.p;
import p308oi.q;
import p383sc.k;
import p383sc.y;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35013b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f35012a = i10;
        this.f35013b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f35013b;
        switch (this.f35012a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && interfaceC6988n.j()) {
                    interfaceC6988n.I();
                } else {
                    ((q) obj3).invoke(new q(), interfaceC6988n, 0);
                }
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                int i10 = ConcertHubRoomFragment.f42801e;
                l.g(entities, "entities");
                ((ConcertHubRoomFragment) obj3).onLockupLongClicked(iIntValue, entities, null);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM = o.m(BR.thumbnailBGColor);
                float f10 = b.f67331a;
                y.c((k) obj3, (InterfaceC6988n) obj, iM);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ j(k kVar, int i10) {
        this.f35012a = 2;
        float f10 = b.f67331a;
        this.f35013b = kVar;
    }
}
