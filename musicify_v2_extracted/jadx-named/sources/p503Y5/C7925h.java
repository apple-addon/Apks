package p503Y5;

import bi.C10086y;
import com.apple.android.music.library3.C12947Q0;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.C4287a;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p483X5.C7672k;
import p708j6.InterfaceC19322h;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20482M;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Y5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7925h implements InterfaceC19322h, InterfaceC20482M {

    /* JADX INFO: renamed from: a */
    public final C4901y0 f27114a = C4903z0.m7132a(new C4287a(C7940w.f27151a));

    /* JADX INFO: renamed from: Y5.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f27115a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC20556y0 abstractC20556y0) {
            super(1);
            this.f27115a = abstractC20556y0;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            aVar.m27094h(this.f27115a, 0, 0, 0.0f);
            return Unit.f64582a;
        }
    }

    @Override // p708j6.InterfaceC19322h
    /* JADX INFO: renamed from: a */
    public final Object mo10388a(C7672k c7672k) {
        return C12947Q0.m16692v(new C7926i(this.f27114a), c7672k);
    }

    @Override // p757m1.InterfaceC20482M
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo10391o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        C4287a c4287a = new C4287a(j10);
        C4901y0 c4901y0 = this.f27114a;
        c4901y0.getClass();
        c4901y0.m7131j(null, c4287a);
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new a(abstractC20556y0Mo27057z));
    }
}
