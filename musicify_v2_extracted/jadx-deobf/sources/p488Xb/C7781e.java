package p488Xb;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C2942A0;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p438V0.C7010r;
import p803oi.InterfaceC21238q;
import p888u1.C23401f;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Xb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7781e implements InterfaceC21238q<String, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f26579a;

    public C7781e(long j10) {
        this.f26579a = j10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(String str, InterfaceC25604n interfaceC25604n, Integer num) {
        String it = str;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(it, "it");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C2942A0.m4780b(C23401f.m29694b(R.drawable.list_item_favorite_icon, interfaceC25604n2, 54), null, C5589f1.m8212w(InterfaceC4280i.a.f14547a, null, 3), new C7010r(this.f26579a, 5), interfaceC25604n2, 28080, 32);
        }
        return Unit.f64582a;
    }
}
