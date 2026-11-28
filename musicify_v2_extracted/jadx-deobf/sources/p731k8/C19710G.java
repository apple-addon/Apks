package p731k8;

import com.apple.android.music.concerts.InterfaceC12265l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.C15493F;
import java.time.LocalDateTime;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p112F3.C1255m;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p418U.InterfaceC6518d;
import p438V0.C7017y;
import p568bc.C9927l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19710G implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC12265l f63576a;

    public C19710G(InterfaceC12265l interfaceC12265l) {
        this.f63576a = interfaceC12265l;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC12265l.c cVar = (InterfaceC12265l.c) this.f63576a;
            String artworkBGColor = cVar.f44091e.getArtworkBGColor();
            C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
            MediaEntity mediaEntity = cVar.f44091e;
            String imageUrl = mediaEntity.getImageUrl();
            LocalDateTime localDateTime = cVar.f44088b;
            String title = mediaEntity.getTitle();
            if (title == null) {
                title = cVar.f44087a;
            }
            C19848w.m26329a(null, imageUrl, c7017y, localDateTime, title, interfaceC25604n2, 0);
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
