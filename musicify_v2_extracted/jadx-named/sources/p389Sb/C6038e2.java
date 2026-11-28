package p389Sb;

import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.e2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6038e2 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f20394a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<C0280C.d> f20395b;

    public C6038e2(String str, List<C0280C.d> list) {
        this.f20394a = str;
        this.f20395b = list;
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
            C0280C c0280c = C0280C.f970a;
            List<C0280C.d> list = this.f20395b;
            c0280c.m530d(this.f20394a, list != null ? list.size() : 0, interfaceC25604n2, C13449BR.showDescription, 0);
        }
        return Unit.f64582a;
    }
}
