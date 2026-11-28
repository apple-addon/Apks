package p408Ta;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.mediaservices.amsuikit.pageview.controls.SMSInputKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p448Va.C7079u;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C24001T4;
import p920w0.C24201u0;
import p920w0.InterfaceC23960N4;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ta.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6392V implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21505a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f21506b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f21507c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f21508d;

    public /* synthetic */ C6392V(Serializable serializable, Object obj, int i10, int i11) {
        this.f21505a = i11;
        this.f21507c = serializable;
        this.f21508d = obj;
        this.f21506b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f21508d;
        Object obj4 = this.f21507c;
        int i10 = this.f21506b;
        switch (this.f21505a) {
            case 0:
                ((Integer) obj2).getClass();
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) obj4;
                C6398a0.m8654a(interfaceC21222a, (AbstractC6411h) obj3, i10, (InterfaceC25604n) obj, C13017o.m16738m(7));
                return Unit.f64582a;
            case 1:
                ((Integer) obj2).intValue();
                C7079u.m9615d((Pair) obj4, (C6428r) obj3, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                return Unit.f64582a;
            case 2:
                return SMSInputKt.SMSInputError$lambda$1((String) obj4, (InterfaceC4280i) obj3, i10, (InterfaceC25604n) obj, ((Integer) obj2).intValue());
            case 3:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                List list = (List) obj2;
                C19981l.m26525g(list, "list");
                ((C20227d) obj4).f65534i.invoke(Integer.valueOf(i10), (Relationship) obj3, list.get(iIntValue), num);
                return Unit.f64582a;
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(i10 | 1);
                C1852h c1852h = C24201u0.f81607a;
                C24001T4.m30336a((InterfaceC23960N4) obj4, (InterfaceC4280i) obj3, (InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C6392V(C20227d c20227d, int i10, Relationship relationship) {
        this.f21505a = 3;
        this.f21507c = c20227d;
        this.f21506b = i10;
        this.f21508d = relationship;
    }

    public /* synthetic */ C6392V(InterfaceC21222a interfaceC21222a, AbstractC6411h abstractC6411h, int i10, int i11) {
        this.f21505a = 0;
        this.f21507c = interfaceC21222a;
        this.f21508d = abstractC6411h;
        this.f21506b = i10;
    }

    public /* synthetic */ C6392V(InterfaceC23960N4 interfaceC23960N4, InterfaceC4280i interfaceC4280i, int i10) {
        this.f21505a = 4;
        C1852h c1852h = C24201u0.f81607a;
        this.f21507c = interfaceC23960N4;
        this.f21508d = interfaceC4280i;
        this.f21506b = i10;
    }
}
