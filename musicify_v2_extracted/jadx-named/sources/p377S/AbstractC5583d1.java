package p377S;

import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p757m1.C20535o;
import p786o1.InterfaceC20951B0;

/* JADX INFO: renamed from: S.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5583d1 extends InterfaceC4280i.c implements InterfaceC20951B0 {

    /* JADX INFO: renamed from: S.d1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC5583d1 {

        /* JADX INFO: renamed from: L */
        public C20535o f18971L;

        @Override // p786o1.InterfaceC20951B0
        /* JADX INFO: renamed from: q */
        public final Object mo8179q(InterfaceC4289c interfaceC4289c, Object obj) {
            C5567X0 c5567x0 = obj instanceof C5567X0 ? (C5567X0) obj : null;
            if (c5567x0 == null) {
                c5567x0 = new C5567X0(0);
            }
            c5567x0.f18944c = new AbstractC5527F.a(new AbstractC5572a.a(this.f18971L));
            return c5567x0;
        }
    }
}
