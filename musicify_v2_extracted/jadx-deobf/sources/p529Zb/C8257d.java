package p529Zb;

import com.apple.android.music.connect.fragments.ReportConcernFragment;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Zb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C8257d implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28668a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f28669b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f28670c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f28671d;

    public /* synthetic */ C8257d(ReportConcernFragment reportConcernFragment, List list, int i10) {
        this.f28668a = 2;
        this.f28669b = reportConcernFragment;
        this.f28671d = list;
        this.f28670c = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10 = this.f28670c;
        List list = this.f28671d;
        Object obj = this.f28669b;
        switch (this.f28668a) {
            case 0:
                ((InterfaceC21237p) obj).invoke(Integer.valueOf(i10), list);
                break;
            case 1:
                ((InterfaceC21237p) obj).invoke(Integer.valueOf(i10), list);
                break;
            default:
                int i11 = ReportConcernFragment.f44140c;
                ReportConcernFragment reportConcernFragment = (ReportConcernFragment) obj;
                reportConcernFragment.m16234t1().notifyConcernSelected(!C19981l.m26521c(reportConcernFragment.m16234t1().getSelectedConcernFlow().getValue(), ((Map.Entry) list.get(i10)).getKey()) ? (String) ((Map.Entry) list.get(i10)).getKey() : null);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C8257d(InterfaceC21237p interfaceC21237p, int i10, List list, int i11) {
        this.f28668a = i11;
        this.f28669b = interfaceC21237p;
        this.f28670c = i10;
        this.f28671d = list;
    }
}
