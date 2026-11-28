package p731k8;

import com.apple.android.music.concerts.InterfaceC12265l;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.Ticket;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p282N8.InterfaceC3945q;
import p377S.InterfaceC5512A;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19719J implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List<Ticket> f63605a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC12265l f63606b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f63607c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f63608d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC3945q f63609e;

    /* JADX WARN: Multi-variable type inference failed */
    public C19719J(List<Ticket> list, InterfaceC12265l interfaceC12265l, InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC3945q interfaceC3945q) {
        this.f63605a = list;
        this.f63606b = interfaceC12265l;
        this.f63607c = interfaceC21233l;
        this.f63608d = interfaceC25623t0;
        this.f63609e = interfaceC3945q;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A ModalBottomSheet = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(ModalBottomSheet, "$this$ModalBottomSheet");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            DataProvider dataProvider = ((InterfaceC12265l.c) this.f63606b).f44096j;
            interfaceC25604n2.mo31810P(1129925614);
            InterfaceC21233l<String, Unit> interfaceC21233l = this.f63607c;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l);
            InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f63608d;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC25623t0);
            InterfaceC3945q interfaceC3945q = this.f63609e;
            boolean zMo31797C = zMo31809O2 | interfaceC25604n2.mo31797C(interfaceC3945q);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C19716I(interfaceC21233l, interfaceC25623t0, interfaceC3945q, 0);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C19808j2.m26312a(this.f63605a, dataProvider, (InterfaceC21233l) objMo31795A, this.f63607c, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
