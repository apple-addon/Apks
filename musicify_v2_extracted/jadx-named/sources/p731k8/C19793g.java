package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.concerts.InterfaceC12256c;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.C15493F;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p112F3.C1255m;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5589f1;
import p418U.InterfaceC6518d;
import p438V0.C7017y;
import p568bc.C9927l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19793g implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC12256c f63977a;

    public C19793g(InterfaceC12256c interfaceC12256c) {
        this.f63977a = interfaceC12256c;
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
            InterfaceC12256c.c cVar = (InterfaceC12256c.c) this.f63977a;
            String artworkBGColor = cVar.f44084a.getArtworkBGColor();
            C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
            String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.upcoming_concerts);
            MediaEntity mediaEntity = cVar.f44084a;
            C19773b.m26300a(null, mediaEntity.getImageUrl(), c7017y, strM6520s, mediaEntity.getTitle(), interfaceC25604n2, 0);
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
