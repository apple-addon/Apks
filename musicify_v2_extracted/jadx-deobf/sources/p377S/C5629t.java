package p377S;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.radio3.RadioScheduleFragment;
import java.util.List;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5629t implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19093a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19094b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19095c;

    public /* synthetic */ C5629t(C1852h c1852h, C5638w c5638w) {
        this.f19094b = c1852h;
        this.f19095c = c5638w;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f19094b;
        Object obj4 = this.f19095c;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f19093a) {
            case 0:
                int iIntValue = num.intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((C1852h) obj3).invoke((C5638w) obj4, interfaceC25604n, 0);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
            default:
                num.getClass();
                int i10 = RadioScheduleFragment.f49582d;
                ((RadioScheduleFragment) obj3).m17708v1((List) obj4, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C5629t(RadioScheduleFragment radioScheduleFragment, List list, int i10) {
        this.f19094b = radioScheduleFragment;
        this.f19095c = list;
    }
}
