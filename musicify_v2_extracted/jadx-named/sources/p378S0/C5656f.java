package p378S0;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.InterfaceC4289c;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p753lh.C20394f;
import p786o1.C20962H;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5656f implements InterfaceC4289c {

    /* JADX INFO: renamed from: a */
    public InterfaceC5652b f19163a = C5666p.f19179a;

    /* JADX INFO: renamed from: b */
    public C20394f f19164b;

    /* JADX INFO: renamed from: c */
    public C20962H f19165c;

    /* JADX INFO: renamed from: d */
    public C5654d.a f19166d;

    /* JADX INFO: renamed from: S0.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<InterfaceC7566c, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<InterfaceC7568e, Unit> f19167a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super InterfaceC7568e, Unit> interfaceC21233l) {
            super(1);
            this.f19167a = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC7566c interfaceC7566c) {
            InterfaceC7566c interfaceC7566c2 = interfaceC7566c;
            this.f19167a.invoke(interfaceC7566c2);
            interfaceC7566c2.mo10035Z1();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C20394f m8253b(InterfaceC21233l<? super InterfaceC7568e, Unit> interfaceC21233l) {
        return m8254d(new a(interfaceC21233l));
    }

    /* JADX INFO: renamed from: d */
    public final C20394f m8254d(InterfaceC21233l<? super InterfaceC7566c, Unit> interfaceC21233l) {
        C20394f c20394f = new C20394f();
        c20394f.f66154a = interfaceC21233l;
        this.f19164b = c20394f;
        return c20394f;
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f19163a.getDensity().getDensity();
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f19163a.getDensity().mo6325y1();
    }
}
