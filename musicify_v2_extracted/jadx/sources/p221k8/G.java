package p221k8;

import E1.M;
import F3.m;
import O0.i;
import Rb.n;
import S.C2062f1;
import U.InterfaceC2404d;
import V0.C2558y;
import com.apple.android.music.concerts.l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.F;
import java.time.LocalDateTime;
import kotlin.Unit;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f61970a;

    public G(l lVar) {
        this.f61970a = lVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            l.c cVar = (l.c) this.f61970a;
            String artworkBGColor = cVar.f42884e.getArtworkBGColor();
            C2558y c2558y = artworkBGColor != null ? new C2558y(m.c(F.o(artworkBGColor))) : null;
            MediaEntity mediaEntity = cVar.f42884e;
            String imageUrl = mediaEntity.getImageUrl();
            LocalDateTime localDateTime = cVar.f42881b;
            String title = mediaEntity.getTitle();
            if (title == null) {
                title = cVar.f42880a;
            }
            C5235w.a(null, imageUrl, c2558y, localDateTime, title, interfaceC6988n2, 0);
            M.c(C2062f1.f(i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
        }
        return Unit.f62964a;
    }
}
