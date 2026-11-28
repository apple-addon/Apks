package p170I;

import com.apple.android.music.profiles.AbstractC14074W;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.viewmodel.EnumC15621h;
import kotlin.Unit;
import p292Nj.C4068O;
import p326Pb.C4599a;
import p803oi.InterfaceC21233l;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: I.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2078T implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6742b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f6743c;

    public /* synthetic */ C2078T(Object obj, int i10, Object obj2) {
        this.f6741a = i10;
        this.f6742b = obj;
        this.f6743c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f6743c;
        Object obj3 = this.f6742b;
        switch (this.f6741a) {
            case 0:
                C2069O c2069o = (C2069O) obj3;
                C2069O.a aVar = (C2069O.a) obj2;
                c2069o.f6703a.m403e(aVar);
                c2069o.f6704b.setValue(Boolean.TRUE);
                return new C2080U(c2069o, aVar);
            case 1:
                C4068O c4068o = (C4068O) obj2;
                Throwable th2 = (Throwable) obj;
                C4599a c4599a = (C4599a) obj3;
                c4599a.getClass();
                (th2 == null ? "null" : th2).toString();
                if (th2 == null) {
                    try {
                        Bag bag = (Bag) c4068o.m6285Y();
                        InterfaceC24286a<Bag> interfaceC24286a = c4599a.f15550b;
                        if (interfaceC24286a != null) {
                            interfaceC24286a.accept(bag);
                        }
                    } catch (Exception e10) {
                        c4599a.m6898a(e10);
                    }
                    break;
                } else {
                    c4599a.m6898a(th2);
                }
                return Unit.f64582a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = CuratorLabelFragment.f48844c;
                ((CuratorLabelFragment) obj3).getFloatingElementsViewModel().setSystemBarAppearance(zBooleanValue ? ((AbstractC14074W.d) obj2).f48970c.f49007h ? EnumC15621h.DARK : EnumC15621h.LIGHT : EnumC15621h.AUTO);
                return Unit.f64582a;
        }
    }
}
