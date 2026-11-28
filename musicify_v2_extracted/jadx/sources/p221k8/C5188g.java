package p221k8;

import E1.M;
import F3.m;
import O0.i;
import Rb.n;
import S.C2062f1;
import U.InterfaceC2404d;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.concerts.c;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.F;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: k8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5188g implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f62363a;

    public C5188g(c cVar) {
        this.f62363a = cVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            c.C0512c c0512c = (c.C0512c) this.f62363a;
            String artworkBGColor = c0512c.f42877a.getArtworkBGColor();
            C2558y c2558y = artworkBGColor != null ? new C2558y(m.c(F.o(artworkBGColor))) : null;
            String strS = O1.q.s(interfaceC6988n2, R.string.upcoming_concerts);
            MediaEntity mediaEntity = c0512c.f42877a;
            C5173b.a(null, mediaEntity.getImageUrl(), c2558y, strS, mediaEntity.getTitle(), interfaceC6988n2, 0);
            M.c(C2062f1.f(i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
        }
        return Unit.f62964a;
    }
}
