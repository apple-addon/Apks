package p032Ba;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p294O0.InterfaceC4274c;
import p295O1.C4296j;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ba.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0306b0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1062a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1063b;

    public /* synthetic */ C0306b0(C0322j0 c0322j0, int i10) {
        this.f1063b = c0322j0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1062a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(7);
                ((C0322j0) this.f1063b).m546a((InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
            default:
                int i10 = (int) (((C4298l) obj).f14589a >> 32);
                return new C4296j((((long) ((InterfaceC4274c.b) this.f1063b).mo6429a(0, i10, (EnumC4300n) obj2)) << 32) | (((long) 0) & 4294967295L));
        }
    }

    public /* synthetic */ C0306b0(InterfaceC4274c.b bVar) {
        this.f1063b = bVar;
    }
}
