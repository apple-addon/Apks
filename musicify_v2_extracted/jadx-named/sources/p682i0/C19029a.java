package p682i0;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p822q0.C21800g1;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: i0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C19029a implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f60949a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f60950b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC8529f f60951c;

    public /* synthetic */ C19029a(Object obj, InterfaceC8529f interfaceC8529f, int i10, int i11) {
        this.f60949a = i11;
        this.f60950b = obj;
        this.f60951c = interfaceC8529f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f60949a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                ((C19031c) this.f60950b).m25253b((InterfaceC21222a) this.f60951c, interfaceC25604n, C13017o.m16738m(7));
                break;
            default:
                int iM16738m = C13017o.m16738m(49);
                C21800g1.m28486a((C25665X) this.f60950b, (C1852h) this.f60951c, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
