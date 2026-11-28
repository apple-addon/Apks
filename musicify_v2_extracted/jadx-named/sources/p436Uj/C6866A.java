package p436Uj;

import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p292Nj.InterfaceC4065M0;
import p581cb.C10222b0;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p902ui.C23535f;
import p920w0.C24167p1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Uj.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C6866A implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23195a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f23195a) {
            case 0:
                InterfaceC18310e.a aVar = (InterfaceC18310e.a) obj2;
                if (!(aVar instanceof InterfaceC4065M0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? aVar : Integer.valueOf(iIntValue + 1);
            case 1:
                ((Integer) obj2).getClass();
                C10222b0.m14728e((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 2:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListM14428O0 = C10083v.m14428O0(list);
                arrayListM14428O0.addAll(list2);
                return arrayListM14428O0;
            default:
                C24167p1 c24167p1 = (C24167p1) obj2;
                Long lM30417d = c24167p1.m30417d();
                Long lM30416c = c24167p1.m30416c();
                Long lValueOf = Long.valueOf(c24167p1.m30415b());
                C23535f c23535f = c24167p1.f81392a;
                return C10076o.m14390t(lM30417d, lM30416c, lValueOf, Integer.valueOf(c23535f.f78732a), Integer.valueOf(c23535f.f78733b), Integer.valueOf(c24167p1.m30414a()));
        }
    }

    public /* synthetic */ C6866A(int i10, byte b10) {
        this.f23195a = i10;
    }
}
