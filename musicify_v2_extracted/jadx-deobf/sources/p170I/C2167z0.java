package p170I;

import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p418U.C6509L;
import p469Wb.C7456s;
import p748l8.C20134b;
import p803oi.InterfaceC21237p;
import p970y7.C25321o;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: I.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2167z0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7011a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f7012b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f7013c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f7014d;

    public /* synthetic */ C2167z0(int i10, int i11, Object obj, Object obj2) {
        this.f7011a = i11;
        this.f7013c = obj;
        this.f7014d = obj2;
        this.f7012b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f7014d;
        Object obj4 = this.f7013c;
        int i10 = this.f7012b;
        int i11 = this.f7011a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).intValue();
        switch (i11) {
            case 0:
                ((C2046C0) obj4).m3394a(obj3, interfaceC25604n, C13017o.m16738m(i10 | 1));
                break;
            case 1:
                int i12 = ReportConcernFragment.f44140c;
                ((ReportConcernFragment) obj4).m16233s1((C20134b) obj3, interfaceC25604n, C13017o.m16738m(i10 | 1));
                break;
            default:
                C25321o.m31377a((C6509L) obj4, (C7456s) obj3, interfaceC25604n, C13017o.m16738m(i10 | 1));
                break;
        }
        return Unit.f64582a;
    }
}
