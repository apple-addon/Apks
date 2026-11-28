package p457W;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p558b0.C9639T1;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: W.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7351s0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24932a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f24933b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24934c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f24935d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC8529f f24936e;

    public /* synthetic */ C7351s0(Object obj, Object obj2, InterfaceC8529f interfaceC8529f, int i10, int i11) {
        this.f24932a = i11;
        this.f24934c = obj;
        this.f24935d = obj2;
        this.f24936e = interfaceC8529f;
        this.f24933b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f24932a) {
            case 0:
                num.getClass();
                int iM16738m = C13017o.m16738m(this.f24933b | 1);
                ((C7357v0) this.f24934c).mo5326e(this.f24935d, (C1852h) this.f24936e, interfaceC25604n, iM16738m);
                break;
            default:
                num.intValue();
                ((C9639T1) this.f24934c).m14000b((Object[]) this.f24935d, (InterfaceC21233l) this.f24936e, interfaceC25604n, C13017o.m16738m(this.f24933b | 1));
                break;
        }
        return Unit.f64582a;
    }
}
