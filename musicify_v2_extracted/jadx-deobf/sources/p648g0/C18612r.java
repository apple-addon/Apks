package p648g0;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p731k8.C19715H1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: g0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18612r implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f59989a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f59990b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f59991c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC8529f f59992d;

    public /* synthetic */ C18612r(InterfaceC4280i interfaceC4280i, InterfaceC8529f interfaceC8529f, int i10, int i11) {
        this.f59989a = i11;
        this.f59990b = interfaceC4280i;
        this.f59992d = interfaceC8529f;
        this.f59991c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f59989a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM16738m = C13017o.m16738m(this.f59991c | 1);
                C18615u.m24741b(this.f59990b, (C1852h) this.f59992d, interfaceC25604n, iM16738m);
                break;
            default:
                C19715H1.m26281a(C13017o.m16738m(this.f59991c | 1), this.f59990b, (InterfaceC21222a) this.f59992d, interfaceC25604n);
                break;
        }
        return Unit.f64582a;
    }
}
