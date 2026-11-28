package p437V;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p408Ta.C6423n;
import p448Va.C7069k;
import p803oi.InterfaceC21237p;
import p930wa.C24623o;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: V.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6945q implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23449a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f23450b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f23451c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f23452d;

    public /* synthetic */ C6945q(Object obj, int i10, Object obj2, int i11, int i12) {
        this.f23449a = i12;
        this.f23451c = obj;
        this.f23450b = i10;
        this.f23452d = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f23449a) {
            case 0:
                num.getClass();
                int iM16738m = C13017o.m16738m(1);
                ((C6946r) this.f23451c).mo8791h(this.f23450b, this.f23452d, interfaceC25604n, iM16738m);
                break;
            case 1:
                num.intValue();
                C7069k.m9606e((Pair) this.f23451c, (C6423n) this.f23452d, interfaceC25604n, C13017o.m16738m(this.f23450b | 1));
                break;
            default:
                num.getClass();
                int iM16738m2 = C13017o.m16738m(7);
                C24623o.m30669a((InterfaceC4280i) this.f23451c, this.f23450b, (List) this.f23452d, interfaceC25604n, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C6945q(Pair pair, C6423n c6423n, int i10) {
        this.f23449a = 1;
        this.f23451c = pair;
        this.f23452d = c6423n;
        this.f23450b = i10;
    }
}
