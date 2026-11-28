package p389Sb;

import bi.C10086y;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p420U1.C6552F;
import p420U1.C6572q;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6179y0 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f20828a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6552F f20829b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6572q f20830c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f20831d;

    /* JADX INFO: renamed from: Sb.y0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6552F f20832a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f20833b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LinkedHashMap f20834c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6552F c6552f, List list, LinkedHashMap linkedHashMap) {
            super(1);
            this.f20832a = c6552f;
            this.f20833b = list;
            this.f20834c = linkedHashMap;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            LinkedHashMap linkedHashMap = this.f20834c;
            this.f20832a.m8845e(aVar, this.f20833b, linkedHashMap);
            return Unit.f64582a;
        }
    }

    public C6179y0(InterfaceC25623t0 interfaceC25623t0, C6552F c6552f, C6572q c6572q, InterfaceC25623t0 interfaceC25623t1) {
        this.f20828a = interfaceC25623t0;
        this.f20829b = c6552f;
        this.f20830c = c6572q;
        this.f20831d = interfaceC25623t1;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f20828a.getValue();
        long jM8846f = this.f20829b.m8846f(j10, interfaceC20514d0.getLayoutDirection(), this.f20830c, list, linkedHashMap);
        this.f20831d.getValue();
        return interfaceC20514d0.mo9770G0((int) (jM8846f >> 32), (int) (jM8846f & 4294967295L), C10086y.f36820a, new a(this.f20829b, list, linkedHashMap));
    }
}
