package p927w7;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p368Rb.C5068n;
import p438V0.C7017y;
import p488Xb.C7782f;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w7.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24338S implements InterfaceC21238q<String, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f82243a;

    public C24338S(MediaEntity mediaEntity) {
        this.f82243a = mediaEntity;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(String str, InterfaceC25604n interfaceC25604n, Integer num) {
        String title = str;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(title, "title");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(title) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25519E1 c25519e1 = C5068n.f17225d;
            C7782f.m10248a(null, title, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36263q.m24823d(interfaceC25604n2), 1, 0, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36202l, 0L, C7017y.m9469b(((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36202l, 0.6f), false, this.f82243a.isExplicit(), null, interfaceC25604n2, ((iIntValue << 3) & 112) | 3072, 1361);
        }
        return Unit.f64582a;
    }
}
