package p389Sb;

import com.apple.android.music.settings2.model.AbstractC15100b;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p296O2.AbstractC4310e;
import p418U.InterfaceC6518d;
import p712ja.C19374E0;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.l2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6090l2 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC15100b.b f20564a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC4310e f20565b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19374E0 f20566c;

    public C6090l2(AbstractC15100b.b bVar, AbstractC4310e abstractC4310e, C19374E0 c19374e0) {
        this.f20564a = bVar;
        this.f20565b = abstractC4310e;
        this.f20566c = c19374e0;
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
            C6132r2.m8439a(this.f20564a, this.f20565b, this.f20566c, null, interfaceC25604n2, 0, 8);
        }
        return Unit.f64582a;
    }
}
