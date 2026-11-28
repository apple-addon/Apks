package p032Ba;

import com.apple.android.music.library3.librarypin.C13017o;
import java.time.LocalDateTime;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p389Sb.C5961U;
import p389Sb.C5968V;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Ba.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0330p implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1158a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1159b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1160c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1161d;

    public /* synthetic */ C0330p(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f1158a = i11;
        this.f1159b = obj;
        this.f1160c = obj2;
        this.f1161d = obj3;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f1158a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM16738m = C13017o.m16738m(385);
                ((C0280C) this.f1159b).m540n((String) this.f1160c, (C25665X) this.f1161d, interfaceC25604n, iM16738m);
                break;
            default:
                int iM16738m2 = C13017o.m16738m(1);
                C5961U.m8367b((InterfaceC4280i) this.f1159b, (C5968V.a) this.f1160c, (LocalDateTime) this.f1161d, interfaceC25604n, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }
}
